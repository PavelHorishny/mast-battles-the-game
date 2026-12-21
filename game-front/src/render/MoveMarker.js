import { Sprite, Texture } from 'pixi.js';

export class MoveMarker extends Sprite {
    constructor(tileSize) {
        super(Texture.from('anchor'));
        this.tileSize = tileSize;
        this.anchor.set(0.5);   // точка привязки в центре картинки

        // Вписываем картинку в клетку
        const scale = Math.min(tileSize / this.texture.width, tileSize / this.texture.height);
        this.scale.set(scale);

        this.visible = false;
        this.eventMode = 'static';   // по якорю можно кликать (понадобится в 4в)
        this.cursor = 'pointer';
    }

    show(tileX, tileY) {
        this.x = tileX * this.tileSize + this.tileSize / 2;
        this.y = tileY * this.tileSize + this.tileSize / 2;
        this.visible = true;
    }

    hide() {
        this.visible = false;
    }
}