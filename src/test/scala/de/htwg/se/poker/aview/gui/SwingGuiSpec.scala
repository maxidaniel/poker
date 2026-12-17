package de.htwg.se.poker.aview.gui

import java.io.ByteArrayOutputStream
import scala.swing.{Label, Swing}
import org.scalatest.wordspec.AnyWordSpec
import org.scalatest.matchers.should.Matchers
import de.htwg.se.poker.aview.Tui
import de.htwg.se.poker.controller.controllerComponent.CardView
import de.htwg.se.poker.controller.controllerComponent.controllerBaseImpl.Controller
import de.htwg.se.poker.model.tableComponent.tableBaseImpl.Table

class SwingGuiSpec extends AnyWordSpec with Matchers {
  // wartet, bis die GUI im Swing-Thread fertig neu gezeichnet hat
  def waitForGui(): Unit = Swing.onEDTWait(())

  def silently(action: => Unit): Unit = Console.withOut(new ByteArrayOutputStream())(action)

  def texts(gui: SwingGui): List[String] =
    gui.boardPanel.contents.collect { case l: Label => l.text }.toList

  "The SwingGui" when {
    "created" should {
      val controller = new Controller(Table(List("Alex", "Max")))
      val gui = new SwingGui(controller)
      "register itself at the controller" in {
        controller.subscribers should contain(gui)
      }
      "show an empty pot and an empty board" in {
        gui.potLabel.text shouldBe "Pot: 0"
        texts(gui) shouldBe List("-")
      }
      "show one row for every player" in {
        gui.playersPanel.contents.size shouldBe 2
      }
      "have a title" in {
        gui.title should include("Poker")
        gui.dispose()
      }
    }
    "its buttons are clicked" should {
      val controller = new Controller(Table(List("Alex", "Max")))
      val gui = new SwingGui(controller)
      "deal two cards to every player on 'Neue Runde'" in {
        gui.newRoundButton.doClick()
        waitForGui()
        controller.table.players.map(_.hand.size) shouldBe List(2, 2)
        texts(gui) shouldBe List("-")
      }
      "show 3, 4 and 5 board cards on Flop, Turn and River" in {
        gui.flopButton.doClick()
        waitForGui()
        texts(gui).size shouldBe 3
        gui.turnButton.doClick()
        waitForGui()
        texts(gui).size shouldBe 4
        gui.riverButton.doClick()
        waitForGui()
        texts(gui) shouldBe controller.table.board.map(_.short)
      }
      "take back and bring back the river with Undo and Redo" in {
        gui.undoButton.doClick()
        waitForGui()
        texts(gui).size shouldBe 4
        gui.redoButton.doClick()
        waitForGui()
        texts(gui).size shouldBe 5
      }
      "put the bet of every player into the pot" in {
        gui.amountField.text = "100"
        gui.betButton.doClick()
        waitForGui()
        gui.potLabel.text shouldBe "Pot: 200"
        gui.messageLabel.text shouldBe " "
      }
      "reject an amount that is not a number" in {
        gui.amountField.text = "abc"
        gui.betButton.doClick()
        gui.messageLabel.text shouldBe "Ungültiger Betrag: abc"
        controller.table.pot shouldBe 200
      }
      "reject an amount that is not positive" in {
        gui.amountField.text = "-5"
        gui.betButton.doClick()
        gui.messageLabel.text shouldBe "Ungültiger Betrag: -5"
        controller.table.pot shouldBe 200
        gui.dispose()
      }
    }
    "used together with the Tui" should {
      val controller = new Controller(Table(List("Alex", "Max")))
      val tui = new Tui(controller)
      val gui = new SwingGui(controller)
      "show a round that was started in the Tui" in {
        silently {
          tui.processInput("n")
          tui.processInput("f")
        }
        waitForGui()
        texts(gui).size shouldBe 3
        gui.dispose()
      }
    }
    "showing cards" should {
      val gui = new SwingGui(new Controller(Table(List("Alex", "Max"))))
      "draw Herz and Karo in red" in {
        gui.cardLabel(CardView("A♥", true)).foreground shouldBe java.awt.Color.RED
        gui.cardLabel(CardView("A♦", true)).foreground shouldBe java.awt.Color.RED
      }
      "draw Pik and Kreuz in black" in {
        gui.cardLabel(CardView("A♠", false)).foreground shouldBe java.awt.Color.BLACK
        gui.cardLabel(CardView("A♣", false)).foreground shouldBe java.awt.Color.BLACK
      }
      "make one label for every card" in {
        gui.cardLabels(List(CardView("A♠", false), CardView("10♥", true))).map(_.text) shouldBe List("A♠", "10♥")
      }
      "show the text of the card" in {
        gui.cardLabel(CardView("A♠", false)).text shouldBe "A♠"
        gui.dispose()
      }
    }
  }
}
