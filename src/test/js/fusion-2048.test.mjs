import test from 'node:test';
import assert from 'node:assert/strict';
import { continueGame, move, newGame } from '../../main/resources/static/js/fusion-2048.mjs';

const gameWith = board => ({ board, score: 0, status: 'playing', reachedGoal: false });
const zeros = count => Array(count).fill(0);
const placeLast = () => 0.899;
const base = gameWith([2, 0, 2, 0, 4, 0, 4, 0, ...zeros(8)]);

const cases = {
    left: [4, 0, 0, 0, 8, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 0],
    right: [0, 0, 0, 4, 0, 0, 0, 8, 0, 0, 0, 0, 0, 0, 2, 0],
    up: [2, 0, 2, 0, 4, 0, 4, 0, ...zeros(8)],
    down: [0, 0, 0, 0, 0, 0, 0, 0, 2, 0, 2, 0, 4, 2, 4, 0]
};

for (const [direction, expected] of Object.entries(cases)) {
    test(`moves ${direction}`, () => {
        const start = direction === 'up'
            ? gameWith([...zeros(8), ...base.board.slice(0, 8)])
            : base;
        const result = move(start, direction, direction === 'up' ? () => 0 : placeLast);
        const board = expected.slice();
        if (direction === 'up') board[1] = 2;
        assert.deepEqual(result.board, board);
        assert.equal(result.score, ['left', 'right'].includes(direction) ? 12 : 0);
    });
}

test('merges each tile only once and adds all merged values to the score', () => {
    const start = gameWith([2, 2, 4, 4, 2, 2, 2, 2, ...zeros(8)]);
    const result = move({ ...start, score: 10 }, 'left', () => 0);
    assert.deepEqual(result.board.slice(0, 8), [4, 8, 2, 0, 4, 4, 0, 0]);
    assert.equal(result.score, 30);
    assert.deepEqual(start.board.slice(0, 4), [2, 2, 4, 4]);
});

test('does not add a tile when the board stays unchanged', () => {
    const start = gameWith([2, ...zeros(15)]);
    assert.equal(move(start, 'left', () => assert.fail('unexpected random draw')), start);
});

test('starts or resets with two distinct tiles, zero score and no win', () => {
    const draws = [0, 0.89, 0, 0.9];
    assert.deepEqual(newGame(() => draws.shift()), gameWith([2, 4, ...zeros(14)]));
});

test('pauses on victory and can continue', () => {
    const result = move(gameWith([1024, 1024, ...zeros(14)]), 'left', () => 0);
    assert.equal(result.status, 'won');
    assert.equal(result.score, 2048);
    assert.equal(move(result, 'right'), result);
    const resumed = continueGame(result);
    assert.equal(resumed.status, 'playing');
    assert.equal(move(resumed, 'right', () => 0).status, 'playing');
});

test('loses when the last spawn leaves no adjacent equals', () => {
    const start = gameWith([2, 4, 2, 4, 4, 2, 4, 2, 2, 4, 2, 4, 2, 4, 2, 0]);
    const result = move(start, 'right', () => 0.99);
    assert.equal(result.status, 'lost');
    assert.equal(move(result, 'up'), result);
});

test('keeps playing on a full board with a vertical merge available', () => {
    const start = gameWith([2, 4, 2, 4, 4, 2, 4, 2, 4, 2, 2, 4, 2, 4, 2, 0]);
    const result = move(start, 'right', () => 0.99);
    assert.equal(result.status, 'playing');
});
