import {getState, setState, subscribe} from "@/core/store";

const TYPE_NAMES = {
    THREE_DECKER_SHIP_OF_LINE: 'Трёхпалубный линейный корабль',
    TWO_DECKER_SHIP_OF_LINE: 'Двухпалубный линейный корабль',
    FRIGATE: 'Фрегат',
    TENDER: 'Тендер',
    BRIG: 'Бриг',
    GALLEON: 'Галеон',
    STEAM_FRIGATE: 'Пароходофрегат',
    BATTERY: 'Плавучая батарея',
    GALLEY: 'Галера',
    CORVETTE: 'Паровой корвет',
    MONITOR: 'Монитор',
    STEAMSHIP: 'Пароход',
    ROYAL_PORT: 'Королевский порт',
    FIRST_LINE_FORT: 'Форт первой линии',
    SECOND_LINE_FORT: 'Форт второй линии'
};

const TYPE_HELP = {
    BRIG: {
        text: 'Небольшой двухмачтовый корабль. Слаб в бою, но быстрый: дозор, разведка, набеги.',
        prototype: 'бриг «Меркурий» (1820)',
        image: '/prototypes/brig.jpg'
    },
    FRIGATE: {
        text: 'Быстрый корабль с одной закрытой орудийной палубой. Разведка и охрана конвоев.',
        prototype: 'USS Constitution (1797)',
        image: '/prototypes/frigate.jpg'
    },
    THREE_DECKER_SHIP_OF_LINE: {
        text: 'Самый мощный корабль эпохи парусов: три орудийные палубы. Медленный, но его залп решает бой.',
        prototype: 'HMS Victory (1765)',
        image: '/prototypes/three_decker.jpg'
    }
};
//todo fulfill info for all vessels
const OWNER_NAMES = {
    FIRST: 'Первый игрок',
    SECOND: 'Второй игрок',
    NEUTRAL: 'Нейтральный'
};

const WIND_NAMES = {
    calm: 'штиль',
    breeze: 'бриз',
    storm: 'шторм'
};

function  findUnit(game, id) {
    for (const owner of ['FIRST','SECOND','NEUTRAL']) {
        const units = game.fleets[owner] ?? [];
        const unit = units.find(u => u.id === id);
        if (unit) {
            return {unit,owner};
        }
    }
    return null;
}

function renderDay(game) {
    return `
        <div class="info-title">День ${game.day}</div>
        <div class="info-row">Ход: ${game.turn}</div>
        <div class="info-row">Ходит: ${OWNER_NAMES[game.currentPlayer]}</div>
        <div class="info-row">Ветер: ${WIND_NAMES[game.wind.strength]}</div>
    `;
}

function renderUnit(unit, owner, game) {
    // Очки хода зависят от силы ветра: breeze → breeze_move_points
    const movePoints = unit[game.wind.strength + '_move_points'];

    let moveRow = '';
    if (movePoints !== undefined) {   // у фортов и портов очков хода нет
        moveRow = `<div class="info-row">Ход при ветре «${WIND_NAMES[game.wind.strength]}»: ${movePoints}</div>`;
    }

    return `
        <div class="info-title">${TYPE_NAMES[unit.type] ?? unit.type}</div>
        <div class="info-row">${OWNER_NAMES[owner]}</div>
        <div class="info-row">Прочность: ${unit.hit_points}</div>
        <div class="info-row">Выстрелов за ход: ${unit.shots}</div>
        <div class="info-row">Дальность огня: ${unit.fire_range}</div>
        ${moveRow}
        <div class="info-hint">Нажмите на панель — справка</div>
    `;
}

export function initInfoPanel() {
    const area = document.getElementById('Info-area');

    area.addEventListener('click', ()=>{
        const state = getState();
        if(!state.selectedUnitId) return;
        setState({showHelp: !state.showHelp});
    });

    function render (state) {
        const game = state.game;

        if (!game) {
            area.innerHTML = `<div class="info-row">Ожидание игры…</div>`;
            return;
        }

        let found = null;
        if(state.selectedUnitId) {
            found = findUnit(game,state.selectedUnitId);
        }

        if(found){
            area.innerHTML = renderUnit(found.unit, found.owner, game);
            if(state.showHelp){
                area.innerHTML = renderHelp(found.unit);
            }else {
                area.innerHTML = renderUnit(found.unit, found.owner, game);
            }
        } else {
            area.innerHTML = renderDay(game);
        }
    }
    render(getState());
    subscribe(render);
}

function renderHelp(unit) {
    const help = TYPE_HELP[unit.type];

    if (!help) {
        return `
            <div class="info-title">${TYPE_NAMES[unit.type] ?? unit.type}</div>
            <div class="info-row">Справка пока не написана.</div>
            <div class="info-hint">Нажмите, чтобы вернуться</div>
        `;
    }

    return `
        <div class="info-title">${TYPE_NAMES[unit.type]}</div>
        <img class="info-image" src="${help.image}" alt="${help.prototype}">
        <div class="info-row"><b>Прототип:</b> ${help.prototype}</div>
        <div class="info-row">${help.text}</div>
        <div class="info-hint">Нажмите, чтобы вернуться</div>
    `;
}