package de.htwg.se.poker.model

case class Card(suit: String, value: Int) {
  override def toString: String = s"$value of $suit"

  // Kurzform fuer die GUI, z. B. "A♠" oder "10♥"
  def short: String = valueName + suitSymbol

  // Herz und Karo werden in der GUI rot gezeichnet
  def isRed: Boolean = suit == "Herz" || suit == "Karo"

  private def valueName: String = value match {
    case 11 => "B"
    case 12 => "D"
    case 13 => "K"
    case 14 => "A"
    case _  => value.toString
  }

  private def suitSymbol: String = suit match {
    case "Pik"   => "♠"
    case "Herz"  => "♥"
    case "Karo"  => "♦"
    case "Kreuz" => "♣"
    case _       => suit
  }
}
