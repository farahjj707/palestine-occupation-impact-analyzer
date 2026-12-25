# Palestine Occupation Impact Analyzer

## Overview

A Java-based desktop application designed to manage, analyze, and visualize the humanitarian and social impact of occupation on Palestinian regions.

The project provides interactive graphical interfaces for managing regional information, analyzing statistics, and presenting data through tables and charts.

## Features

- Add, edit, delete, and view regional records.
- Analyze the impact on healthcare and hospitals.
- Analyze the impact on education, schools, and displaced students.
- Manage information about affected people and prisoners.
- Monitor and simulate border opening and closure.
- Compare regional impact statistics.
- Visualize data using tables and bar charts.
- Validate user inputs.

## Technologies

- Java
- Java Swing
- Java AWT
- Object-Oriented Programming (OOP)
- Java Collections
- Multithreading
- Event-Driven Programming

## Programming Concepts

- Inheritance
- Polymorphism
- Abstraction
- Encapsulation
- Interfaces
- Exception handling
- Sorting and data analysis
- GUI development

## How to Run

1. Clone or download the repository.
2. Open the project using IntelliJ IDEA or Eclipse.
3. Configure the Java SDK (JDK 23, as specified in the project settings).
4. Run `mainn.java` inside the `occupation` package.

## Data Disclaimer

The application uses predefined demonstration data stored in memory. It is an educational software project and does not provide verified real-time statistics or live border information.

## Project Purpose

This project demonstrates the practical application of object-oriented programming, graphical user interfaces, multithreading, and data visualization in addressing humanitarian issues.

## Application architecture

![Data and GUI architecture](docs/architecture.svg)

## Build and tests
```sh
mkdir -p build
javac -d build src/occupation/*.java tests/occupation/DomainTests.java
java -Djava.awt.headless=true -cp build occupation.DomainTests
```

Tests cover record identity, threshold boundaries and status recomputation. CI builds a JAR with the application's images. The data and impact labels are educational demonstration data; no live data feed is connected.
