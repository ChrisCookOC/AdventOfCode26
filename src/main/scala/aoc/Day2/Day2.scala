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

    System.out.println("Thing is " + sumDistance(list))

  }

  def findDistance(start: String, end: String): Int = {
    val diff = rainbow.indexOf(end) - rainbow.indexOf(start)
    if (diff == 0)
      6
    else if (diff < 0)
      6 + diff
    else
     diff
  }

  def sumDistance(program: String): Int = {
    program
      .split("")
      .foldLeft(0, "r")((cur, next) => {
        (cur._1 + findDistance(cur._2, next), next)
      })
      ._1
  }

}
