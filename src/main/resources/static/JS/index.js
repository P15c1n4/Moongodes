/*==================================================================================*/
/* ANIMATION NAME PUT PRESS KEYS FOCUS/FOCUS_OUT/RESET */
document.getElementById('playerName').addEventListener('focusout', function() {
    const ANIMATION_TEXT = document.getElementById('animationText');

    if(this.value){
        ANIMATION_TEXT.style.display = "none";
        return;
    }
    ANIMATION_TEXT.style.display = "block";
});
document.getElementById('playerName').addEventListener('focus', function() {

    const ANIMATION_TEXT = document.getElementById('animationText');
    ANIMATION_TEXT.style.display = "none";
});






/*===============================================================*/
                  /*TESTE MOVIMENTO OLHOS*/
const containers = document.querySelectorAll(".logoEyeDiv");
const circles = document.querySelectorAll(".logoEyeDivInner");

const semiEixoX = 12.5;
const semiEixoY = 6;
const circleRadius = 2.5;

document.addEventListener("mousemove", (event) => {
    containers.forEach((container, index) => {
        const circle = circles[index];

        const rect = container.getBoundingClientRect();
        const centerX = rect.left + semiEixoX;
        const centerY = rect.top + semiEixoY;

        let x = event.clientX - centerX;
        let y = event.clientY - centerY;


        const distance = (x * x) / ((semiEixoX - circleRadius) ** 2) +
                         (y * y) / ((semiEixoY - circleRadius) ** 2);

        if (distance > 1) {
            const angle = Math.atan2(y, x);
            x = Math.cos(angle) * (semiEixoX - circleRadius);
            y = Math.sin(angle) * (semiEixoY - circleRadius);
        }

        circle.style.left = `${semiEixoX + x -2}px`;
        circle.style.top = `${semiEixoY + y -2}px`;
    });
});