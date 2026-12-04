package de.htwg.se.poker.model

case class Card(suit: String, value: Int) {
  override def toString: String = s"$value of $suit"

  // Kurzform fuer die GUI, z. B. "A♠" oder "10♥"
  def short: String =
    Card.valueNames.getOrElse(value, value.toString) + Card.suitSymbols.getOrElse(suit, suit)

  // Herz und Karo werden in der GUI rot gezeichnet
  def isRed: Boolean = suit == "Herz" || suit == "Karo"
}

object Card {
  val valueNames: Map[Int, String] = Map(11 -> "B", 12 -> "D", 13 -> "K", 14 -> "A")
  val suitSymbols: Map[String, String] = Map("Pik" -> "♠", "Herz" -> "♥", "Karo" -> "♦", "Kreuz" -> "♣")
}
