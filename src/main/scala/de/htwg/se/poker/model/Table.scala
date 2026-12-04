package de.htwg.se.poker.model

case class Table(players: List[Player], deck: Deck, board: List[Card], pot: Int) {
  def newRound: Table = newRound(RandomShuffle)

  def newRound(strategy: ShuffleStrategy): Table = {
    val (handCards, rest) = Deck().shuffle(strategy).deal(players.size * 2)
    val dealt = players.zip(handCards.grouped(2).toList).map(pair => pair._1.copy(hand = pair._2))
    Table(dealt, rest, Nil, pot)
  }

  def flop: Table = Flop.deal(this)
  def turn: Table = Turn.deal(this)
  def river: Table = River.deal(this)

  def bet(amount: Int): Table = {
    val after = players.map(p => p.bet(amount))
    val paid = players.map(p => p.chips).sum - after.map(p => p.chips).sum
    copy(players = after, pot = pot + paid)
  }

  def reveal(n: Int): Table = {
    val (dealt, rest) = deck.deal(n)
    copy(board = board ++ dealt, deck = rest)
  }

  override def toString: String = {
    val boardText = if (board.isEmpty) "-" else board.mkString(", ")
    val header = s"Pot: $pot | Board: $boardText"
    players.map(p => p.toString).prepended(header).mkString("\n")
  }
}

object Table {
  def apply(names: List[String]): Table =
    Table(names.map(name => Player(name, 1000, Nil)), Deck(), Nil, 0)
}