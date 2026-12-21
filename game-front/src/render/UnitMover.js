import { directionTo } from '@/core/direction';

const SPEED = 3;   // пикселей за кадр

export class UnitMover {
    constructor(ticker, tileSize) {
        this.ticker = ticker;
        this.tileSize = tileSize;
    }

    // sprite — что двигаем; start — клетка, где стоит корабль; path — клетки пути
    // onDone(direction) вызовется, когда корабль доплывёт
    move(sprite, start, path, onDone) {
        this.sprite = sprite;
        this.path = path;
        this.onDone = onDone;
        this.stepIndex = 0;
        this.previous = start;           // клетка, откуда идём сейчас

        this.startStep();
        this.ticker.add(this.update, this);   // update будет вызываться каждый кадр
    }

    // Начинаем шаг к следующей клетке пути
    startStep() {
        const step = this.path[this.stepIndex];

        // куда в пикселях: центр клетки
        this.targetX = step.x * this.tileSize + this.tileSize / 2;
        this.targetY = step.y * this.tileSize + this.tileSize / 2;

        // поворачиваемся по ходу движения
        this.direction = directionTo(this.previous.x, this.previous.y, step.x, step.y);
        this.sprite.setDirection(this.direction);
    }

    update(ticker) {
        const speed = SPEED * ticker.deltaTime;   // deltaTime выравнивает скорость, если кадры «проседают»

        const dx = this.targetX - this.sprite.x;
        const dy = this.targetY - this.sprite.y;
        const distance = Math.hypot(dx, dy);       // расстояние до цели шага

        if (distance > speed) {
            // ещё не дошли: сдвигаемся на speed пикселей в сторону цели
            this.sprite.x += dx / distance * speed;
            this.sprite.y += dy / distance * speed;
            return;
        }

        // дошли до клетки: ставим ровно в центр
        this.sprite.x = this.targetX;
        this.sprite.y = this.targetY;
        this.previous = this.path[this.stepIndex];
        this.stepIndex++;

        if (this.stepIndex < this.path.length) {
            this.startStep();                      // следующая клетка
        } else {
            this.ticker.remove(this.update, this); // путь закончен — больше не вызывать
            this.onDone(this.direction);
        }
    }
}