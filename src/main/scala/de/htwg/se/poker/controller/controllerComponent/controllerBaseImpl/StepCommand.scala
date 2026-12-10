package de.htwg.se.poker.controller.controllerComponent.controllerBaseImpl

import de.htwg.se.poker.model.tableComponent.TableInterface
import de.htwg.se.poker.util.Command

private[controllerBaseImpl] class StepCommand(controller: Controller, after: (TableInterface, GameState)) extends Command {
  private val before: (TableInterface, GameState) = (controller.table, controller.state)

  override def doStep(): Unit = set(after)

  override def undoStep(): Unit = set(before)

  override def redoStep(): Unit = set(after)

  private def set(snapshot: (TableInterface, GameState)): Unit = {
    controller.table = snapshot._1
    controller.state = snapshot._2
  }
}
