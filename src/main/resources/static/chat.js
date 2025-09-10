document.getElementById('question').onsubmit = function(event) {
    event.preventDefault(); // 防止表单提交

    let userInput = document.getElementById('text-input').value.trim(); // 获取并清理用户输入

    if (!userInput) {
        alert('请输入问题！');
        return; // 如果没有输入内容，不发送请求
    }

    // 显示用户输入的消息
    let userMessage = document.createElement('div');
    userMessage.classList.add('user-message');
    userMessage.textContent = userInput;
    document.getElementById('text_display').appendChild(userMessage);

    // 清空输入框
    document.getElementById('text-input').value = '';

    // 模拟AI请求
    let xhr = new XMLHttpRequest();
    xhr.open('POST', '/chat/send', true);
    xhr.setRequestHeader('Content-Type', 'application/x-www-form-urlencoded');

    xhr.onload = function() {
        if (xhr.status === 200) {
            // 显示AI回复的消息
            let botMessage = document.createElement('div');
            botMessage.classList.add('bot-message');
            botMessage.textContent = xhr.responseText;
            document.getElementById('text_display').appendChild(botMessage);
        } else {
            alert('请求失败，请重试');
        }
    };

    xhr.send('userInput=' + encodeURIComponent(userInput));
};

// 刷新按钮功能
document.getElementById('refresh').onclick = function() {
    document.getElementById('text-input').value = ''; // 清空输入框
    document.getElementById('text_display').innerHTML = ''; // 清空消息显示
};
