/*==================================================================================
    CHECK IF LOGGED IN
==================================================================================*/
checkIfTokenAsExpiredLoginOrCreate();

/*==================================================================================
    CREATE ACCOUNT MAIN START
==================================================================================*/
async function createButton(){

    const LOGIN = document.getElementById('loginInput').value;
    const PASSWORD1 = document.getElementById('passwordInput1').value;
    const PASSWORD2 = document.getElementById('passwordInput2').value;

    badSpansLogin('reset');
    badSpansPassword('reset');

    if(validatePasswordInput(LOGIN, PASSWORD1, PASSWORD2)){
        return;
    }
    
    const CREATE_DATA = {
        "login": LOGIN,
        "password": PASSWORD1
    };

    try {
        const URL = encodeURI(`/api/v1/account/create`);
        const RESPONSE = await fetch(URL, {
            method: 'POST',
            headers: {'Content-Type': 'application/json'},
            body: JSON.stringify(CREATE_DATA)
        });



        if(RESPONSE.status === 409){
            badSpansLogin(3);
            return;
        }

        if (RESPONSE.status !== 201) {
            if(RESPONSE.length > 0){
                const DATA = await RESPONSE.json();
                console.log(`Error creating account: ${DATA.menssage}`);
                return;
            }

            console.log(`Error creating account: ${RESPONSE.status}`);
            return;
        }
        console.log('Account create ok.');

        window.location.href = "/account/login";

    } catch (error) {
        console.error('General error:', error);
    }

}

/*==================================================================================
    BAD DATA MESSAGE SPAN
==================================================================================*/
function badSpansLogin(type) {
    const BAD_LOGIN_SPAN = document.getElementById('loginSpan');

    const LOGIN_INPUT = document.getElementById('loginInput');

    resetBadSpan(BAD_LOGIN_SPAN, LOGIN_INPUT);

    if(type === 'reset'){
        return;
    }

    if(type === 0) {
        BAD_LOGIN_SPAN.innerHTML = 'Only alphanumeric are allowed as username.';
    }

    if(type === 1){
        BAD_LOGIN_SPAN.innerHTML = 'login must contain between 4 and 12 characters.';
    }

    if(type === 2){
        BAD_LOGIN_SPAN.innerHTML = 'All fields are required.';
    }

    if(type === 3){
        BAD_LOGIN_SPAN.innerHTML = 'Username already taken.';
    }

    LOGIN_INPUT.style.border="1px solid #FF0000";

    resetAnimation(BAD_LOGIN_SPAN);

}

function badSpansPassword(type) {
    const BAD_PASSWORD_SPAN1 = document.getElementById('passwordSpan1');
    const BAD_PASSWORD_SPAN2 = document.getElementById('passwordSpan2');

    const PASSWORD_INPUT1 = document.getElementById('passwordInput1');
    const PASSWORD_INPUT2 = document.getElementById('passwordInput2');

    resetBadSpan(BAD_PASSWORD_SPAN1, BAD_PASSWORD_SPAN2, PASSWORD_INPUT1, PASSWORD_INPUT2);

    if(type === 'reset'){
        return;
    }

    if (type === 0){
        BAD_PASSWORD_SPAN1.innerHTML = 'password must have at least 8 characters.';
        BAD_PASSWORD_SPAN2.innerHTML = 'password must have at least 8 characters.';
    }

    if(type === 1) {
        BAD_PASSWORD_SPAN1.innerHTML = 'passwords not match.';
        BAD_PASSWORD_SPAN2.innerHTML = 'passwords not match.';
    }

    if(type === 2) {
        BAD_PASSWORD_SPAN1.innerHTML = 'All fields are required.';
        BAD_PASSWORD_SPAN2.innerHTML = 'All fields are required.';
    }

    PASSWORD_INPUT1.style.border="1px solid #FF0000";
    PASSWORD_INPUT2.style.border="1px solid #FF0000";

    resetAnimation(BAD_PASSWORD_SPAN1, BAD_PASSWORD_SPAN2);

}

function resetBadSpan(...badSpans) {
    badSpans.forEach(span => {
        if(span.tagName === "SPAN"){
            span.innerHTML = '';
            return;
        }
        if(span.tagName === "INPUT"){
            span.border="1px solid #000";
        }
    });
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

