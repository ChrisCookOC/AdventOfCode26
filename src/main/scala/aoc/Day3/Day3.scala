package aoc.Day3

import scala.io.Source

case class Day3() {
  
  def run(): Unit = {

    val file = Source.fromResource("Day3Input.txt")

    val list = file.getLines().mkString("\n")
    val treeList = getTreeList(list)
    System.out.println("Thing is " + countAllSquares(treeList))

  }

  def getWidth(input: String): Int = {
    input.split("\n")(0).length
  }

  def getHeight(input: String): Int = {
    input.count(x => x=='\n') + 1
  }

  def getTreeList(input: String): List[Coord] = {
    input
      .split("\n")
      .zipWithIndex
      .flatMap(row => row._1
                    .split("")
                    .zipWithIndex
                    .map(cell => (Coord(row._2, cell._2), cell._1))
      )
      .filter(_._2 == "#")
      .map(_._1)
      .toList
  }

  def countSquaresForTree(treeList: List[Coord], tree: Coord): Int = {
    // Basing all maths on the top left corner of a square.
    // If tree is (a,b), then square needs (a,y), (x,b) and (x,y) to be in list.
    // Where x > a and y > b
    // Probably more efficient ways than this
    val removeThisTree = treeList.filterNot(_==tree)
    val treesInSameRow = removeThisTree.filter(candidate => candidate.x == tree.x && candidate.y > tree.y)
    val treesInSameCol = removeThisTree.filter(candidate => candidate.y == tree.y && candidate.x > tree.x)
    if (treesInSameRow.nonEmpty && treesInSameCol.nonEmpty){
      // So we have something in that row and that col.
      val pairs = for {
        sameRow <- treesInSameRow // (a,y)
        sameCol <- treesInSameCol // (x,b)
      } yield (sameRow, sameCol)

      pairs.filter(candidate => removeThisTree.contains(Coord(candidate._2.x, candidate._1.y)))
        .count(candidate => candidate._2.x - tree.x == candidate._1.y - tree.y)

    } else {
      0
    }
  }

  def countAllSquares(trees: List[Coord]): Int = {
    trees.map(countSquaresForTree(trees, _)).sum
  }
}

case class Coord(x: Int, y: Int)

