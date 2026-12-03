package aoc.Day2

import scala.io.Source

case class Day2() {

  val rainbow = "roygbv"
  
  def run(): Unit = {

    val file = Source.fromResource("Day2Input.txt")

    val list = file
      .getLines()
      .toList
      .head

    val reordered = reorderProgram(list)
    System.out.println("Thing is " + sumDistance(reordered))

  }

  def findDistance(start: String, end: String): Int = {
    val diff = calcDistance(start, end)
    if (diff == 0)
      6
    else if (diff < 0)
      6 + diff
    else
     diff
  }

  private def calcDistance(start: String, end: String): Int = {
    rainbow.indexOf(end) - rainbow.indexOf(start)
  }

  def sumDistance(program: String): Int = {
    program
      .split("")
      .foldLeft(0, "r")((cur, next) => {
        (cur._1 + findDistance(cur._2, next), next)
      })
      ._1
  }

  def reorderProgram(program: String): String = {
    val reorderOrder = rainbow.substring(0,1) + rainbow.substring(1).reverse
    program.split("").sortWith((x,y) => reorderOrder.indexOf(x) < reorderOrder.indexOf(y))
      .mkString
  }

}
