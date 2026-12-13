import {Application, Assets, Container} from 'pixi.js';
import {MapRenderer} from "./MapRenderer";
import {GameMap} from "@/core/gameMap";
import { GridRenderer } from "@/render/GridRenderer";
import {UnitRenderer} from "@/render/UnitRenderer";
import {testAnchor} from "@/core/constants";
import {SelectionManager} from "@/core/SelectionManager";
import {TileHighlight} from "@/render/TileHighlight";
import {RouteHighlight} from "@/render/RouteHighlight";
import {ROUTE} from "@/core/constants";
import {collectPlacedUnits} from "@/core/unitMapper";
import {buildAssetList} from "@/core/assets";
import {setState} from "@/core/store";

export async function initRenderer() {
const app = new Application();
/*const network = new NetworkClient('ws://localhost:8080/events');*/


await Assets.load(buildAssetList());

await app.init({
    width: 1020,
    height: 960,
    backgroundColor: 0x333333,
    resolution: window.devicePixelRatio,
    autoDensity: true
});

document.getElementById('mini-map').appendChild(app.canvas);
/*network.connect();*/

const map = new GameMap(34, 32);
map.generateMap();

const mapRenderer = new MapRenderer(map, 30);
mapRenderer.draw();
/*network.send("start", "test");*/
const cols = map.width;
const rows = map.height;
const tileSize = mapRenderer.tileSize;

const grid = new GridRenderer(cols,rows, tileSize);

const unitRenderer = new UnitRenderer(tileSize);
const highlightLayer = new Container();
const routeLayer = new Container();
const routeHighlight = new RouteHighlight(tileSize);
const selection = new SelectionManager();
const highlight = new TileHighlight(tileSize);
grid.x = mapRenderer.container.x;
grid.y = mapRenderer.container.y;
grid.visible = false;

unitRenderer.addUnit(testAnchor);

highlightLayer.addChild(highlight);
routeLayer.addChild(routeHighlight.container);

unitRenderer.setClickHandler((unit)=>{
    selection.select(unit);
    highlight.show(unit.x, unit.y);
    routeHighlight.show(ROUTE);
    setState({selectedUnitId: unit.id,showHelp: false});
});
mapRenderer.setTileClickHandler(()=>{
    selection.clear();
    highlight.hide();
    routeHighlight.hide();
    setState({selectedUnitId: null, showHelp: false});
});

app.stage.addChild(mapRenderer.container);
app.stage.addChild(routeLayer);
app.stage.addChild(highlightLayer);
app.stage.addChild(unitRenderer.container);
/*
app.ticker.add(() => {
    unitRenderer.update();
});
*/

app.stage.addChild(grid);

document.getElementById('Grid')?.addEventListener('click', () => {
    /*network.send("start","start");*/
    grid.visible = !grid.visible;
});

    return{
        updateState(state){
            map.loadFromMatrix(state.map);
            mapRenderer.setMap(map);

            unitRenderer.clear();
            collectPlacedUnits(state).forEach(unit => unitRenderer.addUnit(unit));
        }
    }
}