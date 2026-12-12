const TYPE_NAME_OVERRIDES = {
    STEAMSHIP: 'steamer',
};

function toSpriteKey(backendType) {
    if (TYPE_NAME_OVERRIDES[backendType]) return TYPE_NAME_OVERRIDES[backendType];
    return backendType.toLowerCase().replace(/_([a-z0-9])/g, (_, c) => c.toUpperCase());
}

// Only units the engine has actually placed on the map (coordinates != null) can be drawn.
export function collectPlacedUnits(state) {
    const placed = [];
    const fleets = state.fleets ?? {};

    for (const player of ['FIRST', 'SECOND']) {
        const units = fleets[player] ?? [];
        for (const unit of units) {
            if (!unit.coordinates) continue;
            placed.push({
                id: unit.id,
                player: player === 'FIRST',
                type: toSpriteKey(unit.type),
                x: unit.coordinates.axisX,
                y: unit.coordinates.axisY,
                direction: 0,
            });
        }
    }
    return placed;
}
