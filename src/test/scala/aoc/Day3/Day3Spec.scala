package aoc.Day3

import org.scalatest.matchers.must.Matchers.mustBe
import org.scalatest.prop.TableDrivenPropertyChecks
import org.scalatest.wordspec.AnyWordSpec

class Day3Spec extends AnyWordSpec with TableDrivenPropertyChecks {

  private val day3 = Day3()

  "getWidth" should {

    "return width" in {
      day3.getWidth("#...#\n.....\n.....\n.....\n#...#") mustBe 5
      day3.getWidth("#...#...") mustBe 8
    }
  }

  "getHeight" should {
    "return height" in {
      day3.getHeight("#...#\n.....\n.....\n.....\n#...#") mustBe 5
      day3.getHeight("#\n.\n.") mustBe 3

    }
  }

  "getTreeList" should {
    "make a list of tree coords" in {
      day3.getTreeList("#...#\n.....\n.....\n.....\n#...#") mustBe List(
        Coord(0,0),
        Coord(0,4),
        Coord(4,0),
        Coord(4,4)
      )
    }
  }

  "countSquaresForTree" should {
    "do that for simple square" in {
      day3.countSquaresForTree(List(
        Coord(0,0),
        Coord(0,4),
        Coord(4,0),
        Coord(4,4)
      ), Coord(0,0)) mustBe 1
    }

    "do that for simple square 2" in {
      day3.countSquaresForTree(List(
        Coord(1, 2),
        Coord(5, 2),
        Coord(1, 6),
        Coord(5, 6)
      ), Coord(1, 2)) mustBe 1
    }

    "none if no other trees" in {
      day3.countSquaresForTree(List(
        Coord(0, 0)
      ), Coord(0, 0)) mustBe 0
    }

    "not find squares if top-right or bottom corners used" in {
      val grid = List(
        Coord(0, 0),
        Coord(0, 4),
        Coord(4, 0),
        Coord(4, 4)
      )
      day3.countSquaresForTree(grid, Coord(0, 4)) mustBe 0
      day3.countSquaresForTree(grid, Coord(4, 4)) mustBe 0
      day3.countSquaresForTree(grid, Coord(4, 0)) mustBe 0

    }

    "find multiple squares with same top left corner" in {
      day3.countSquaresForTree(List(
        Coord(0, 0),
        Coord(0, 4),
        Coord(4, 0),
        Coord(4, 4),
        Coord(0, 1),
        Coord(1, 0),
        Coord(1, 1),
        Coord(0, 2),
        Coord(2, 0),
        Coord(2, 2)
      ), Coord(0, 0)) mustBe 3
    }

    "avoid rectangles" in {
      day3.countSquaresForTree(List(
        Coord(0, 0),
        Coord(0, 4),
        Coord(5, 0),
        Coord(5, 4)
      ), Coord(0, 0)) mustBe 0
    }

  }

  private val cases = Table(
    ("input", "output"),
    ("#...#\n.....\n.....\n.....\n#...#", 1),
    (".#..#\n.....\n.....\n.#..#\n.....", 1),
    (".....\n.....\n.##..\n.##..\n.....", 1),
    ("#.###\n.##.#\n##.##\n.#.#.\n.##.#", 1),
    ("#..#\n.##.\n.##.\n#..#", 2),
    ("#...#\n.....\n..#.#\n.....\n#.#.#", 2),
    ("#...#..\n.......\n..#...#\n.......\n#...#..\n.......\n..#...#", 2),
    (".##..\n.##.#\n.....\n#.##.\n..##.", 2),
    ("#.#.#\n.....\n#.#.#\n.....\n#.#.#",  5),
    ("#####\n#####\n#####\n#####\n#####", 30)
  )

  "examplesFromTheThing" should {
    "getAnswers" in {
      forAll(cases) {(input, output) =>
        val list = day3.getTreeList(input)
        day3.countAllSquares(list) mustBe output
      }

    }
  }
}
