// 8 направлений: вправо, влево, вниз, вверх и 4 диагонали
export const STEPS = [
    [1, 0], [-1, 0], [0, 1], [0, -1],
    [1, 1], [1, -1], [-1, 1], [-1, -1]
];

// Кратчайший путь от старта до цели, только по разрешённым клеткам.
// Возвращает [{x, y}, ...] без стартовой клетки, с конечной. Если пути нет — [].
export function findPath(startX, startY, targetX, targetY, allowedTiles) {
    const allowed = new Set(allowedTiles.map(t => t.x + ',' + t.y));

    const cameFrom = {};                         // клетка → из какой клетки мы в неё пришли
    cameFrom[startX + ',' + startY] = null;
    const queue = [{ x: startX, y: startY }];

    while (queue.length > 0) {
        const current = queue.shift();
        if (current.x === targetX && current.y === targetY) break;   // дошли

        for (const [dx, dy] of STEPS) {
            const x = current.x + dx;
            const y = current.y + dy;
            const key = x + ',' + y;

            if (!allowed.has(key)) continue;
            if (key in cameFrom) continue;

            cameFrom[key] = current;
            queue.push({ x, y });
        }
    }

    const targetKey = targetX + ',' + targetY;
    if (!(targetKey in cameFrom)) return [];      // до цели не добраться

    // Идём от цели назад по «откуда пришли» до старта
    const path = [];
    let step = { x: targetX, y: targetY };
    while (step) {
        path.unshift(step);                       // добавляем в начало
        step = cameFrom[step.x + ',' + step.y];
    }
    path.shift();                                 // убираем стартовую клетку
    return path;
}