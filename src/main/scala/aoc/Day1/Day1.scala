package aoc.Day1

import scala.collection.immutable.ListMap
import scala.io.Source

case class Day1() {
  
  def run(): Unit = {

    val file = Source.fromResource("Day1Input.txt")

    val list = fileToList(file)

//    System.out.println("Thing is " + multiplyTopThree(countOccurrences(list)))
    System.out.println("Thing is " + multiplyBottomThree(countOccurrences(list)))

  }

  def fileToList(file: Source): List[Int] = {
    file
      .getLines()
      .map(x => x.toInt)
      .toList
  }

  def countOccurrences(list: List[Int]): Map[Int, Int] = {
    list.groupMap(x => x)(x => x)
      .map(x => (x._1, x._2.size))
  }

  def multiplyTopThree(map: Map[Int, Int]): Int = {
    ListMap.from(map.toSeq.sortBy(_._2).reverse).take(3).keys.product
  }

  def multiplyBottomThree(map: Map[Int, Int]): Int = {
    ListMap.from(map.toSeq.sortBy(_._2)).take(3).keys.product
  }

}
