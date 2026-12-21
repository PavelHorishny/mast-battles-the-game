export function directionTo (fromX,fromY,toX,toY) {
    const dx = toX - fromX;
    const dy = toY - fromY;

    let angle = Math.atan2(dy,dx) * 180 / Math.PI;

    angle = angle + 90;

    angle =  Math.round(angle/45) * 45;

    if(angle < 0) {
        angle = angle + 360;
    }
    return angle % 360;
}