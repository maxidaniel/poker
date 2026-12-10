package de.htwg.se.poker

import scala.io.StdIn.readLine
import de.htwg.se.poker.aview.Tui
import de.htwg.se.poker.aview.gui.SwingGui
import de.htwg.se.poker.controller.controllerComponent.ControllerInterface
import de.htwg.se.poker.controller.controllerComponent.controllerBaseImpl.Controller
import de.htwg.se.poker.model.tableComponent.tableBaseImpl.Table

object Poker {
  def main(args: Array[String]): Unit = {
    val controller: ControllerInterface = new Controller(Table("Alex Max".split(" ").toList))
    val tui = new Tui(controller)
    val gui = new SwingGui(controller)
    controller.notifyObservers()
    run(tui)
    gui.dispose()
  }

  def run(tui: Tui): Unit = {
    print(tui.prompt)
    Option(readLine()) match {
      case Some(input) if input != "q" =>
        tui.processInput(input)
        run(tui)
      case _ =>
    }
  }
}