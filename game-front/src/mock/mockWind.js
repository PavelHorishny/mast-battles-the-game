const DIRECTIONS = ['N', 'NE', 'E', 'SE', 'S', 'SW', 'W', 'NW'];
const STRENGTHS = ['calm', 'breeze', 'storm'];

function randomItem(array) {
    const index = Math.floor(Math.random() * array.length);
    return array[index];
}

export function randomWind() {
    return {
        direction: randomItem(DIRECTIONS),
        strength: randomItem(STRENGTHS)
    };
}

// TODO: потом ветер будет присылать сервер