/*==================================================================================
    TOKEN CHECK
==================================================================================*/
async function checkIfTokenAsExpiredLoginOrCreate(){
    await checkIfTokenAsExpired();
    if (checkIfTokenExist()) {
        window.location.href = "/";
    }
}

async function checkIfTokenAsExpiredAccount(){
    await checkIfTokenAsExpired();
    if (checkIfTokenExist()) {
        window.location.href = "/account/settings";
    }
}

async function checkIfTokenAsExpiredApis(){
    await checkIfTokenAsExpired();
    if (!checkIfTokenExist()) {
        window.location.href = "/account";
    }
}

async function checkIfTokenAsExpired() {
    if (checkIfTokenExist()) {
        const MOONGODES_TOKEN = localStorage.getItem('moongodes_token');

        if (!MOONGODES_TOKEN.expData) return;

        if (MOONGODES_TOKEN.expData > Date.now().getTime()) {
            return;
        }
        await destroySession();
    }
}

async function destroySession(){
    if(checkIfTokenExist()){
        localStorage.removeItem("moongodes_token");
    }
}

async function logout() {
    await destroySession();
    window.location.href = "/";
}

//==================================================================================
function checkIfTokenExist() {
    return !!localStorage.getItem('moongodes_token');
}

function getToken(){
    if(checkIfTokenExist()){
        const MOONGODES_TOKEN = localStorage.getItem('moongodes_token');
        return JSON.parse(MOONGODES_TOKEN).token;
    }

    return '';
}

async function storeToken(token){
    localStorage.setItem('moongodes_token', JSON.stringify(token));

}
/*==================================================================================
    UTILITY FUNCTIONS
==================================================================================*/
function validatePasswordInput(LOGIN, PASSWORD1, PASSWORD2){
    const REGEXP = /^[a-zA-Z0-9]*$/;

    if(LOGIN === "" || PASSWORD1 === "" || PASSWORD2 === ""){
        badSpansLogin(2);
        badSpansPassword(2);
        return true;
    }

    if(!REGEXP.test(LOGIN)){
        badSpansLogin(0);
        return true;
    }

    if(LOGIN.length < 4 || LOGIN.length > 12){
        badSpansLogin(1);
        return true;
    }

    if(PASSWORD1 !== PASSWORD2){
        badSpansPassword(1);
        return true;
    }

    if(PASSWORD1.length < 8){
        badSpansPassword(0);
        return true;
    }

    return false;
}


function millisecondsToMin(milliseconds) {
    let hors = Math.floor(milliseconds / 3600000);
    let min = Math.floor((milliseconds % 3600000) / 60000);
    let sec = Math.floor((milliseconds % 60000) / 1000);
    return `${hors.toString().padStart(2, '0')}:${min.toString().padStart(2, '0')}:${sec.toString().padStart(2, '0')}`;
}

function formatData(dataString) {
    const data = new Date(dataString);
    return `${data.getHours().toString().padStart(2, '0')}:${data.getMinutes().toString().padStart(2, '0')} - ${data.getDate().toString().padStart(2, '0')}/${(data.getMonth() + 1).toString().padStart(2, '0')}/${data.getFullYear()}`;
}