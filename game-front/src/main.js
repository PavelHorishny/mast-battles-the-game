import {initRenderer} from '@/render/renderer.js';
import {initWindRose} from '@/render/windrose';

import { NetworkClient } from './core/NetworkClient.js';
import {mockState} from "@/mock/mockState";
import {setState} from "@/core/store";
import {initInfoPanel} from "@/ui/infoPanel";
import {initCommandPanel} from "@/ui/commandPanel";

// Строго определяем, в каком окне мы находимся
const isMenuWindow = document.getElementById('start') !== null;
const isGameWindow = document.getElementById('restart') !== null;

// ==========================================
// ЛОГИКА ТОЛЬКО ДЛЯ ГЛАВНОГО МЕНЮ
// ==========================================
if (isMenuWindow) {
    const startBtn = document.getElementById('start');
    const quitBtn = document.getElementById('quit');
    const client = new NetworkClient();

    startBtn.disabled = true;
    startBtn.innerText = 'Connecting...';

    // Инициализируем подключение к Spring
    client.connect(
        // Callback на успешный коннект
        () => {
            startBtn.disabled = false;
            startBtn.innerText = 'Start';
        },
        // Callback на получение сообщения
        (data) => {
            try {
                const state = JSON.parse(data);
                if (state && state.map) { // Если есть карта, значит пришло состояние игры
                    state.map.forEach((row,y)=>{
                        row.forEach((cell,x)=>{
                            console.log(x,y,cell.surfaceType)
                        })
                    })
                    console.log('Состояние распарсено. Отправляем в Electron!');
                    window.api.startGameWithMap(state);
                }
            } catch (e) {
                console.log('Получен текст:', data);
            }
        },
        // Callback на отключение
        () => {

            startBtn.disabled = false;
            startBtn.innerText = 'Start (offline)';
        }
    );

    startBtn.addEventListener('click', () => {
        if(startBtn.innerText === 'Start (offline)') {
            window.api.startGameWithMap(mockState);
            return;
        }
        startBtn.disabled = true;
        startBtn.innerText = 'Generating...';
        // Отправляем команду в бэкенд (Engine.java)
        client.send('GENERATE_MAP');
    });

    if (quitBtn) {
        quitBtn.addEventListener('click', () => window.api.quit());
    }
}

// ==========================================
// ЛОГИКА ТОЛЬКО ДЛЯ ОКНА ИГРЫ
// ==========================================
let rendererHandle = null;
let pendingState = null;
if (isGameWindow) {
    initInfoPanel();
    initCommandPanel();
    initRenderer().then(handle => {
        rendererHandle = handle;
        if(pendingState) renderGameState(pendingState);
    });
    initWindRose();
    const restartBtn = document.getElementById('restart');

    if (restartBtn) {
        restartBtn.addEventListener('click', () => window.api.restart());
    }

    // Слушаем Электрон. Сработает только тогда, когда Электрон перешлет state
    if (window.api && window.api.onInitMap) {
        window.api.onInitMap((state) => {
            console.log('Окно игры: состояние получено! Начинаем рендер.');
            renderGameState(state);
        });
    }
}

// Функция рендера
function renderGameState(state) {
    if (!state || !state.map || state.map.length === 0) return;
    setState({game: state, selectedUnitId: null, showHelp: false, reachableTiles: [], moveTarget: null, movePath: [], isMoving: false});
    console.log(`Рендерим состояние: Y=${state.map.length}, X=${state.map[0].length}`);
    if(!rendererHandle){
        console.warn("renderer not ready");
        pendingState = state;
        return;
    }
    rendererHandle.updateState(state);
}
