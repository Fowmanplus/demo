// person-info.js

// —— 脚本文件被加载时立刻打印，确保浏览器能加载到此文件 ——
console.log('>> person-info.js 已加载');

document.addEventListener('DOMContentLoaded', () => {
    console.log('>> DOMContentLoaded：脚本开始执行');

// —— 1. 获取表单元素和当前用户 email ——
    const form = document.getElementById('information');
    if (!form) {
        console.error('找不到 <form id="information"> 元素，请检查 HTML 中的 id 是否正确');
        return;
    }
    console.log('>> 找到表单元素：', form);

    const email = localStorage.getItem('token');
    console.log('>> 从 localStorage 拿到 email =', email);
    if (!email) {
        alert('未登录，请先登录');
        window.location.href = '/login.html';
        return;
    }

// —— 2. 预填已有健康信息 ——
    fetch(`/healthinfo/search/${encodeURIComponent(email)}`, {
        method: 'GET',
        headers: { 'Content-Type': 'application/json' }
    })
        .then(res => {
            if (!res.ok) {
                console.error('GET /healthinfo/search 返回状态码：', res.status);
                throw new Error('获取健康信息失败');
            }
            return res.json();
        })
        .then(data => {
            console.log('>> 后端返回的健康信息 data =', data);
            if (data.height != null) document.getElementById('height').value = data.height;
            if (data.weight != null) document.getElementById('weight').value = data.weight;
            if (data.age != null)    document.getElementById('age').value    = data.age;

            // 性别预选
            if (data.sex === 'boy' || data.sex === '男') {
                const sexBoy = document.querySelector('input[name="sex"][value="boy"]');
                if (sexBoy) sexBoy.checked = true;
            } else if (data.sex === 'girl' || data.sex === '女') {
                const sexGirl = document.querySelector('input[name="sex"][value="girl"]');
                if (sexGirl) sexGirl.checked = true;
            }

            // 饮食类型预选
            if (data.eat === 'normal' || data.eat === '普通') {
                const eatNormal = document.querySelector('input[name="eat"][value="normal"]');
                if (eatNormal) eatNormal.checked = true;
            } else if (data.eat === 'meat' || data.eat === '肉食主义') {
                const eatMeat = document.querySelector('input[name="eat"][value="meat"]');
                if (eatMeat) eatMeat.checked = true;
            } else if (data.eat === 'vegt' || data.eat === '素食主义') {
                const eatVegt = document.querySelector('input[name="eat"][value="vegt"]');
                if (eatVegt) eatVegt.checked = true;
            }
        })
        .catch(err => {
            console.warn('初始化预填失败：', err);
            // 可以允许用户手动填写
        });

// —— 3. 监听表单提交 ——
    form.addEventListener('submit', async (e) => {
        e.preventDefault();
        console.log('>> 表单提交触发');

        // —— 3.1 提取并转换输入框值 ——
        const heightElem = document.getElementById('height');
        const weightElem = document.getElementById('weight');
        const ageElem    = document.getElementById('age');

        if (!heightElem || !weightElem || !ageElem) {
            console.error('找不到 height/weight/age 对应的 <input> 元素');
            return;
        }

        const heightStr = heightElem.value.trim();
        const weightStr = weightElem.value.trim();
        const ageStr    = ageElem.value.trim();

        console.log('>> 读取到的 heightStr =', heightStr);
        console.log('>> 读取到的 weightStr =', weightStr);
        console.log('>> 读取到的 ageStr =', ageStr);

        const height = parseFloat(heightStr);
        const weight = parseFloat(weightStr);
        const age    = parseInt(ageStr, 10);

        console.log('>> parseFloat(heightStr) =', height);
        console.log('>> parseFloat(weightStr) =', weight);
        console.log('>> parseInt(ageStr) =', age);

        // —— 3.2 获取单选框选中值 ——
        const sexChecked = document.querySelector('input[name="sex"]:checked');
        const eatChecked = document.querySelector('input[name="eat"]:checked');

        const sex = sexChecked ? sexChecked.value : null;
        const eat = eatChecked ? eatChecked.value : null;

        console.log('>> 选中的 sex =', sex);
        console.log('>> 选中的 eat =', eat);

        // —— 3.3 简单校验 ——
        if (isNaN(height) || height <= 0) {
            alert('请填写有效身高（数字，大于 0）');
            return;
        }
        if (isNaN(weight) || weight <= 0) {
            alert('请填写有效体重（数字，大于 0）');
            return;
        }
        if (isNaN(age) || age <= 0) {
            alert('请填写有效年龄（整数，大于 0）');
            return;
        }
        if (!sex) {
            alert('请选择性别');
            return;
        }
        if (!eat) {
            alert('请选择饮食类型');
            return;
        }

        // —— 3.4 构造要发给后端的 JSON 对象 ——
        const payload = {
            email:  email,
            height: height,
            weight: weight,
            age:    age,
            sex:    sex,
            eat:    eat
        };
        console.log('>> 最终 payload =', payload);

// —— 4. 发 PUT 请求到后端 ——
        try {
            const response = await fetch('/healthinfo/update', {
                method: 'PUT',
                headers: {
                    'Content-Type': 'application/json',
                    'Accept': 'application/json'
                },
                body: JSON.stringify(payload)
            });
            console.log('>> PUT 返回状态码 =', response.status);

            let result = {};
            try {
                result = await response.json();
            } catch (_e) {
                console.warn('>> response.json() 解析失败，response 可能无 JSON body');
            }

            if (response.ok) {
                alert('修改成功');
                window.location.href = '/personal.html';
            } else {
                const msg = result.message || `状态码 ${response.status}`;
                alert('修改失败：' + msg);
            }
        } catch (error) {
            console.error('>> 更新请求错误：', error);
            alert('网络错误，请稍后重试');
        }
    });
});
