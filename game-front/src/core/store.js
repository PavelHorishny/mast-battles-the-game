let state = {
    game: null,
    selectedUnitId: null,
    showHelp: false,
    reachableTiles: [],
    moveTarget: null,
    movePath: []
};

const listeners = [];

export function getState() {
    return state;
}

export function setState(changes) {
    state = {...state, ...changes};
    listeners.forEach((listener) => listener(state));
}

export function subscribe(listener) {
    listeners.push(listener);
}

