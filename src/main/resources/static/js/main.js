// 全局JavaScript文件

// 页面加载完成后执行
document.addEventListener('DOMContentLoaded', function() {
    // 初始化页面特定功能
    initPageFunctions();
    
    // 初始化地图相关功能（如果页面需要）
    if (typeof initMap !== 'undefined') {
        initMap();
    }
    
    // 初始化语音识别功能
    initSpeechRecognition();
});

// 初始化页面特定功能
function initPageFunctions() {
    const currentPage = getCurrentPage();
    
    switch(currentPage) {
        case 'index':
            initIndexPage();
            break;
        case 'dashboard':
            initDashboardPage();
            break;
        // 可以添加其他页面的初始化函数
    }
}

// 获取当前页面
function getCurrentPage() {
    const pathname = window.location.pathname;
    if (pathname === '/') return 'index';
    if (pathname.includes('dashboard')) return 'dashboard';
    if (pathname.includes('login')) return 'login';
    if (pathname.includes('register')) return 'register';
    return 'other';
}

// 首页初始化
function initIndexPage() {
    // 添加滚动动画效果
    const featureCards = document.querySelectorAll('.feature-card');
    const observer = new IntersectionObserver((entries) => {
        entries.forEach(entry => {
            if (entry.isIntersecting) {
                entry.target.style.opacity = '1';
                entry.target.style.transform = 'translateY(0)';
            }
        });
    }, { threshold: 0.1 });
    
    featureCards.forEach(card => {
        card.style.opacity = '0';
        card.style.transform = 'translateY(20px)';
        card.style.transition = 'opacity 0.5s ease, transform 0.5s ease';
        observer.observe(card);
    });
}

// 仪表盘页面初始化
function initDashboardPage() {
    // 可以添加仪表盘特定的功能
    console.log('Dashboard page initialized');
}

// 初始化语音识别功能
function initSpeechRecognition() {
    // 检查浏览器是否支持语音识别
    if (!('webkitSpeechRecognition' in window) && !('SpeechRecognition' in window)) {
        console.log('当前浏览器不支持语音识别功能');
        return;
    }
    
    // 查找页面上所有的语音输入按钮
    const speechButtons = document.querySelectorAll('.speech-input-btn');
    
    speechButtons.forEach(button => {
        button.addEventListener('click', function() {
            startSpeechRecognition(this);
        });
    });
}

// 开始语音识别
function startSpeechRecognition(button) {
    const SpeechRecognition = window.SpeechRecognition || window.webkitSpeechRecognition;
    const recognition = new SpeechRecognition();
    
    recognition.continuous = false;
    recognition.interimResults = false;
    recognition.lang = 'zh-CN';
    
    // 找到对应的输入框
    const inputId = button.getAttribute('data-input');
    const inputElement = document.getElementById(inputId);
    
    // 改变按钮状态
    button.innerHTML = '🎤 正在聆听...';
    button.disabled = true;
    
    recognition.onresult = function(event) {
        const speechResult = event.results[0][0].transcript;
        if (inputElement) {
            inputElement.value = speechResult;
        }
        
        // 恢复按钮状态
        button.innerHTML = '🎤 语音输入';
        button.disabled = false;
    };
    
    recognition.onerror = function(event) {
        console.error('语音识别错误:', event.error);
        button.innerHTML = '🎤 语音输入';
        button.disabled = false;
    };
    
    recognition.onend = function() {
        button.innerHTML = '🎤 语音输入';
        button.disabled = false;
    };
    
    // 开始识别
    recognition.start();
}

// 简单的表单验证
function validateForm(form) {
    let isValid = true;
    const inputs = form.querySelectorAll('input[required], select[required], textarea[required]');
    
    inputs.forEach(input => {
        if (!input.value.trim()) {
            isValid = false;
            input.classList.add('error');
            
            // 添加错误提示
            let errorElement = input.nextElementSibling;
            if (!errorElement || !errorElement.classList.contains('error-message')) {
                errorElement = document.createElement('div');
                errorElement.className = 'error-message';
                errorElement.textContent = '此项为必填项';
                input.parentNode.appendChild(errorElement);
            }
        } else {
            input.classList.remove('error');
            const errorElement = input.nextElementSibling;
            if (errorElement && errorElement.classList.contains('error-message')) {
                errorElement.remove();
            }
        }
    });
    
    return isValid;
}

// 添加表单提交事件监听
document.querySelectorAll('form').forEach(form => {
    form.addEventListener('submit', function(event) {
        if (!validateForm(this)) {
            event.preventDefault();
        }
    });
});

// 为必填输入框添加焦点事件，移除错误状态
const requiredInputs = document.querySelectorAll('input[required], select[required], textarea[required]');
requiredInputs.forEach(input => {
    input.addEventListener('focus', function() {
        this.classList.remove('error');
        const errorElement = this.nextElementSibling;
        if (errorElement && errorElement.classList.contains('error-message')) {
            errorElement.remove();
        }
    });
});

// 工具函数：显示通知
alert = function(message, type = 'info') {
    // 创建通知元素
    const notification = document.createElement('div');
    notification.className = `notification notification-${type}`;
    notification.textContent = message;
    
    // 添加到body
    document.body.appendChild(notification);
    
    // 设置样式
    notification.style.position = 'fixed';
    notification.style.top = '20px';
    notification.style.right = '20px';
    notification.style.padding = '15px 20px';
    notification.style.borderRadius = '4px';
    notification.style.color = '#fff';
    notification.style.fontWeight = '500';
    notification.style.zIndex = '9999';
    notification.style.opacity = '0';
    notification.style.transform = 'translateX(100%)';
    notification.style.transition = 'opacity 0.3s ease, transform 0.3s ease';
    
    // 设置背景色
    switch(type) {
        case 'success':
            notification.style.backgroundColor = '#52c41a';
            break;
        case 'error':
            notification.style.backgroundColor = '#ff4d4f';
            break;
        case 'warning':
            notification.style.backgroundColor = '#faad14';
            break;
        default:
            notification.style.backgroundColor = '#1890ff';
    }
    
    // 显示通知
    setTimeout(() => {
        notification.style.opacity = '1';
        notification.style.transform = 'translateX(0)';
    }, 100);
    
    // 自动关闭
    setTimeout(() => {
        notification.style.opacity = '0';
        notification.style.transform = 'translateX(100%)';
        setTimeout(() => {
            document.body.removeChild(notification);
        }, 300);
    }, 3000);
    
    // 点击关闭
    notification.addEventListener('click', function() {
        notification.style.opacity = '0';
        notification.style.transform = 'translateX(100%)';
        setTimeout(() => {
            document.body.removeChild(notification);
        }, 300);
    });
};

// 工具函数：防抖
function debounce(func, wait) {
    let timeout;
    return function executedFunction(...args) {
        const later = () => {
            clearTimeout(timeout);
            func(...args);
        };
        clearTimeout(timeout);
        timeout = setTimeout(later, wait);
    };
}

// 工具函数：节流
function throttle(func, limit) {
    let inThrottle;
    return function(...args) {
        if (!inThrottle) {
            func.apply(this, args);
            inThrottle = true;
            setTimeout(() => inThrottle = false, limit);
        }
    };
}