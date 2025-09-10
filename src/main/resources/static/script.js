//轮播图
const carouselContainer = document.getElementById('carousel-container');
let slideIndex = 0;
let slideWidth = 0;

fetch('http://localhost:8080/api/recipes')
    .then(response => response.json())
    .then(data => {
        data.forEach(recipe => {
            const item = document.createElement('div');
            item.classList.add('salad-item');
            item.innerHTML = `
                <div class="introduce">
                <h1>${recipe.recipeName}</h1>
                <p>${recipe.ingredients || '暂无介绍'}</p>
            <button onclick="window.location.href='./indexfood.html?id=${recipe.recipeID}'">查看相关菜谱</button>
                </div>
            <img src="${recipe.photoURL}" alt="${recipe.recipeName}" class="food_image">
`           ;
            carouselContainer.appendChild(item);
        });

        slideWidth = carouselContainer.offsetWidth;
        autoSlide();
    })
    .catch(error => {
        console.error('获取菜谱数据失败:', error);
    });

function autoSlide() {
    if (carouselContainer.children.length === 0) return;
    carouselContainer.style.transform = 'translateX(' + (-slideWidth * slideIndex) + 'px)';
    setTimeout(() => {
        slideIndex = (slideIndex + 1) % carouselContainer.children.length;
        autoSlide();
    }, 3000);
}

document.getElementById('prevSalad').addEventListener('click', () => {
    slideIndex = (slideIndex === 0) ? carouselContainer.children.length - 1 : slideIndex - 1;
    carouselContainer.style.transform = 'translateX(' + (-slideWidth * slideIndex) + 'px)';
});

document.getElementById('nextSalad').addEventListener('click', () => {
    slideIndex = (slideIndex + 1) % carouselContainer.children.length;
    carouselContainer.style.transform = 'translateX(' + (-slideWidth * slideIndex) + 'px)';
});

let email = localStorage.getItem('token'); //new
//八条菜谱展示
document.addEventListener('DOMContentLoaded', () => {
    fetch(`/api/recipes/recommend/${email}`,{
        method: 'GET',
        headers: {
            'Content-Type': 'application/json',
        }
    })
        .then(response => {
            console.log("接口响应状态码：", response.status);
            if (!response.ok) {
                throw new Error('请求失败，状态码：' + response.status);
            }
            return response.json();
        })
        .then(data => {
            console.log("获取到推荐菜谱数据：", data);

            const container = document.querySelector('.food-cards');
            if (!container) {
                alert('找不到 .food-cards 元素');
                return;
            }
            container.innerHTML = ''; // 清空原有内容

            data.forEach(recipe => {
                const card = document.createElement('a');
                card.href = `./indexfood.html?id=${recipe.recipeID}`;
                card.className = 'food-card';
                const img = document.createElement('img');
                img.src = recipe.photoURL;
                img.alt = recipe.recipeName;
                const name = document.createElement('h3');
                name.textContent = recipe.recipeName;
                card.appendChild(img);
                card.appendChild(name);
                container.appendChild(card);
            });
        })
        .catch(error => {
            console.error('加载菜谱失败：', error);
            alert('加载推荐菜谱失败，请确保已登录，或稍后再试');
        });
});




