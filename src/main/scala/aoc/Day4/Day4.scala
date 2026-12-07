package aoc.Day4

import scala.io.Source

case class Day4() {
  
  def run(): Unit = {

    val file = Source.fromResource("Day4Input.txt")

    val list = file
      .getLines()
      .toList

//    System.out.println("Thing is " + routine(list))

  }

}
