package de.htwg.se.poker.model.tableComponent

import de.htwg.se.poker.model.{Card, Player}

// Schnittstelle der Model-Komponente: Nur das hier darf von aussen benutzt werden.
trait TableInterface {
  def players: List[Player]
  def board: List[Card]
  def pot: Int
  def newRound: TableInterface
  def flop: TableInterface
  def turn: TableInterface
  def river: TableInterface
  def bet(amount: Int): TableInterface
}
