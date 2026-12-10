package de.htwg.se.poker.controller.controllerComponent.controllerBaseImpl

import de.htwg.se.poker.model.tableComponent.TableInterface

trait GameState {
  def flop(table: TableInterface): (TableInterface, GameState) = (table, this)
  def turn(table: TableInterface): (TableInterface, GameState) = (table, this)
  def river(table: TableInterface): (TableInterface, GameState) = (table, this)
}

object WaitingState extends GameState

object PreFlopState extends GameState {
  override def flop(table: TableInterface): (TableInterface, GameState) = (table.flop, FlopState)
}

object FlopState extends GameState {
  override def turn(table: TableInterface): (TableInterface, GameState) = (table.turn, TurnState)
}

object TurnState extends GameState {
  override def river(table: TableInterface): (TableInterface, GameState) = (table.river, RiverState)
}

object RiverState extends GameState