package de.htwg.se.poker.controller.controllerComponent

import de.htwg.se.poker.controller.controllerComponent.controllerBaseImpl.Controller
import de.htwg.se.poker.model.tableComponent.TableInterface
import de.htwg.se.poker.util.Observer

// Schnittstelle der Controller-Komponente: Tui und GUI kennen nur diesen Trait.
trait ControllerInterface {
  def pot: Int
  def board: List[CardView]
  def players: List[PlayerView]
  def newRound(): Unit
  def flop(): Unit
  def turn(): Unit
  def river(): Unit
  def bet(amount: Int): Unit
  def undo(): Unit
  def redo(): Unit
  def tableToString: String
  def add(observer: Observer): Unit
  def notifyObservers(): Unit
}

// Factory: der einzige Weg, von aussen an einen Controller zu kommen.
object ControllerInterface {
  def apply(table: TableInterface): ControllerInterface = new Controller(table)
}
