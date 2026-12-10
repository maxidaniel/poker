package de.htwg.se.poker.controller.controllerComponent.controllerBaseImpl

import org.scalamock.scalatest.MockFactory
import org.scalatest.wordspec.AnyWordSpec
import org.scalatest.matchers.should.Matchers
import de.htwg.se.poker.model.tableComponent.TableInterface

// Der Controller wird hier mit einem Mock des TableInterface getestet.
// So sieht man: Der Controller braucht nur das Interface, nicht die echte Table.
class ControllerMockSpec extends AnyWordSpec with Matchers with MockFactory {
  "A Controller with a mocked table" should {
    "ask the table for a new round and keep the result" in {
      val table = mock[TableInterface]
      val next = mock[TableInterface]
      (() => table.newRound).expects().returning(next).once()
      val controller = new Controller(table)
      controller.newRound()
      controller.table shouldBe next
    }
    "pass the amount to the table when betting" in {
      val table = mock[TableInterface]
      val next = mock[TableInterface]
      (table.bet _).expects(50).returning(next).once()
      val controller = new Controller(table)
      controller.bet(50)
      controller.table shouldBe next
    }
    "give the old table back on undo" in {
      val table = mock[TableInterface]
      val next = mock[TableInterface]
      (table.bet _).expects(50).returning(next).once()
      val controller = new Controller(table)
      controller.bet(50)
      controller.undo()
      controller.table shouldBe table
    }
  }
}
