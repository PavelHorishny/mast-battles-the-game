import {findUnit, isShip} from "@/core/gameQueries";
import {getState, setState, subscribe} from "@/core/store";
import {randomWind} from "@/mock/mockWind";

function isOwnShipSelected(state) {
    if (!state.game || !state.selectedUnitId) return false;

    const found = findUnit(state.game, state.selectedUnitId);
    if (!found) return false;

    return found.owner === state.game.currentPlayer && isShip(found.unit);
}

function endTurn() {
    const game = getState().game;
    if (!game) return;

    const nextPlayer = game.currentPlayer === 'FIRST' ? 'SECOND' : 'FIRST';

    // Новый день наступает, когда ход снова переходит к первому игроку
    let day = game.day;
    let wind = game.wind;
    if (nextPlayer === 'FIRST') {
        day = day + 1;
        wind = randomWind();
    }

    setState({
        game: { ...game, turn: game.turn + 1, currentPlayer: nextPlayer, day: day, wind: wind },
        selectedUnitId: null,
        showHelp: false
    });
}

export function initCommandPanel() {
    const endBtn = document.getElementById('end');
    const repairBtn = document.getElementById('Repair');
    const anchorBtn = document.getElementById('Anchor');

    endBtn.addEventListener('click', endTurn);

    repairBtn.addEventListener('click', () => {
        console.log('Ремонт:', getState().selectedUnitId);   // TODO: логика ремонта
    });

    anchorBtn.addEventListener('click', () => {
        console.log('Якорь:', getState().selectedUnitId);    // TODO: стоять на месте
    });

    // Включаем и выключаем корабельные кнопки
    function render(state) {
        const enabled = isOwnShipSelected(state);
        repairBtn.disabled = !enabled;
        anchorBtn.disabled = !enabled;
        endBtn.disabled = !state.game;   // пока игры нет, ход закончить нельзя
    }

    render(getState());
    subscribe(render);
}