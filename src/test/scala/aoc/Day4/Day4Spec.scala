package aoc.Day4

import org.scalatest.matchers.must.Matchers.mustBe
import org.scalatest.wordspec.AnyWordSpec

class Day4Spec extends AnyWordSpec {

  private val day4 = Day4()

  "findMinimumInstructionSize" should {

    "when 1 char" in {
      day4.findMinimumInstructionSize("r") mustBe 1
    }

    "when 2 diff char" in {
      day4.findMinimumInstructionSize("rg") mustBe 2
    }

    "when 3 diff char" in {
      day4.findMinimumInstructionSize("rgb") mustBe 3
    }

    "when 3 diff char 2" in {
      day4.findMinimumInstructionSize("rbgb") mustBe 4
    }

    "when partial cont" in {
      day4.findMinimumInstructionSize("rbgr") mustBe 3
    }

    "when repeating char" in {
      day4.findMinimumInstructionSize("rrr") mustBe 1
    }

    "when repeating 2 char" in {
      day4.findMinimumInstructionSize("rvrvrv") mustBe 2
    }

    "when repeating 3 char" in {
      day4.findMinimumInstructionSize("rgbrgbrgbr") mustBe 3
    }

    "when illegible 1 " in {
      day4.findMinimumInstructionSize("?") mustBe 1
    }

    "when illegible with 2 chars" in {
      day4.findMinimumInstructionSize("?rv") mustBe 2
    }

    "when illegible with 5 chars in multiple groups" in {
      day4.findMinimumInstructionSize("o??v???y") mustBe 5
    } 

    "when illegible next example" in {
      day4.findMinimumInstructionSize("??bg?v??") mustBe 4
    }

    "when only one other char than ?" in {
      day4.findMinimumInstructionSize("??b?????") mustBe 1
    }

    "when illegible 3 " in {
      day4.findMinimumInstructionSize("???") mustBe 1
    }

    "when letter + q " in {
      day4.findMinimumInstructionSize("o?") mustBe 1
    }

    "ignore ? at end" in {
      day4.findMinimumInstructionSize("v?o????") mustBe 3
    }
    
    "only ? at the end so ignore them" in {
      day4.findMinimumInstructionSize("yroy????") mustBe 3
    }
    
    "ignore ? at start" in {
      day4.findMinimumInstructionSize("????vy") mustBe 2
    }
    
    "ignore ? at start and end" in {
      day4.findMinimumInstructionSize("????vy?") mustBe 2
    }
    
    "come on" in {
      day4.findMinimumInstructionSize("g??b") mustBe 2
    }
    
    "next one" in {
      day4.findMinimumInstructionSize("?bv?b") mustBe 3
    }
    
    "ugh" in {
      day4.findMinimumInstructionSize("b???g??") mustBe 3 //bgxbgxb
    }

  }

  "sumMinInstructions" should {
    "do it" in {
      day4.sumMinInstructions(List("rgbrgbrgbr","?rv","o??v???y","??bg?v??","??b?????","???")) mustBe 16
    }
  }

  "sumMinInstructionsPt2" should {
    "do it" in {
      day4.sumMinInstructionsPt2(List("rro??", "?g", "?g???", "??r?????", "??g?", "??", "yy?v?o", "???v", "b?g??", "?y??v?or", "????r?o", "??", "?????", "?r??v?r")) mustBe 16
    }
    "do it2" in {
      day4.sumMinInstructionsPt2(List("??", "rro??")) mustBe 3
    }
  }
}
