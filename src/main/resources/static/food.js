// 处理用户输入的查询
function handleSearch() {
    const email = document.getElementById('search-input').value.trim();

    if (email) {
        // 显示加载提示
        document.getElementById('food-name').textContent = '正在加载健康信息...';

        fetch(`/api/search?email=${email}`)
            .then(response => response.json())
            .then(data => {
                if (data) {
                    // 动态显示健康信息
                    document.getElementById('food-name').textContent = '健康信息';
                    document.getElementById('weight').textContent = `体重: ${data.weight}`;
                    document.getElementById('height').textContent = `身高: ${data.height}`;
                    document.getElementById('sex').textContent = `性别: ${data.sex}`;
                    document.getElementById('age').textContent = `年龄: ${data.age}`;
                    document.getElementById('eat').textContent = `饮食类型: ${data.eat}`;
                    document.getElementById('health-photo').src = data.photoUrl || './images/default-photo.jpg';
                } else {
                    // 处理没有找到数据的情况
                    document.getElementById('food-name').textContent = '未找到相关健康信息';
                    document.getElementById('weight').textContent = '';
                    document.getElementById('height').textContent = '';
                    document.getElementById('sex').textContent = '';
                    document.getElementById('age').textContent = '';
                    document.getElementById('eat').textContent = '';
                    document.getElementById('health-photo').src = '';
                }
            })
            .catch(error => {
                console.error('查询失败:', error);
                document.getElementById('food-name').textContent = '加载健康信息失败';
            });
    } else {
        // 清空结果
        document.getElementById('food-name').textContent = '请输入邮箱地址';
        document.getElementById('weight').textContent = '';
        document.getElementById('height').textContent = '';
        document.getElementById('sex').textContent = '';
        document.getElementById('age').textContent = '';
        document.getElementById('eat').textContent = '';
        document.getElementById('health-photo').src = '';
    }
}

