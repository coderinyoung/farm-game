# Farm Game

A text-based farming game written in Java. You start with $20, buy seeds, water your crops every day and harvest them when they're ready. The goal is to make as much money as you can.

## How to play

Each day you can:

1. **Plant seeds:** buy a tomato, lettuce or basil seed
2. **Water a plant:** every plant needs water each day
3. **Harvest a crop:** sell a fully grown crop
4. **Display planted crops:** see each plant's growth and water status
5. **Skip to the next day:** your crops grow overnight
6. **End the game**

| Crop    | Seed cost | Days to grow | Sell price |
|---------|-----------|--------------|------------|
| Tomato  | $3        | 2            | $6         |
| Basil   | $3        | 3            | $8         |
| Lettuce | $4        | 4            | $10        |

**Rules**

- A plant that isn't watered by the end of the day dies.
- A crop has to be harvested on the day it's ready, or it rots overnight.
- You can only buy seeds you can afford.

## How to run

You need Java (JDK 8 or newer).

```bash
git clone https://github.com/coderinyoung/farm-game.git
cd farm-game
javac *.java
java Main
```

## Sample output

```
Welcome to Day 1
Bank Account: 20.00
1. Plant Seeds
2. Water Plant
3. Harvest crop
4. Display Planted Crops
5. Skip to next day
6. End Game
Enter Selection:
1
Selection:
1. Name: tomato | Watered: false | Growth: 0/2 | Seed Cost: 3.00 | Sell Price: 6.00
2. Name: lettuce | Watered: false | Growth: 0/4 | Seed Cost: 4.00 | Sell Price: 10.00
3. Name: basil | Watered: false | Growth: 0/3 | Seed Cost: 3.00 | Sell Price: 8.00
Enter Selection (1 - 3):
1
Planted Crops:
1. tomato (0/2) | Watered: false
```

## Project structure

| File         | What it does |
|--------------|--------------|
| `Plant.java` | Abstract base class for every plant: growth, watering, sorting and equality |
| `Crop.java`  | A plant that can be harvested and sold |
| `Farm.java`  | The game rules: money, days, planting, watering, harvesting and the end of each day |
| `Main.java`  | Runs the game: shows the menu, reads the player's input and calls `Farm` |

The game rules (`Farm`, `Plant`, `Crop`) are kept separate from the input and output (`Main`), so the same classes could be reused with a different interface.

## What I practised

- Object-oriented design with an abstract class (`Plant`) and inheritance (`Crop extends Plant`)
- Implementing `Comparable` to sort plants by growing time
- Overriding `equals` and `toString`
- Managing a changing list of objects with `ArrayList`
- Validating user input with `Scanner` so invalid entries don't crash the game

## Ideas for the future

- A way to win, such as reaching $100 by day 15
- Random weather, where rain waters every crop for free
- More crops, and selling prices that change over time
