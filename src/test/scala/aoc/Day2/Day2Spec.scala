package aoc.Day2

import org.scalatest.matchers.must.Matchers.mustBe
import org.scalatest.wordspec.AnyWordSpec

class Day2Spec extends AnyWordSpec {

  private val day2 = Day2()

  "findDistance" should {

    "1 when r to o" in {
      day2.findDistance("r", "o") mustBe 1
    }

    "2 when r to y" in {
      day2.findDistance("r", "y") mustBe 2
    }

    "3 when r to g" in {
      day2.findDistance("r", "g") mustBe 3
    }

    "4 when r to b" in {
      day2.findDistance("r", "b") mustBe 4
    }

    "5 when r to v" in {
      day2.findDistance("r", "v") mustBe 5
    }

    "1 when o to y" in {
      day2.findDistance("o", "y") mustBe 1
    }

    "2 when o to g" in {
      day2.findDistance("o", "g") mustBe 2
    }

    "3 when o to b" in {
      day2.findDistance("o", "b") mustBe 3
    }

    "4 when o to v" in {
      day2.findDistance("o", "v") mustBe 4
    }

    "5 when o to r" in {
      day2.findDistance("o", "r") mustBe 5
    }

    "6 when r to r" in {
      day2.findDistance("r", "r") mustBe 6
    }

    "6 when g to g" in {
      day2.findDistance("g", "g") mustBe 6
    }

  }

  "sumDistance" should {

    "handle one move" in {
      day2.sumDistance("o") mustBe 1
    }

    "handle two moves" in {
      day2.sumDistance("og") mustBe 3
    }

    "do example 1" in {
      day2.sumDistance("obbvb") mustBe 16
    }
    "do example 2" in {
      day2.sumDistance("roygbv") mustBe 11
    }
    "do example 3" in {
      day2.sumDistance("vbgyor") mustBe 30
    }
    "do example 4" in {
      day2.sumDistance("vvvvvv") mustBe 35
    }
  }

  "reorderProgram" should {

    "1 char" in {
      day2.reorderProgram("r") mustBe "r"
    }

    "2 char" in {
      day2.reorderProgram("or") mustBe "ro"
    }

    "just ors" in {
      day2.reorderProgram("ororrrooror") mustBe "rrrrrrooooo"
    }

    "all letters" in {
      day2.reorderProgram("roygbv") mustBe "rvbgyo"
    }
  }
}
