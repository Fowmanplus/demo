package com.example.demo.controller;

import okhttp3.*;
import org.json.JSONObject;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;

import java.io.IOException;

@Controller
@RequestMapping("/chat")
public class ChatController {
    private static final String API_KEY = "NzgZPjojyK4Yo6Gclv6BAwGv"; // 替换成你的 API Key
    private static final String SECRET_KEY = "LAMkImh5KcYC1jWHXjmYShSoO99ZiUXu"; // 替换成你的 Secret Key
    private static final OkHttpClient HTTP_CLIENT = new OkHttpClient().newBuilder()
            .connectTimeout(100, java.util.concurrent.TimeUnit.SECONDS)  // 设置连接超时
            .writeTimeout(100, java.util.concurrent.TimeUnit.SECONDS)    // 设置写入超时
            .readTimeout(300, java.util.concurrent.TimeUnit.SECONDS)     // 设置读取超时
            .build();

    @GetMapping
    public String showChatForm() {
        return "chat"; // 显示聊天表单页面
    }

    @PostMapping("/send")
    @org.springframework.web.bind.annotation.ResponseBody
    public String sendMessage(@RequestParam String userInput) {
        String responseMessage;
        try {
            // 获取百度 AI 的回复
            responseMessage = sendToBaiduAI(userInput);
        } catch (IOException e) {
            // 处理错误情况
            responseMessage = "无法获取回答，请稍后再试。";
            e.printStackTrace(); // 打印异常日志
        }
        return responseMessage; // 返回纯文本
    }

    // 调用百度 AI 获取回复
    private String sendToBaiduAI(String message) throws IOException {
        // 构造请求体
        MediaType mediaType = MediaType.parse("application/json");
        String jsonBody = String.format("{\"messages\":[{\"role\":\"user\",\"content\":\"%s\"}],\"temperature\":0.8,\"top_p\":0.8}", message);
        RequestBody body = RequestBody.create(mediaType, jsonBody);

        // 发送 POST 请求
        Request request = new Request.Builder()
                .url("https://aip.baidubce.com/rpc/2.0/ai_custom/v1/wenxinworkshop/chat/completions?access_token=" + getAccessToken())
                .method("POST", body)
                .addHeader("Content-Type", "application/json")
                .build();

        Response response = HTTP_CLIENT.newCall(request).execute();

        // 获取响应内容
        String responseBody = response.body().string();
        System.out.println("Response from Baidu AI: " + responseBody);

        // 解析响应 JSON
        JSONObject jsonResponse = new JSONObject(responseBody);

        // 提取结果并返回
        if (jsonResponse.has("result")) {
            return jsonResponse.getString("result");
        } else {
            return "未能获取有效的响应";
        }
    }

    // 获取 Access Token
    private String getAccessToken() throws IOException {
        // 构造请求体
        MediaType mediaType = MediaType.parse("application/x-www-form-urlencoded");
        RequestBody body = RequestBody.create(mediaType, "grant_type=client_credentials&client_id=" + API_KEY
                + "&client_secret=" + SECRET_KEY);

        // 发送请求获取 token
        Request request = new Request.Builder()
                .url("https://aip.baidubce.com/oauth/2.0/token")
                .method("POST", body)
                .addHeader("Content-Type", "application/x-www-form-urlencoded")
                .build();

        Response response = HTTP_CLIENT.newCall(request).execute();

        // 获取响应内容
        String responseBody = response.body().string();
        System.out.println("OAuth Response: " + responseBody);

        // 解析返回的 JSON
        JSONObject jsonResponse = new JSONObject(responseBody);

        // 获取 access_token
        if (jsonResponse.has("access_token")) {
            return jsonResponse.getString("access_token");
        } else {
            String errorMessage = jsonResponse.optString("error_msg", "Unknown error");
            throw new IOException("Failed to obtain access token: " + errorMessage);
        }
    }
}
