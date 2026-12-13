import {Application, Assets, Container} from 'pixi.js';
import {MapRenderer} from "./MapRenderer";
import {GameMap} from "@/core/gameMap";
import { GridRenderer } from "@/render/GridRenderer";
import {UnitRenderer} from "@/render/UnitRenderer";
import {SelectionManager} from "@/core/SelectionManager";
import {TileHighlight} from "@/render/TileHighlight";
import {RouteHighlight} from "@/render/RouteHighlight";
import {collectPlacedUnits} from "@/core/unitMapper";
import {buildAssetList} from "@/core/assets";
import {getState, setState, subscribe} from "@/core/store";
import {findUnit, isOwnShip} from "@/core/gameQueries";
import {findPath} from "@/core/pathfinding";
import {requestReachableTiles, sendMove} from "@/core/gameApi";
import {MoveMarker} from "@/render/MoveMarker";
import {directionTo} from "@/core/direction";
import {UnitMover} from "@/render/UnitMover";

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
const reachableHighlight = new RouteHighlight(tileSize, 0x9fd0ee,0.35);
const routeHighlight = new RouteHighlight(tileSize,0x0B2C3D);
const marker = new MoveMarker(tileSize);
const mover = new UnitMover(app.ticker, tileSize);
const selection = new SelectionManager();
const highlight = new TileHighlight(tileSize);
grid.x = mapRenderer.container.x;
grid.y = mapRenderer.container.y;
grid.visible = false;

highlightLayer.addChild(highlight);
routeLayer.addChild(reachableHighlight.container);
routeLayer.addChild(routeHighlight.container);
routeLayer.addChild(marker);

unitRenderer.setClickHandler((unit)=>{
    if (getState().isMoving) return;
    selection.select(unit);
    highlight.show(unit.x, unit.y);
    setState({selectedUnitId: unit.id,showHelp: false, reachableTiles: [], moveTarget: null,movePath: []});

    if(isOwnShip(getState().game, unit.id)) {
        requestReachableTiles(unit.id);
    }
});

mapRenderer.setTileClickHandler((tile)=>{
    if(getState().isMoving) return;
    const state = getState();
    const isReachable = state.reachableTiles.some(t=> t.x === tile.x && t.y === tile.y);

    if(isReachable) {
        const ship = findUnit(state.game, state.selectedUnitId).unit;
        const path = findPath(ship.coordinates.axisX,ship.coordinates.axisY, tile.x, tile.y,state.reachableTiles);
        setState({moveTarget: {x:tile.x, y:tile.y},movePath: path});
        return;
    }

    if(state.moveTarget) {
        setState({moveTarget: null, movePath: []});
        return;
    }

    setState({selectedUnitId: null, showHelp: false, reachableTiles: [], moveTarget: null, movePath: []});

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
    marker.on('pointerdown', () => {
        const state = getState();
        if (!state.moveTarget || state.isMoving) return;

        const ship = findUnit(state.game, state.selectedUnitId).unit;
        const sprite = unitRenderer.getSprite(state.selectedUnitId);
        const start = { x: ship.coordinates.axisX, y: ship.coordinates.axisY };

        // запоминаем, пока стейт не поменялся
        const unitId = state.selectedUnitId;
        const target = state.moveTarget;

        highlight.hide();                                  // рамка осталась бы на старой клетке
        setState({ isMoving: true, reachableTiles: [] });  // путь и якорь пока видны

        mover.move(sprite, start, state.movePath, (lastDirection) => {
            sendMove(unitId, target.x, target.y, lastDirection);
        });
    });

app.stage.addChild(grid);

document.getElementById('Grid')?.addEventListener('click', () => {
    /*network.send("start","start");*/
    grid.visible = !grid.visible;
});
let lastGame = null;

    subscribe((state) => {

        if(state.game && state.game !== lastGame){
            unitRenderer.clear();
            collectPlacedUnits(state.game).forEach(unit => unitRenderer.addUnit(unit));
            lastGame = state.game;
        }

        if (!state.selectedUnitId) {
            selection.clear();
            highlight.hide();
        }

        reachableHighlight.show(state.reachableTiles);
        routeHighlight.show(state.movePath);

        if (state.moveTarget) {
            marker.show(state.moveTarget.x, state.moveTarget.y);
        } else {
            marker.hide();
        }

        unitRenderer.resetDirection();

        if(state.moveTarget) {
            const ship = findUnit(state.game, state.selectedUnitId).unit;
            const angle = directionTo(ship.coordinates.axisX,ship.coordinates.axisY, state.moveTarget.x,state.moveTarget.y);
            unitRenderer.previewDirection(state.selectedUnitId, angle);
        }
    });

    return{
        updateState(state){
            map.loadFromMatrix(state.map);
            mapRenderer.setMap(map);
        }
    }
}
