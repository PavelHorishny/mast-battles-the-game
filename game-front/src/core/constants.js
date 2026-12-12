import {Unit} from "@/core/Unit";

export const LAND = [
    { x: 0, y: 22 }, { x: 0, y: 21 }, { x: 0, y: 23 }, { x: 0, y: 24 },
    { x: 0, y: 25 }, { x: 0, y: 26 }, { x: 0, y: 27 }, { x: 0, y: 28 },
    { x: 0, y: 29 }, { x: 0, y: 30 }, { x: 0, y: 31 },

    { x: 1, y: 28 }, { x: 1, y: 29 }, { x: 1, y: 30 }, { x: 1, y: 31 },

    { x: 2, y: 7 }, { x: 2, y: 8 }, { x: 2, y: 31 },

    { x: 3, y: 0 }, { x: 3, y: 7 }, { x: 3, y: 8 }, { x: 3, y: 9 },

    { x: 4, y: 0 }, { x: 4, y: 7 },
    { x: 4, y: 22 }, { x: 4, y: 23 }, { x: 4, y: 24 },

    { x: 5, y: 21 }, { x: 5, y: 22 }, { x: 5, y: 23 },
    { x: 5, y: 24 }, { x: 5, y: 31 },

    { x: 6, y: 12 }, { x: 6, y: 13 },
    { x: 6, y: 22 }, { x: 6, y: 23 }, { x: 6, y: 24 },
    { x: 6, y: 30 }, { x: 6, y: 31 },

    { x: 7, y: 12 }, { x: 7, y: 13 }, { x: 7, y: 14 }, { x: 7, y: 15 },
    { x: 7, y: 23 }, { x: 7, y: 29 }, { x: 7, y: 30 }, { x: 7, y: 31 },

    { x: 8, y: 10 }, { x: 8, y: 11 }, { x: 8, y: 12 },
    { x: 8, y: 13 }, { x: 8, y: 14 }, { x: 8, y: 15 },
    { x: 8, y: 29 }, { x: 8, y: 30 }, { x: 8, y: 31 },

    { x: 9, y: 7 }, { x: 9, y: 8 }, { x: 9, y: 9 },
    { x: 9, y: 10 }, { x: 9, y: 11 }, { x: 9, y: 12 },
    { x: 9, y: 13 }, { x: 9, y: 28 }, { x: 9, y: 29 },
    { x: 9, y: 30 }, { x: 9, y: 31 },

    { x: 10, y: 6 }, { x: 10, y: 7 }, { x: 10, y: 8 },
    { x: 10, y: 9 }, { x: 10, y: 10 }, { x: 10, y: 11 },
    { x: 10, y: 28 }, { x: 10, y: 29 }, { x: 10, y: 30 }, { x: 10, y: 31 },

    { x: 11, y: 5 }, { x: 11, y: 6 }, { x: 11, y: 7 },
    { x: 11, y: 8 }, { x: 11, y: 9 }, { x: 11, y: 10 },
    { x: 11, y: 30 }, { x: 11, y: 31 },

    { x: 12, y: 7 }, { x: 12, y: 8 }, { x: 12, y: 31 },

    { x: 15, y: 13 }, { x: 15, y: 14 },
    { x: 15, y: 23 }, { x: 15, y: 24 }, { x: 15, y: 25 },
    { x: 15, y: 26 }, { x: 15, y: 27 },

    { x: 16, y: 13 }, { x: 16, y: 14 },
    { x: 16, y: 24 }, { x: 16, y: 25 }, { x: 16, y: 26 }, { x: 16, y: 27 },

    { x: 17, y: 12 }, { x: 17, y: 13 },
    { x: 17, y: 26 }, { x: 17, y: 27 },

    { x: 18, y: 10 }, { x: 18, y: 11 }, { x: 18, y: 12 }, { x: 18, y: 13 },
    { x: 18, y: 26 }, { x: 18, y: 27 }, { x: 18, y: 28 }, { x: 18, y: 29 },

    { x: 19, y: 10 }, { x: 19, y: 11 },
    { x: 20, y: 10 }, { x: 20, y: 11 },

    { x: 21, y: 8 }, { x: 21, y: 9 }, { x: 21, y: 10 }, { x: 21, y: 11 },

    { x: 22, y: 3 },

    { x: 23, y: 2 }, { x: 23, y: 3 }, { x: 23, y: 4 }, { x: 23, y: 5 },
    { x: 23, y: 25 }, { x: 23, y: 26 }, { x: 23, y: 27 },

    { x: 24, y: 1 }, { x: 24, y: 2 }, { x: 24, y: 3 }, { x: 24, y: 4 },
    { x: 24, y: 5 }, { x: 24, y: 16 },
    { x: 24, y: 25 }, { x: 24, y: 26 }, { x: 24, y: 27 },
    { x: 24, y: 28 }, { x: 24, y: 29 },

    { x: 25, y: 1 }, { x: 25, y: 2 }, { x: 25, y: 3 }, { x: 25, y: 4 },
    { x: 25, y: 5 },
    { x: 25, y: 14 }, { x: 25, y: 15 }, { x: 25, y: 16 }, { x: 25, y: 17 },
    { x: 25, y: 26 }, { x: 25, y: 27 }, { x: 25, y: 28 },
    { x: 25, y: 29 }, { x: 25, y: 30 },

    { x: 26, y: 1 }, { x: 26, y: 2 }, { x: 26, y: 3 }, { x: 26, y: 4 },
    { x: 26, y: 5 },
    { x: 26, y: 12 }, { x: 26, y: 13 }, { x: 26, y: 14 },
    { x: 26, y: 15 }, { x: 26, y: 16 }, { x: 26, y: 17 },
    { x: 26, y: 26 }, { x: 26, y: 27 }, { x: 26, y: 28 },
    { x: 26, y: 29 }, { x: 26, y: 30 },

    { x: 27, y: 2 }, { x: 27, y: 3 }, { x: 27, y: 4 },
    { x: 27, y: 5 }, { x: 27, y: 6 },
    { x: 27, y: 14 }, { x: 27, y: 15 }, { x: 27, y: 16 },
    { x: 27, y: 28 }, { x: 27, y: 29 },

    { x: 28, y: 4 }, { x: 28, y: 14 }, { x: 28, y: 28 }, { x: 28, y: 29 },

    { x: 30, y: 19 }, { x: 30, y: 20 },

    { x: 31, y: 19 }, { x: 31, y: 20 }, { x: 31, y: 21 }, { x: 31, y: 22 },

    { x: 32, y: 12 }, { x: 32, y: 20 }, { x: 32, y: 21 },
    { x: 32, y: 22 }, { x: 32, y: 23 },

    { x: 33, y: 3 }, { x: 33, y: 4 }, { x: 33, y: 5 }, { x: 33, y: 6 },
    { x: 33, y: 7 }, { x: 33, y: 8 }, { x: 33, y: 9 }, { x: 33, y: 10 },
    { x: 33, y: 11 }, { x: 33, y: 12 }, { x: 33, y: 13 },
    { x: 33, y: 14 }, { x: 33, y: 15 },
    { x: 33, y: 22 }, { x: 33, y: 23 }
];

export const testShip = new Unit({
    id: 'testShip',
    player: true,
    type: 'brig',
    x:10,
    y:16,
    direction:90
});

export const testPort = [
    new Unit({
    id: 'testPort',
        player:true,
    type: 'royalPort',
    x:0,
    y:26,
    direction:0
}), new Unit({
    id: 'testPort2',
        player:false,
        type: 'royalPort',
        x:33,
        y:7,
        direction:0
    }),
new Unit({
    id: 'testPort3',
    player:true,
    type: 'firstLineFort',
    x:11,
    y:5,
    direction:0
}),
new Unit({
    id: 'testPort4',
    player:true,
    type: 'firstLineFort',
    x:8,
    y:15,
    direction:0
}),
new Unit({
    id: 'testPort5',
    player:true,
    type: 'firstLineFort',
    x:10,
    y:28,
    direction:0
}),
new Unit({
    id: 'testPort6',
    player:true,
    type: 'secondLineFort',
    x:4,
    y:7,
    direction:0
}),
new Unit({
    id: 'testPort7',
    player:true,
    type: 'secondLineFort',
    x:5,
    y:21,
    direction:0
}),
new Unit({
    id: 'testPort8',
    player:true,
    type: 'secondLineFort',
    x:7,
    y:23,
    direction:0
}),
new Unit({
    id: 'testPort9',
    type: 'secondLineFort',
    x:27,
    y:6,
    direction:0
}),
    new Unit({
        id: 'testPort10',
        type: 'secondLineFort',
        x:30,
        y:19,
        direction:0
    }),
    new Unit({
        id: 'testPort11',
        type: 'secondLineFort',
        x:32,
        y:12,
        direction:0
    }),
    new Unit({
        id: 'testPort12',
        type: 'firstLineFort',
        x:24,
        y:16,
        direction:0
    }),
    new Unit({
        id: 'testPort13',
        type: 'firstLineFort',
        x:23,
        y:25,
        direction:0
    }),
    new Unit({
        id: 'testPort14',
        type: 'firstLineFort',
        x:22,
        y:3,
        direction:0
    })
]

export const testAnchor = new Unit({
    id: 'testAnchor',
    player:true,
    type: 'anchor',
    x:11,
    y:15,
    direction:0
})

export const ROUTE = [
    {x:10, y:16},
    {x:11, y:16},
    {x:12, y:16}
];