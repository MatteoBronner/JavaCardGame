# Java Card Game

A small personal project to practise Java and object-oriented programming, following the MVC pattern.

The goal is to model the common elements and actions of card games, then add the rules and players of different games.

## Current state

- A 52-card deck that can be shuffled, drawn from and printed
- A hand that can hold any number of cards
- A small test program that shuffles a deck and draws every card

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

To choose how many times the deck is shuffled (10 by default), add a number:

```
java -cp bin cardgame.controller.Test 3
```

## Authors

- **Matteo Bronner** ([@MatteoBronner](https://github.com/MatteoBronner)): main author
- **Claude Code**: co-author, used to correct mistakes and help with more complicated concepts
