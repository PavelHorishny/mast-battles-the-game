import {Container, Texture} from "pixi.js";
import {ShipSprite } from "@/render/UnitSprite";

export class UnitRenderer {
    constructor(tileSize) {
        this.container = new Container();
        this.tileSize = tileSize;

        this.units = [];
    }

    addUnit(unit) {
        let alias = unit.type;
        if(unit.neutral){
            alias = '__'+unit.type;
        }else if(!unit.player){
            alias = '_' + unit.type;
        }


        const sprite = new ShipSprite(
            Texture.from(alias),
            unit.x,
            unit.y,
            this.tileSize
        );

        sprite.setDirection(unit.direction ?? 0);

        sprite.eventMode = 'static';
        sprite.cursor = 'pointer';

        sprite.on('pointerdown', ()=>{
            this.onUnitClicked?.(unit);
        });



        this.units.push({unit,sprite});
        this.container.addChild(sprite);
    }
    setClickHandler(fn){
        this.onUnitClicked = fn;
    }
    clear() {
        this.container.removeChildren();
        this.units = [];
    }
    update() {
        for(const u of this.units) {
            u.sprite.setTilePosition(u.unit.x, u.unit.y, this.tileSize);
            u.sprite.setDirection(u.unit.direction);
        }
    }

    previewDirection(unitId, degree) {
        const entry = this.units.find(u => u.unit.id === unitId);
        if(entry){
            entry.sprite.setDirection(degree);
        }
    }

    resetDirection() {
        for(const entry of this.units) {
            entry.sprite.setDirection(entry.unit.direction ?? 0);
        }
    }

    getSprite(unitId) {
        const entry = this.units.find(u => u.unit.id === unitId);
        return entry ? entry.sprite : null;
    }
}