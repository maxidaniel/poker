package de.htwg.se.poker.controller.controllerComponent

// Das, was die View von einem Spieler wissen muss - ohne das Model zu kennen.
case class PlayerView(name: String, chips: Int, hand: List[CardView])
