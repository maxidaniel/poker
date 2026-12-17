package de.htwg.se.poker.model.tableComponent

import de.htwg.se.poker.model.{Card, Player}
import de.htwg.se.poker.model.tableComponent.tableBaseImpl.Table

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

// Factory: der einzige Weg, von aussen an einen Tisch zu kommen.
object TableInterface {
  def apply(names: List[String]): TableInterface = Table(names)
}
