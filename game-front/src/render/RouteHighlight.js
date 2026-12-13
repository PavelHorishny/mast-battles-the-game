import {Container, Graphics} from "pixi.js";

export class RouteHighlight {
    constructor(tileSize,color = 0x0B2C3D, alpha =1) {
        this.tileSize = tileSize;
        this.color = color;
        this.alpha = alpha;
        this.container = new Container();
    }
    show(path){
        this.container.removeChildren();

        for(const tile of path){
            const g = new Graphics();
            g.rect(0,0,this.tileSize,this.tileSize).fill({color: this.color,alpha:this.alpha});
            g.x = tile.x * this.tileSize;
            g.y = tile.y * this.tileSize;
            this.container.addChild(g);
        }
    }

    hide(){
        this.container.removeChildren();
    }
}