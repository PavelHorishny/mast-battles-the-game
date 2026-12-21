import {findUnit, getMovePoints} from "@/core/gameQueries";
import {collectPlacedUnits} from "@/core/unitMapper";
import {STEPS} from "@/core/pathfinding";

export function mockReachableTiles(game, unitId) {
    const found = findUnit(game, unitId);
    if (!found) return [];

    const ship = found.unit;
    const maxSteps = getMovePoints(ship, game.wind);
    const occupied = new Set(collectPlacedUnits(game).map(u => u.x + ',' + u.y));

    const startX = ship.coordinates.axisX;
    const startY = ship.coordinates.axisY;

    const distance = {};                       // клетка → сколько шагов до неё
    distance[startX + ',' + startY] = 0;
    const queue = [{ x: startX, y: startY }];  // очередь клеток, которые надо осмотреть
    const result = [];

    while (queue.length > 0) {
        const current = queue.shift();         // берём первую из очереди
        const currentDistance = distance[current.x + ',' + current.y];
        if (currentDistance === maxSteps) continue;   // дальше не идём

        for (const [dx, dy] of STEPS) {
            const x = current.x + dx;
            const y = current.y + dy;
            const key = x + ',' + y;

            if (y < 0 || y >= game.map.length || x < 0 || x >= game.map[0].length) continue; // за краем карты
            if (distance[key] !== undefined) continue;                  // уже были здесь
            const surface = game.map[y][x].surfaceType;           // суша
            if(surface !== 'WATER' && surface !== 'PORT') continue;     // суша
            if (occupied.has(key)) continue;                            // занято юнитом

            distance[key] = currentDistance + 1;
            queue.push({ x, y });
            result.push({ axisX: x, axisY: y });
        }
    }
    return result;
}