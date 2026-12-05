package aoc.Day3

import scala.io.Source

case class Day3() {
  
  def run(): Unit = {

    val file = Source.fromResource("Day3Input.txt")

    val list = file.getLines().mkString("\n")
    val treeList = getTreeList(list)
    System.out.println("Thing is " + countAllSquaresPt2(treeList))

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

    def distance(coord1: Coord, coord2: Coord): Double = {
      val dx = coord2.x-coord1.x
      val dy = coord2.y-coord1.y
      Math.sqrt(dx*dx + dy*dy)
    }

  def countAllSquares(trees: List[Coord]): Int = {
    trees.map(countSquaresForTree(trees, _)).sum
  }

  def countAllSquaresPt2(trees: List[Coord]): Int = {
    // Square. four points a b c d with dist(a,b)==dist(a,c)==dist(b,d)==dist(c,d).
    // AND right angles so diagonal same. dist(b,c)==dist(a,d)
    // If we use part 1 approach it gets very slow and memory runs out and maths goes hard
    // new approach. get points a and b. f = b-a is a straight line. f also = d-c
    // Need to go distance f away in the other way like /\. so g = (-f_y, f_x)
    // so if you go g away from p and q you find the two other points of the square??
    val test = for {
      a <- trees
      b <- trees if a != b
    } yield (a,b)
    val size = for {
      a <- trees
      b <- trees if a != b
      dx = b.x - a.x
      dy = b.y - a.y
      // f = (dx, dy)
      // g = (-dy, dx)
      c = Coord(a.x - dy, a.y + dx)
      d = Coord(b.x - dy, b.y + dx)
      if trees.contains(c) && trees.contains(d)
    } yield 1
    // But now we quadruple count again so
    size.length / 4
  }
}

case class Coord(x: Int, y: Int)

