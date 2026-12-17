package de.htwg.se.poker

import com.google.inject.Guice
import org.scalatest.wordspec.AnyWordSpec
import org.scalatest.matchers.should.Matchers
import de.htwg.se.poker.aview.Tui
import de.htwg.se.poker.controller.controllerComponent.ControllerInterface
import de.htwg.se.poker.controller.controllerComponent.controllerBaseImpl.Controller

class PokerModuleSpec extends AnyWordSpec with Matchers {
  "The PokerModule" should {
    "bind the ControllerInterface to the Controller" in {
      val injector = Guice.createInjector(new PokerModule)
      injector.getInstance(classOf[ControllerInterface]) shouldBe a[Controller]
    }
    "give the same controller every time" in {
      val injector = Guice.createInjector(new PokerModule)
      injector.getInstance(classOf[ControllerInterface]) should be theSameInstanceAs injector.getInstance(classOf[ControllerInterface])
    }
    "start with a table for Alex and Max" in {
      val injector = Guice.createInjector(new PokerModule)
      val names = injector.getInstance(classOf[ControllerInterface]).players.map(player => player.name)
      names shouldBe List("Alex", "Max")
    }
    "inject that controller into the Tui" in {
      val injector = Guice.createInjector(new PokerModule)
      val tui = injector.getInstance(classOf[Tui])
      tui.processInput("n")
      injector.getInstance(classOf[ControllerInterface]).players.head.hand.size shouldBe 2
    }
  }
}
