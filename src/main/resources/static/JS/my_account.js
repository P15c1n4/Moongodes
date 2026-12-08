/*==================================================================================
    GLOBAL VARIABLES
==================================================================================*/
const  BAD_KEY_GEN_SPAN = document.getElementById("badKeyGenSpan");
const  UPLOAD_KEY_SPAN = document.getElementById("uploadKeySpan");

/*==================================================================================
    API REQUESTS ASYNC RECOVERY START DATA
==================================================================================*/
async function getUploadKey(){
    console.log(getToken());

    const URL_GET_UPLOAD_KEY = encodeURI(`/api/v1/upload/key`);
    const GET_UPLOAD_KEY_RESPONSE = await fetch(URL_GET_UPLOAD_KEY, {
        method: 'POST',
        headers: {
            'Authorization': `Bearer ${getToken()}`,
            'Content-Type': 'application/json'
        }
    });
    if (GET_UPLOAD_KEY_RESPONSE.status === 403) {
        console.log("Error: 403 getting upload key");
    }
    if (GET_UPLOAD_KEY_RESPONSE.status === 200) {
        UPLOAD_KEY_SPAN.innerHTML = await GET_UPLOAD_KEY_RESPONSE.text();
    }
}

/*==================================================================================
    API REQUESTS ASYNC BY REQUIRE
==================================================================================*/
async function generateNewKey(){
    BAD_KEY_GEN_SPAN.innerHTML = '';

    const URL = encodeURI(`/api/v1/upload/keygen`);
    const RESPONSE = await fetch(URL, {
        method: 'POST',
        headers: {
            'Authorization': `Bearer ${getToken()}`,
            'Content-Type': 'application/json'
        }
    });

    if (RESPONSE.status === 403) {
        BAD_KEY_GEN_SPAN.innerHTML = 'Confirm your account first.';
    }
    if (RESPONSE.status === 200) {
        UPLOAD_KEY_SPAN.innerHTML = await RESPONSE.text();
    }

    console.log('generateNewKey finished.');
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

/*==================================================================================
    CHECK IF LOGGED IN AND START MAIN
==================================================================================*/
checkIfTokenAsExpiredApis().then(() => {
    return getUploadKey();
});