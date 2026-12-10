package de.htwg.se.poker.model.tableComponent.tableBaseImpl

import de.htwg.se.poker.model.{Card, Deck, Player, RandomShuffle, ShuffleStrategy}
import de.htwg.se.poker.model.tableComponent.TableInterface

case class Table(players: List[Player], deck: Deck, board: List[Card], pot: Int) extends TableInterface {
  def newRound: Table = newRound(RandomShuffle)

  def newRound(strategy: ShuffleStrategy): Table = {
    val (handCards, rest) = Deck().shuffle(strategy).deal(players.size * 2)
    val hands = handCards.grouped(2).toList
    val pairs = players.zip(hands)
    val dealt = pairs.map(pair => pair._1.copy(hand = pair._2))
    Table(dealt, rest, Nil, pot)
  }

  def flop: Table = Flop.deal(this)
  def turn: Table = Turn.deal(this)
  def river: Table = River.deal(this)

  def bet(amount: Int): Table = {
    val payments = players.map(p => amount.min(p.chips))
    copy(players = players.map(p => p.bet(amount)), pot = pot + payments.sum)
  }

  private[tableBaseImpl] def reveal(n: Int): Table = {
    val (dealt, rest) = deck.deal(n)
    copy(board = board ++ dealt, deck = rest)
  }

  override def toString: String = {
    val boardText = if (board.isEmpty) "-" else board.mkString(", ")
    val header = s"Pot: $pot | Board: $boardText"
    val playerLines = players.map(p => p.toString)
    playerLines.prepended(header).mkString("\n")
  }
}

object Table {
  def apply(names: List[String]): Table =
    Table(names.map(name => Player(name, 1000, Nil)), Deck(), Nil, 0)
}