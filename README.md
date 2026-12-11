# Poker

[![Scala CI](https://github.com/maxidaniel/poker/actions/workflows/scala.yml/badge.svg)](https://github.com/maxidaniel/poker/actions/workflows/scala.yml)
[![Coverage Status](https://coveralls.io/repos/github/maxidaniel/poker/badge.svg?branch=main)](https://coveralls.io/github/maxidaniel/poker?branch=main)

Texas Hold'em Poker in Scala, Software Engineering an der HTWG Konstanz.

## Architektur

Das Spiel folgt MVC und ist in zwei Komponenten geteilt. Jede Komponente hat ein Interface (außen) und eine Implementierung (innen):

| Komponente | Interface | Implementierung |
| --- | --- | --- |
| Controller | `controllerComponent.ControllerInterface` | `controllerComponent.controllerBaseImpl.Controller` |
| Table (Model) | `model.tableComponent.TableInterface` | `model.tableComponent.tableBaseImpl.Table` |

- Tui und GUI kennen nur das `ControllerInterface`, der Controller kennt nur das `TableInterface`.
- Die Komponenten werden mit ScalaMock isoliert getestet (`TuiMockSpec`, `ControllerMockSpec`).
- Nur `Poker.scala` baut die Implementierungen zusammen.

## Starten und testen

```
sbt run
sbt test
```
