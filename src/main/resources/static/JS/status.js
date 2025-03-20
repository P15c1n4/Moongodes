    function updateGraphics() {
      let percent = 45

      let color = '#FFF';

      if(percent < 20){
        color = '#FAA'
      }
      if(percent >= 20){
        color = '#F88'
      }
      if(percent >= 40){
        color = '#F55'
      }
      if(percent >= 60){
        color = '#B00'
      }

      let keyframes = `@keyframes graphic {`;

      for (let i = 0; i <= percent; i++) {
        keyframes += `${i}% { background: conic-gradient(#F00 0% ${i}%, #222338 ${i}% 100%); };`
      }

      keyframes += `100% { background: conic-gradient(#F00 0% ${percent}%, #222338 ${percent}% 100%); }`;

      keyframes += `}`;

      let style = document.createElement('style');
      style.innerHTML = keyframes;
      document.head.appendChild(style);




      /*======================================================================================*/
      /*TEXTO GRAPHIC ENRAGE*/
      percent = percent + '%'

      const GRAPHIC_INNER_DIV = document.getElementById('twoEnrageBallInner');
      const GRAPHIC_INNER_TEXT = GRAPHIC_INNER_DIV.querySelector('p');

      GRAPHIC_INNER_DIV.style.backgroundColor = color;

      GRAPHIC_INNER_TEXT.textContent = percent;

    }
    window.onload = updateGraphics;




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