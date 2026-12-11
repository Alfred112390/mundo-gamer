const size = 4;
const directions = {
    left: (line, step) => line * size + step,
    right: (line, step) => line * size + size - 1 - step,
    up: (line, step) => step * size + line,
    down: (line, step) => (size - 1 - step) * size + line
};

function addTile(board, random) {
    const free = [];
    board.forEach((value, index) => {
        if (value === 0) free.push(index);
    });
    const index = free[Math.floor(random() * free.length)];
    board[index] = random() < 0.9 ? 2 : 4;
}

export function newGame(random = Math.random) {
    const board = Array(size * size).fill(0);
    addTile(board, random);
    addTile(board, random);
    return { board, score: 0, status: 'playing', reachedGoal: false };
}

function canMove(board) {
    return board.some((value, index) => value === 0
        || (index % size < size - 1 && value === board[index + 1])
        || (index < board.length - size && value === board[index + size]));
}

export function continueGame(game) {
    if (game.status !== 'won') return game;
    return { ...game, status: canMove(game.board) ? 'playing' : 'lost' };
}

export function move(game, direction, random = Math.random) {
    if (game.status !== 'playing') return game;

    const position = directions[direction];
    const board = Array(size * size).fill(0);
    let score = game.score;
    for (let line = 0; line < size; line++) {
        const values = [];
        for (let step = 0; step < size; step++) {
            const value = game.board[position(line, step)];
            if (value !== 0) values.push(value);
        }
        let destination = 0;
        for (let index = 0; index < values.length; index++) {
            let value = values[index];
            if (value === values[index + 1]) {
                value *= 2;
                score += value;
                index++;
            }
            board[position(line, destination)] = value;
            destination++;
        }
    }

    if (board.every((value, index) => value === game.board[index])) return game;

    const won = !game.reachedGoal && board.includes(2048);
    addTile(board, random);
    const status = won ? 'won' : canMove(board) ? 'playing' : 'lost';
    return { board, score, status, reachedGoal: game.reachedGoal || won };
}

function mount(root) {
    const board = root.querySelector('[data-board]');
    const score = root.querySelector('[data-score]');
    const status = root.querySelector('[data-status]');
    const resume = root.querySelector('[data-continue]');
    const controls = root.querySelectorAll('[data-direction]');
    const cells = [];
    let game = newGame();
    let swipe;

    for (let row = 0; row < size; row++) {
        const rowElement = document.createElement('div');
        rowElement.className = 'fusion-row';
        for (let column = 0; column < size; column++) {
            const cell = document.createElement('span');
            cell.className = 'fusion-cell';
            rowElement.append(cell);
            cells.push(cell);
        }
        board.append(rowElement);
    }

    function render(message) {
        game.board.forEach((value, index) => {
            const cell = cells[index];
            cell.textContent = value || '';
            cell.dataset.value = value;
            cell.setAttribute('aria-label', `Fila ${Math.floor(index / size) + 1}, columna ${index % size + 1}: ${value || 'vacía'}`);
        });
        score.textContent = game.score;
        resume.hidden = game.status !== 'won';
        controls.forEach(button => button.disabled = game.status !== 'playing');
        if (game.status === 'won') message = '¡Llegaste a 2048! Puedes seguir jugando.';
        if (game.status === 'lost') message = 'No quedan movimientos. Inicia una nueva partida.';
        status.textContent = message;
    }

    function play(direction) {
        const next = move(game, direction);
        if (next === game) return;
        game = next;
        render(`Puntuación: ${game.score}`);
    }

    root.querySelector('[data-restart]').addEventListener('click', () => {
        game = newGame();
        render('Nueva partida.');
        board.focus();
    });

    resume.addEventListener('click', () => {
        game = continueGame(game);
        render('La partida continúa.');
        board.focus();
    });

    controls.forEach(button => button.addEventListener('click', () => play(button.dataset.direction)));

    const arrows = { ArrowUp: 'up', ArrowDown: 'down', ArrowLeft: 'left', ArrowRight: 'right' };
    board.addEventListener('keydown', event => {
        const direction = arrows[event.key];
        if (!direction || event.altKey || event.ctrlKey || event.metaKey) return;
        event.preventDefault();
        play(direction);
    });

    board.addEventListener('pointerdown', event => {
        if (event.pointerType !== 'touch' || !event.isPrimary) return;
        swipe = { id: event.pointerId, x: event.clientX, y: event.clientY };
        board.setPointerCapture(event.pointerId);
    });

    board.addEventListener('pointerup', event => {
        if (event.pointerId !== swipe?.id) return;
        const x = event.clientX - swipe.x;
        const y = event.clientY - swipe.y;
        swipe = undefined;
        if (Math.max(Math.abs(x), Math.abs(y)) < 24) return;
        if (Math.abs(x) > Math.abs(y)) play(x > 0 ? 'right' : 'left');
        else play(y > 0 ? 'down' : 'up');
    });

    board.addEventListener('lostpointercapture', event => {
        if (event.pointerId === swipe?.id) swipe = undefined;
    });

    render('Partida lista.');
    root.querySelector('[data-game-ui]').hidden = false;
}

const gameRoot = globalThis.document?.querySelector('[data-fusion]');
if (gameRoot) mount(gameRoot);
