package de.htwg.se.poker

import com.google.inject.Guice
import scala.io.StdIn.readLine
import de.htwg.se.poker.aview.Tui
import de.htwg.se.poker.aview.gui.SwingGui
import de.htwg.se.poker.controller.controllerComponent.ControllerInterface

object Poker {
  def main(args: Array[String]): Unit = {
    val injector = Guice.createInjector(new PokerModule)
    val controller = injector.getInstance(classOf[ControllerInterface])
    val tui = injector.getInstance(classOf[Tui])
    val gui = injector.getInstance(classOf[SwingGui])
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