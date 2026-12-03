package aoc.Day1

import org.scalatest.matchers.must.Matchers.mustBe
import org.scalatest.wordspec.AnyWordSpec

import scala.io.Source

class Day1Spec extends AnyWordSpec {

  private val day1 = Day1()
  private val testCase = "57\n57\n55\n57\n76\n78\n57\n45\n43\n78\n43\n76\n43\n78\n57\n45\n57\n76\n43\n43\n76"

  "routine" should {

    "countMap" in {
      day1.countOccurrences(List(1,1,1,2,2,3)) mustBe Map(1 -> 3, 2 -> 2, 3 -> 1)
      day1.countOccurrences(List(2, 2, 1, 2, 1, 3)) mustBe Map(1 -> 2, 2 -> 3, 3 -> 1)
      day1.countOccurrences(List(2, 2, 1, 2, 1, 3,4,5,1)) mustBe Map(1 -> 3, 2 -> 3, 3 -> 1, 4->1, 5 -> 1)
    }

    "product" in {
      day1.multiplyTopThree(Map(1 -> 1, 2 -> 2, 3 -> 3, 4 -> 4, 5 -> 5)) mustBe 60
    }

    "productLeast" in {
      day1.multiplyBottomThree(Map(1 -> 1, 2 -> 2, 3 -> 3, 4 -> 4, 5 -> 5)) mustBe 6
    }

    "suppliedTest" in {
      val srcList = day1.fileToList(Source.fromString(testCase))
      val occ = day1.countOccurrences(srcList)
      day1.multiplyTopThree(occ) mustBe 186276

    }

    "suppliedTestPt2" in {
      val srcList = day1.fileToList(Source.fromString(testCase))
      val occ = day1.countOccurrences(srcList)
      day1.multiplyBottomThree(occ) mustBe 193050
    }

  }

}
