package aoc.Day5

import org.scalatest.matchers.must.Matchers.mustBe
import org.scalatest.wordspec.AnyWordSpec

class Day5Spec extends AnyWordSpec {

  private val day5 = Day5()

  "updateScreenWithButtonPress" should {

    "for normal button press" when {
      "update display when initial empty" in {
        day5.updateScreenWithButtonPress("0", "[3]") mustBe "3"
        day5.updateScreenWithButtonPress("0", "[2]") mustBe "2"
      }

      "update display pressed twice" in {
        day5.updateScreenWithButtonPress("0", "[33]") mustBe "33"
      }

      "update display when not empty" in {
        day5.updateScreenWithButtonPress("3", "[3]") mustBe "33"
        day5.updateScreenWithButtonPress("3", "[2]") mustBe "32"
      }
    }

    "for multiply button press" when {

      "update when zero" in {
        day5.updateScreenWithButtonPress("0", "[*11]") mustBe "0"
      }

      "update when not zero" in {
        day5.updateScreenWithButtonPress("123", "[*11]") mustBe "1353"
      }

    }

    "for divide button press" when {

      "update" in {
        day5.updateScreenWithButtonPress("118", "[/7]") mustBe "16"
        day5.updateScreenWithButtonPress("16", "[/7]") mustBe "2"
      }

    }

    "for replace button press" when {

      "replace" in {
        day5.updateScreenWithButtonPress("101", "[1->8]") mustBe "808"
        day5.updateScreenWithButtonPress("0", "[0->8]") mustBe "8"
      }

    }

    "for oct button press" when {

      "octal" in {
        day5.updateScreenWithButtonPress("123", "[oct]") mustBe "173"
        day5.updateScreenWithButtonPress("173", "[oct]") mustBe "255"
      }

      "can't go above 4 dig" in {
        day5.updateScreenWithButtonPress("4096", "[*2]") mustBe "8192"
        day5.updateScreenWithButtonPress("8192", "[*2]") mustBe "8192"

      }

    }

    "for bksp button press" when {

      "backspace" in {
        day5.updateScreenWithButtonPress("26", "[bksp]") mustBe "2"
        day5.updateScreenWithButtonPress("2", "[bksp]") mustBe "0"
        day5.updateScreenWithButtonPress("0", "[bksp]") mustBe "0"
      }

    }
  }

  "do up to three buttons and return a number" in {
    day5.doButtonPresses(List("[9]","[oct]","[bksp]")) mustBe 1
    day5.doButtonPresses(List("[9]")) mustBe 9
    day5.doButtonPresses(List("[9]","[*9]","[*9]")) mustBe 729
  }

  "do calc" in {
    day5.sumAllResultsFromAllButtonCombos(List("[9]", "[*9]", "[/2]", "[1->9]", "[oct]", "[bksp]")) mustBe 4268
  }

  "do calc2" in {
    day5.sumAllResultsFromAllButtonCombosPt2(List("[9]", "[*9]", "[/2]", "[1->9]", "[oct]", "[bksp]")) mustBe 35332647
  }


}
