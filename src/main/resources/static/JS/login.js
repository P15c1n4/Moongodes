/*==================================================================================
    TOKEN CHECK
==================================================================================*/
checkIfTokenAsExpiredLoginOrCreate();

/*==================================================================================
    LOGIN ACCOUNT MAIN START
==================================================================================*/
async function loginButton(){
    const LOGIN = document.getElementById('loginInput');
    const PASSWORD = document.getElementById('passwordInput');
    const LOGIN_DATA = {
        "login": LOGIN.value,
        "password": PASSWORD.value
    };

    try {
        const URL = encodeURI(`/api/v1/account/login`);
        const RESPONSE = await fetch(URL, {
            method: 'POST',
            headers: {'Content-Type': 'application/json'},
            body: JSON.stringify(LOGIN_DATA)
        });

        if (!RESPONSE.ok) {
            badSpansLoginPassword();
            return;
        }

        const RESPONSE_DATA = await RESPONSE.json();
        let dataNow = new Date();
        dataNow.setMinutes(dataNow.getMinutes() - 2);

        const TOKEN = {
            token: `${RESPONSE_DATA.token}`,
            expData: dataNow.getTime()
        };

        storeToken(TOKEN).then(() => {
            window.location.href = "/account/settings";

        })

    } catch (error) {
        console.error('General error:', error);
    }

}

/*==================================================================================
    BAD DATA MESSAGE SPAN
==================================================================================*/

function badSpansLoginPassword() {
    const BAD_LOGIN_SPAN = document.getElementById('loginSpan');
    const BAD_PASSWORD_SPAN = document.getElementById('passwordSpan');

    const LOGIN_INPUT = document.getElementById('loginInput');
    const PASSWORD_INPUT = document.getElementById('passwordInput');

    BAD_LOGIN_SPAN.innerHTML = 'Wrong login or password';
    BAD_PASSWORD_SPAN.innerHTML = 'Wrong login or password';

    LOGIN_INPUT.style.border="1px solid #FF0000";
    PASSWORD_INPUT.style.border="1px solid #FF0000";

    resetAnimation(BAD_LOGIN_SPAN, BAD_PASSWORD_SPAN);
}

/*==================================================================================
    ANIMATION
==================================================================================*/
function resetAnimation(...badSpans) {
    badSpans.forEach(span => {
        span.style.animation = 'none';
        span.offsetHeight;
        span.style.animation = null;
    });
}
