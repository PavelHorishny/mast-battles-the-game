import { LAND } from '@/core/constants';

const WIDTH = 34;
const HEIGHT = 32;

function buildMockMap() {
    const landSet = new Set(LAND.map(c => c.x + ',' + c.y));
    const map = [];

    for (let y = 0; y < HEIGHT; y++) {
        const row = [];
        for (let x = 0; x < WIDTH; x++) {
            const isLand = landSet.has(x + ',' + y);
            row.push({ surfaceType: isLand ? 'LAND' : 'WATER' });
        }
        map.push(row);
    }
    return map;
}

export const mockState = {
    day: 1,
    turn: 1,
    currentPlayer: 'FIRST',
    wind: { direction: 'W', strength: 'breeze' },   // calm | breeze | storm
    map: buildMockMap(),
    fleets: {
        FIRST: [
            { id: 'f-brig-1', type: 'BRIG', coordinates: { axisX: 10, axisY: 16 }, direction: 90,
                hit_points: 3, shots: 1, fire_range: 3,
                calm_move_points: 1, breeze_move_points: 5, storm_move_points: 2 },
            { id: 'f-3dsol-1', type: 'THREE_DECKER_SHIP_OF_LINE', coordinates: { axisX: 12, axisY: 18 }, direction: 90,
                hit_points: 7, shots: 3, fire_range: 6,
                calm_move_points: 0, breeze_move_points: 5, storm_move_points: 3 },
            { id: 'f-frigate-1', type: 'FRIGATE', coordinates: { axisX: 13, axisY: 15 }, direction: 45,
                hit_points: 4, shots: 1, fire_range: 5,
                calm_move_points: 0, breeze_move_points: 6, storm_move_points: 2 },
            { id: 'f-port', type: 'ROYAL_PORT', coordinates: { axisX: 0, axisY: 26 },
                hit_points: 3, shots: 0, fire_range: 0 },
            { id: 'f-fort-1', type: 'FIRST_LINE_FORT', coordinates: { axisX: 8, axisY: 15 },
                hit_points: 7, shots: 3, fire_range: 5 }
        ],
        SECOND: [
            { id: 's-2dsol-1', type: 'TWO_DECKER_SHIP_OF_LINE', coordinates: { axisX: 28, axisY: 10 }, direction: 270,
                hit_points: 5, shots: 2, fire_range: 5,
                calm_move_points: 0, breeze_move_points: 5, storm_move_points: 3 },
            { id: 's-galleon-1', type: 'GALLEON', coordinates: { axisX: 30, axisY: 12 }, direction: 270,
                hit_points: 3, shots: 2, fire_range: 3,
                calm_move_points: 0, breeze_move_points: 4, storm_move_points: 3 },
            { id: 's-monitor-1', type: 'MONITOR', coordinates: { axisX: 29, axisY: 9 }, direction: 225,
                hit_points: 3, shots: 1, fire_range: 3,
                calm_move_points: 2, breeze_move_points: 3, storm_move_points: 3 },
            { id: 's-port', type: 'ROYAL_PORT', coordinates: { axisX: 33, axisY: 7 },
                hit_points: 3, shots: 0, fire_range: 0 },
            { id: 's-fort-1', type: 'FIRST_LINE_FORT', coordinates: { axisX: 24, axisY: 16 },
                hit_points: 7, shots: 3, fire_range: 5 }
        ],
        NEUTRAL: [
            { id: 'n-fort-1', type: 'SECOND_LINE_FORT', coordinates: { axisX: 27, axisY: 6 },
                hit_points: 5, shots: 2, fire_range: 4 }
        ]
    }
};