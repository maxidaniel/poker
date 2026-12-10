package de.htwg.se.poker.controller.controllerComponent.controllerBaseImpl

import de.htwg.se.poker.controller.controllerComponent.ControllerInterface
import de.htwg.se.poker.model.tableComponent.TableInterface
import de.htwg.se.poker.util.{Observable, UndoManager}

class Controller(var table: TableInterface) extends Observable with ControllerInterface {
  var state: GameState = WaitingState
  private val undoManager = new UndoManager

  def newRound(): Unit = doStep((table, _) => (table.newRound, PreFlopState))

  def flop(): Unit = doStep((table, state) => state.flop(table))

  def turn(): Unit = doStep((table, state) => state.turn(table))

  def river(): Unit = doStep((table, state) => state.river(table))

  def bet(amount: Int): Unit = doStep((table, state) => (table.bet(amount), state))

  def undo(): Unit = {
    undoManager.undoStep()
    notifyObservers()
  }

  def redo(): Unit = {
    undoManager.redoStep()
    notifyObservers()
  }

  private def doStep(step: (TableInterface, GameState) => (TableInterface, GameState)): Unit = {
    val after = step(table, state)
    if (after != (table, state)) undoManager.doStep(new StepCommand(this, after))
    notifyObservers()
  }

  def tableToString: String = table.toString
}
