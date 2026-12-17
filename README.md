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
- Die GUI bekommt ihre Daten als `CardView` und `PlayerView` vom Controller und kennt das Model nicht.
- Jedes Interface hat im Companion Object eine Factory (`ControllerInterface(...)`, `TableInterface(...)`).
- Dependency Injection mit Google Guice: `PokerModule` legt fest, welches Interface welche Instanz bekommt. `Poker.scala` holt sich alles vom Injector.
- `ArchitectureSpec` prüft diese Regeln mit ArchUnit: MVC-Schichten, keine Zyklen, kein Zugriff auf `...BaseImpl` von außen.

## Starten und testen

```
sbt run
sbt test
```
