document.addEventListener('DOMContentLoaded', () => {
    const weatherBox = document.querySelector('.weather-box');
    if (weatherBox) {
        weatherBox.style.opacity = '0';
        weatherBox.style.transform = 'translateY(20px)';
        
        setTimeout(() => {
            weatherBox.style.transition = 'all 0.8s ease-out';
            weatherBox.style.opacity = '1';
            weatherBox.style.transform = 'translateY(0)';
        }, 100);
    }
});