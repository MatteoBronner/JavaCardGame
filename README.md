# Java Card Game

A small personal project to practise Java and object-oriented programming, following the MVC pattern.

The goal is to model the common elements and actions of card games, then add the rules and players of different games.

## Current state

- A deck of 52 cards (default) or 32 cards (7 to ace), that can be shuffled, drawn from, printed and refilled once empty
- Custom decks of any size, which start empty and are filled card by card
- A hand that can hold any number of cards
- A small test program that shuffles and draws a full 52-card deck, then draws a hand of 5 cards from a 32-card deck

There is no playable game yet.

## Project structure

```
src/cardgame/
├── controller/   Test program
├── exception/    Custom exceptions
└── model/        Card, Deck, Hand, Rank and Suit
```

## Build and run

Requires JDK 21 or later. From the project root:

```
javac -d bin src/cardgame/controller/*.java src/cardgame/exception/*.java src/cardgame/model/*.java
java -cp bin cardgame.controller.Test
```

To choose how many times the 52-card deck is shuffled (10 by default), add a number:

```
java -cp bin cardgame.controller.Test 3
```

## Authors

- **Matteo Bronner** ([@MatteoBronner](https://github.com/MatteoBronner)): main author
- **Claude Code**: co-author, used to correct mistakes and help with more complicated concepts
