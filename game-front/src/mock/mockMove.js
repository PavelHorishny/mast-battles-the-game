export function mockApplyMove(game,unitId,x,y,direction) {
    const fleets = {};

    for (const owner in game.fleets) {
        fleets[owner] = game.fleets[owner].map(unit => {
            if(unit.id !== unitId) {
                return unit;
            }
            return {
                ...unit,
                coordinates: {axisX:x,axisY: y},
                direction: direction
            };
        });
    }

    return {...game, fleets: fleets};
}