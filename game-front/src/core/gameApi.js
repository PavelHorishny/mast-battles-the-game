import { getState, setState } from '@/core/store';
import { mockReachableTiles } from '@/mock/mockReachable';
import {mockApplyMove} from "@/mock/mockMove";

// Запросить доступные клетки для юнита.
// TODO: потом — отправить на сервер SELECT_UNIT и дождаться ответа REACHABLE_TILES
export function requestReachableTiles(unitId) {
    const game = getState().game;
    const tiles = mockReachableTiles(game, unitId);

    // Сервер присылает {axisX, axisY}, интерфейсу удобнее {x, y}
    setState({ reachableTiles: tiles.map(t => ({ x: t.axisX, y: t.axisY })) });
}

// Сообщить серверу, что юнит доплыл.
// TODO: на сервере будет наоборот — сначала MOVE на сервер, он проверяет ход,
// а клиент анимирует движение уже после подтверждения
export function sendMove(unitId,x,y,direction) {
    const game = getState().game;
    const newGame = mockApplyMove(game, unitId, x,y,direction);

    setState({
        game: newGame,
        isMoving: false,
        selectedUnitId: null,
        showHelp: false,
        reachableTiles: [],
        moveTarget: null,
        movePath: []
    });
}