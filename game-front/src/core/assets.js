const SPRITE_FILES = {
    brig: 'Brig',
    galleon: 'Galleon',
    battery: 'Battery',
    corvette: 'Corvette',
    frigate: 'Frigate',
    galley: 'Galley',
    monitor: 'Monitor',
    steamer: 'Steamer',
    steamFrigate: 'SteamFrigate',
    tender: 'Tender',
    twoDeckerShipOfLine: '2DSoL',
    threeDeckerShipOfLine: '3DSoL',
    royalPort: 'Royal_Port',
    firstLineFort: 'FLFort',
    secondLineFort: 'SLFort'
};

const NEUTRAL_TYPES = ['firstLineFort', 'secondLineFort'];

export function buildAssetList() {
    const list = [
        { alias: 'water', src: '/water.png' },
        { alias: 'land', src: '/land.png' },
        { alias: 'port', src: '/port.png' },
        { alias: 'route', src: '/route.png' },
        { alias: 'anchor', src: '/sprites/Anchor.png' }
    ];

    for (const type in SPRITE_FILES) {
        const file = SPRITE_FILES[type];

        list.push({ alias: type, src: '/sprites/1_' + file + '.png' });       // игрок
        list.push({ alias: '_' + type, src: '/sprites/2_' + file + '.png' }); // противник

        if (NEUTRAL_TYPES.includes(type)) {
            list.push({ alias: '__' + type, src: '/sprites/0_' + file + '.png' }); // нейтральный
        }
    }

    return list;
}