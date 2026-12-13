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