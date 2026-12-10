package de.htwg.se.poker.aview

import java.io.ByteArrayOutputStream
import org.scalamock.scalatest.MockFactory
import org.scalatest.wordspec.AnyWordSpec
import org.scalatest.matchers.should.Matchers
import de.htwg.se.poker.controller.controllerComponent.ControllerInterface

// Die Tui wird hier mit einem Mock des ControllerInterface getestet.
// So sieht man: Die Tui braucht nur das Interface, nicht den echten Controller.
class TuiMockSpec extends AnyWordSpec with Matchers with MockFactory {
  def silently(action: => Unit): Unit = Console.withOut(new ByteArrayOutputStream())(action)

  // Ein Mock-Controller, bei dem sich die Tui als Observer anmelden darf
  def mockController(): ControllerInterface = {
    val controller = mock[ControllerInterface]
    (controller.add _).expects(*).once()
    controller
  }

  "The Tui with a mocked controller" should {
    "call newRound on 'n'" in {
      val controller = mockController()
      (controller.newRound _).expects().once()
      new Tui(controller).processInput("n")
    }
    "call undo on 'u' and redo on 'y'" in {
      val controller = mockController()
      (controller.undo _).expects().once()
      (controller.redo _).expects().once()
      val tui = new Tui(controller)
      tui.processInput("u")
      tui.processInput("y")
    }
    "pass a valid amount to bet" in {
      val controller = mockController()
      (controller.bet _).expects(50).once()
      new Tui(controller).processInput("b 50")
    }
    "never call bet with an invalid amount" in {
      val controller = mockController()
      (controller.bet _).expects(*).never()
      silently(new Tui(controller).processInput("b abc"))
    }
  }
}
