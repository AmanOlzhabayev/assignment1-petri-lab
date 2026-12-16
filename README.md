## Petri Lab: Grow Your First Colony

## 1. Overview

This project is a simple simulation of a microbial colony written in Java. The Microbe class represents individual microbes, while the PetriDish class manages a collection of microbes using an array. Microbes can eat, consume energy, reproduce and die. The simulation runs for eight ticks and displays the colony's condition after each tick. The project also includes twelve tests.

## 2. Compile and Run

Requirements: Java 17 or higher.

Compile the project:

javac -d out src/*.java

Run the simulation:

java -cp out Main

Run the tests:

java -cp out PetriTests

## 3. Results and class diagram

## Simulation Results

![Simulation results](docs/screenshots/main.png)


## Test Results

![Test results](docs/screenshots/tests.png)

All 12 tests passed successfully.

## UML Class Diagram

![UML diagram](docs/classes.png)

## 4.  Reflection

Why are there no setters for species, energy and generation?

The species should not change after a microbe is created. Energy is controlled by methods such as eat(), live() and divide(). Generation changes when a daughter microbe is created. This protects the internal state of the object.

Why does tick() save the original count?

The original count is saved because new microbes should not be processed during the same tick in which they are created. Although their initial energy is too low to divide immediately, saving the count keeps the simulation logic consistent.

What bug did I encounter and how did I fix it?

One problem was incorrect placement of curly brackets. I accidentally closed the main method before adding all the statements. This caused compilation errors. I fixed the problem by moving the closing bracket to the correct position.

## 5.  AI Use

I compiled the Java classes and set up the project. I used ChatGPT to explain me the Java concepts, fix errors on code, implementations and test cases, identify syntax errors, and guided me to create the README structure. I typed the Java code in IntelliJ IDEA and ran the simulation and tests.
