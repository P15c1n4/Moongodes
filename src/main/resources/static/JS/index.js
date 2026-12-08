//Josie's on a vacation far away
/*==================================================================================
    GLOBAL VARIABLES
==================================================================================*/
let page = 0;
let isLoading = false;
let characterName = '';


/*==================================================================================
    START DEFINITIONS
==================================================================================*/
if(checkIfTokenExist()){
    const LOGOUT_BUTTON = document.getElementById('logoutButton');
    LOGOUT_BUTTON.style.display = "flex";
}

/*==================================================================================
    INPUT ANIMATION HANDLERS
==================================================================================*/
document.getElementById('playerName').addEventListener('focus', function() {
    const animationText = document.getElementById('animationText');
    animationText.style.display = "none";
});

document.getElementById('playerName').addEventListener('focusout', function() {
    const animationText = document.getElementById('animationText');
    animationText.style.display = this.value ? "none" : "block";
});

document.getElementById('playerName').addEventListener('input', function() {
    if (!this.value && characterName) {
        characterName = '';
        cleanRunsResults();
        page = 0;
        requestNewDataPage(0);
    }
});

document.getElementById('playerName').addEventListener("keyup", function(event) {
    if (event.key === "Enter") {
        searchByName();
    }
});

/*==================================================================================
    SEARCH FUNCTIONALITY
==================================================================================*/
function searchByName() {
    const characterInput = document.getElementById('playerName').value;
    cleanRunsResults();
    page = 0;

    if (!characterInput) {
        requestNewDataPage(0);
        characterName = '';
        return;
    }

    characterName = encodeURIComponent(characterInput);
    requestNewDataPageByName(0, characterName);
}

/*==================================================================================
    UI MANAGEMENT
==================================================================================*/
function cleanRunsResults() {
    document.querySelectorAll('.flexDataInfoDiv').forEach(div => div.remove());
}

/*==================================================================================
    API REQUESTS (ASYNC)
==================================================================================*/
async function requestNewDataPage(pageNum) {
    try {
        const url = encodeURI(`/api/v1/search/runs/${pageNum}`);
        const response = await fetch(url);

        if (!response.ok) {
            throw new Error(`Request error: ${response.status}`);
        }

        const data = await response.json();
        makeNewDiv(data);
        console.log('Data received and processed.');
    } catch (error) {
        console.error('General error:', error);
    }
}

async function requestNewDataPageByName(pageNum, charName) {
    try {
        const url = encodeURI(`/api/v1/search/character?name=${encodeURIComponent(charName)}&page=${pageNum}`);
        const response = await fetch(url);

        if (!response.ok) {
            throw new Error(`Request error: ${response.status}`);
        }

        const data = await response.json();
        makeNewDiv(data);
        console.log('Data received and processed.');
    } catch (error) {
        console.error('General error:', error);
    }
}

/*==================================================================================
    DATA RENDERING
==================================================================================*/
function makeNewDiv(jsonData) {
    const editableDiv = document.getElementById('mainDivDownRightData');

    jsonData.forEach(item => {
        const newDiv = document.createElement('div');
        newDiv.className = 'flexDataInfoDiv dataUserInfoAnimation';
        newDiv.onclick = () => location.href = encodeURI(`/view/${item.id}`);

        const runDuration = millisecondsToMin(item.run_duration);
        const runData = formatData(item.data_time);
        const characterClass = item.char_statistics.class_id;

        /*=======================================================================*/
        const userInfoDiv = document.createElement('div');
        userInfoDiv.className = 'dataUserInfo flexDataInfo';

        const imgClass = document.createElement('img');
        imgClass.src = encodeURI(`/IMG/CLASS-ICONS/${encodeURIComponent(characterClass)}ClassIcon.png`);

        const nameP = document.createElement('p');
        nameP.className = 'dataInfoLongP';
        nameP.textContent = item.char_statistics.name;

        const damageP = document.createElement('p');
        damageP.className = 'dataInfoLongP';
        damageP.textContent = `${item.char_statistics.damage_ps}/kps`;

        const critP = document.createElement('p');
        critP.className = 'dataInfoSmallP';
        critP.textContent = `${item.char_statistics.critical_percent}%`;

        const damagePercentP = document.createElement('p');
        damagePercentP.className = 'dataInfoSmallP';
        damagePercentP.textContent = `${item.char_statistics.damage_percent}%`;

        userInfoDiv.append(imgClass, nameP, damageP, critP, damagePercentP);

        const dgInfoDiv = document.createElement('div');
        dgInfoDiv.className = 'dataDgInfo flexDataInfo';

        const imgNpc = document.createElement('img');
        imgNpc.src = encodeURI(`/IMG/NPC-ICONS/${encodeURIComponent(item.npc_statistics.npc_game_id)}Icon.png`);

        const npcNameP = document.createElement('p');
        npcNameP.className = 'dataInfoLongP';
        npcNameP.textContent = item.npc_statistics.name;

        const arrowP = document.createElement('p');
        arrowP.className = 'dataInfoSmallP';
        arrowP.textContent = '→';

        const dateP = document.createElement('p');
        dateP.className = 'dataInfoLongP';
        dateP.textContent = runData;

        dgInfoDiv.append(imgNpc, npcNameP, arrowP, dateP);

        newDiv.append(userInfoDiv, dgInfoDiv);
        editableDiv.appendChild(newDiv);
        isLoading = false;
    });
}

/*==================================================================================
    INITIALIZATION & EVENT LISTENERS
==================================================================================*/
document.addEventListener('DOMContentLoaded', () => requestNewDataPage(0));

window.addEventListener('scroll', function() {
    if ((window.innerHeight + window.scrollY) >= document.body.offsetHeight && !isLoading) {
        isLoading = true;
        page++;
        characterName ? requestNewDataPageByName(page, characterName) : requestNewDataPage(page);
    }
});