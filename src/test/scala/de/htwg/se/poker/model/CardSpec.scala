package de.htwg.se.poker.model

import org.scalatest.wordspec.AnyWordSpec
import org.scalatest.matchers.should.Matchers

class CardSpec extends AnyWordSpec with Matchers {
  "A Card" when {
    "created as 14 of Pik" should {
      val card = Card("Pik", 14)
      "have suit Pik" in {
        card.suit shouldBe "Pik"
      }
      "have value 14" in {
        card.value shouldBe 14
      }
      "print as '14 of Pik'" in {
        card.toString shouldBe "14 of Pik"
      }
      "have the short name 'A♠'" in {
        card.short shouldBe "A♠"
      }
      "be black" in {
        card.isRed shouldBe false
      }
    }
    "a picture card" should {
      "use B, D and K as short names" in {
        List(11, 12, 13).map(v => Card("Kreuz", v).short) shouldBe List("B♣", "D♣", "K♣")
      }
    }
    "a number card" should {
      "use its number as short name" in {
        Card("Herz", 10).short shouldBe "10♥"
      }
      "show the suit symbols ♦ and ♣" in {
        Card("Karo", 2).short shouldBe "2♦"
        Card("Kreuz", 3).short shouldBe "3♣"
      }
    }
    "a Herz or Karo card" should {
      "be red" in {
        Card("Herz", 2).isRed shouldBe true
        Card("Karo", 2).isRed shouldBe true
      }
    }
    "a card with an unknown suit" should {
      "keep the suit name in the short name" in {
        Card("Stern", 5).short shouldBe "5Stern"
      }
    }
  }
}