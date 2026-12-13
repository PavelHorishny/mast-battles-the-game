import { getState, setState } from '@/core/store';
import { mockReachableTiles } from '@/mock/mockReachable';

// Запросить доступные клетки для юнита.
// TODO: потом — отправить на сервер SELECT_UNIT и дождаться ответа REACHABLE_TILES
export function requestReachableTiles(unitId) {
    const game = getState().game;
    const tiles = mockReachableTiles(game, unitId);

    // Сервер присылает {axisX, axisY}, интерфейсу удобнее {x, y}
    setState({ reachableTiles: tiles.map(t => ({ x: t.axisX, y: t.axisY })) });
}