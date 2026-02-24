English version below

Deutsche Version:
# PinguSim – Populationssimulation

Eine Java-basierte Simulation von Populationsdynamiken zwischen
verschiedenen Organismen in einem gemeinsamen Ökosystem. Das Projekt
modelliert die Wechselwirkungen zwischen Pflanzen, Hamstern, Pinguinen
und Wölfen in einer gitterbasierten Umgebung.

## Über das Projekt

Dieses Projekt entstand im Rahmen einer universitären Programmierveranstaltung.
Ich war verantwortlich für die Implementierung der gesamten Simulationslogik,
einschließlich des Lebenszyklus aller Organismen, Bewegung, Fressverhalten
und Fortpflanzungsregeln.

Die Simulation läuft auf einem 1D-Array, das ein 2D-Spielfeld darstellt.
Jeder Organismus belegt eine Zelle und interagiert pro Tick mit seinen
Nachbarn.

## Was ich implementiert habe

- `Plant` – passives Wachstum und Fortpflanzungslogik
- `MovingCell` – abstrakte Basisklasse mit Bewegungs-, Fress- und
  Fortpflanzungsverhalten
- `Hamster`, `Pingu`, `Wolf` – individuelle Organismenlogik mit eigenen
  Nahrungsketten und Überlebensmechaniken
- `Simulation.tick()` – die zentrale Simulationsschleife, die alle
  Interaktionen pro Schritt koordiniert

## Technologien

- Java
- IntelliJ IDEA
- Gradle

## Ausführen

Repository klonen und die Klasse `Main` starten. Eine grafische Oberfläche
öffnet sich, mit der die Simulation live beobachtet und Parameter zur
Laufzeit angepasst werden können.

## Interessante Beobachtung

Durch Anpassen der Parameter in `SimConfig` lässt sich ein
**Gleichgewicht** erreichen – ein stabiler Zustand, in dem keine
Population vollständig ausstirbt oder dominiert. Dieses Gleichgewicht
zu finden ist eine der spannendsten Herausforderungen des Projekts.



English Version:
# PinguSim – Population Simulation

A Java-based simulation of population dynamics between different organisms
in a shared ecosystem. This project models the interactions between Plants,
Hamsters, Penguins, and Wolves on a grid-based environment.

## About the Project

This project was developed as part of a university programming course.
I was responsible for implementing the core simulation logic, including
the lifecycle behavior of all organisms, movement, feeding mechanics,
and reproduction rules.

The simulation runs on a 1D array representing a 2D grid. Each organism
occupies a cell and interacts with its neighbors every tick.

## What I Implemented

- `Plant` – passive growth and reproduction logic
- `MovingCell` – abstract base class with movement, eating, and
  reproduction behavior
- `Hamster`, `Pingu`, `Wolf` – individual organism logic with unique
  food chains and survival mechanics
- `Simulation.tick()` – the main simulation loop coordinating all
  organism interactions per step

## Tech Stack

- Java
- IntelliJ IDEA
- Gradle

## How to Run

Clone the repository and run the `Main` class. A UI will launch that
lets you watch the simulation live and adjust parameters at runtime.

## Interesting Observations

By tweaking the parameters in `SimConfig`, it is possible to reach an
**equilibrium** — a stable state where no population completely dies out
or dominates. Finding this balance is one of the more interesting
challenges of the project.

