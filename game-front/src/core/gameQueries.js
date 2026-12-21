export function  findUnit(game, id) {
    for (const owner of ['FIRST','SECOND','NEUTRAL']) {
        const units = game.fleets[owner] ?? [];
        const unit = units.find(u => u.id === id);
        if (unit) {
            return {unit,owner};
        }
    }
    return null;
}

export function isShip(unit){
    return unit.breeze_move_points !== undefined;
}

export function getMovePoints(unit, wind){
    return unit[wind.strength + '_move_points'] ?? 0;
}

export function isOwnShip(game, unitId) {
    if(!game || !unitId) return false;

    const found = findUnit(game, unitId);
    if(!found) return false;

    return found.owner === game.currentPlayer && isShip(found.unit);
}