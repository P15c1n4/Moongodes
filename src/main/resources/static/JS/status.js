//Even the rats know that trouble's gonna come

/*==================================================================================
    START DEFINITIONS
==================================================================================*/
if(checkIfTokenExist()){
    const LOGOUT_BUTTON = document.getElementById('logoutButton');
    LOGOUT_BUTTON.style.display = "flex";
}


/*==================================================================================
    RECOVERY DATA
==================================================================================*/
const uri = window.location.pathname;
const runId = uri.split('/').pop();

async function fetchRunData() {
    try {
        const URL = encodeURI(`/api/v1/search/run/${runId}`);
        const RESPONSE = await fetch(URL);

        if (!RESPONSE.ok) {
            console.log(`Request error: ${RESPONSE.status}`);
        }

        const RECEIVED_DATA  = await RESPONSE.json();
        const RUN_DURATION_RAW = RECEIVED_DATA.run_duration;

        RECEIVED_DATA.char_statistics.char_buffs.forEach(buff => {
            makeNewCharacterBuffDiv(buff, RUN_DURATION_RAW);
        });

        RECEIVED_DATA.npc_statistics.npc_buffs.forEach(buff => {
            makeNewNpcBuffDiv(buff, RUN_DURATION_RAW);
        });

        changeData(RECEIVED_DATA);

        const ENRAGE_PERCENT  = Number(((RECEIVED_DATA.npc_statistics.enrage_time / RUN_DURATION_RAW) * 100).toFixed(2));
        updateGraphics(ENRAGE_PERCENT);

        console.log('Data received and processed.');
    } catch (error) {
        console.error('General error:', error);
    }
}

/*==================================================================================
    UI UPDATE FUNCTIONS
==================================================================================*/
function changeData(jsonData) {
    const pCharacterName = document.getElementById('pCharacterName');
    const pCharacterDps = document.getElementById('pCharacterDps');
    const pCharacterCritical = document.getElementById('pCharacterCritical');
    const pCharacterTotalDamagePercent = document.getElementById('pCharacterTotalDamagePercent');
    const imgCharacterIcon = document.getElementById('imgCharacterIcon');
    const dgName = document.getElementById('dgName');
    const runData = document.getElementById('runData');
    const imgNpcIcon = document.getElementById('imgNpcIcon');

    imgNpcIcon.src = encodeURI(`/IMG/NPC-ICONS/${encodeURIComponent(jsonData.npc_statistics.npc_game_id)}Icon.png`);
    runData.textContent = formatData(jsonData.data_time);
    dgName.textContent = jsonData.npc_statistics.name;
    pCharacterName.textContent = jsonData.char_statistics.name;
    pCharacterDps.textContent = `${jsonData.char_statistics.damage_ps}/Kps`;
    pCharacterCritical.textContent = `${jsonData.char_statistics.critical_percent}%`;
    pCharacterTotalDamagePercent.textContent = `${jsonData.char_statistics.damage_percent}%`;
    imgCharacterIcon.src = encodeURI(`/IMG/CLASS-ICONS/${encodeURIComponent(jsonData.char_statistics.class_id)}ClassIcon.png`);
}

/*==================================================================================
    BUFF RENDERING
==================================================================================*/
function makeNewCharacterBuffDiv(jsonData, runDurationRaw) {
    const oneBuffData = document.getElementById('oneBuffData');
    const newDiv = document.createElement('div');
    newDiv.id = 'oneBuffDataItem';
    newDiv.className = 'flexOneBuffDataItem';

    const buffPercent = Number(((jsonData.time / runDurationRaw) * 100).toFixed(0));

    const img = document.createElement('img');
    img.src = encodeURI(`/IMG/BUFF-ICONS/${encodeURIComponent(jsonData.id)}BuffIcon.png`);
    img.alt = 'char Buff';

    const percentP = document.createElement('p');
    percentP.textContent = `${buffPercent}%`;

    newDiv.append(img, percentP);
    oneBuffData.appendChild(newDiv);
}

function makeNewNpcBuffDiv(jsonData, runDurationRaw) {
    const oneBuffData = document.getElementById('twoBuff');
    const newDiv = document.createElement('div');
    newDiv.className = 'flexTwoBuffInfo twoBuffInfo';

    const buffPercent = Number(((jsonData.time / runDurationRaw) * 100).toFixed(0));

    const img = document.createElement('img');
    img.src = encodeURI(`/IMG/BUFF-ICONS/${encodeURIComponent(jsonData.id)}BuffIcon.png`);
    img.alt = 'NPC Buff';

    const percentP = document.createElement('p');
    percentP.className = 'twoBuffText';
    percentP.textContent = `${buffPercent}%`;

    newDiv.append(img, percentP);
    oneBuffData.appendChild(newDiv);
}

/*==================================================================================
    ENRAGE GRAPHICS
==================================================================================*/
function updateGraphics(percent) {
    let color;
    if (percent < 20) color = '#FAA';
    else if (percent >= 20 && percent < 40) color = '#F88';
    else if (percent >= 40 && percent < 60) color = '#F55';
    else color = '#B00';

    let keyframes = `@keyframes graphic {`;
    for (let i = 0; i <= percent; i++) {
        keyframes += `${i}% { background: conic-gradient(#F00 0% ${i}%, #222338 ${i}% 100%); }`;
    }
    keyframes += `100% { background: conic-gradient(#F00 0% ${percent}%, #222338 ${percent}% 100%); }}`;

    const style = document.createElement('style');
    style.textContent = keyframes;
    document.head.appendChild(style);

    const graphicInnerDiv = document.getElementById('twoEnrageBallInner');
    const graphicInnerText = graphicInnerDiv.querySelector('p');
    graphicInnerDiv.style.backgroundColor = color;
    graphicInnerText.textContent = `${percent}%`;
}

/*==================================================================================
    INITIALIZATION
==================================================================================*/
document.addEventListener('DOMContentLoaded', () => {
    fetchRunData();
    initializeEyeMovement();
});