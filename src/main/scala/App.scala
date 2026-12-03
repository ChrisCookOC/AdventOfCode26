
import aoc.Day1.Day1
import aoc.Day2.Day2
//import aoc.Day3.Day3
//import aoc.Day4.Day4
//import aoc.Day5.Day5
//import aoc.Day6.Day6

object App {

  @main def main(day: Int): Unit = {

    day match {
      case 1 => Day1().run()
      case 2 => Day2().run()
//      case 3 => Day3().run()
//      case 4 => Day4().run()
//      case 5=> Day5().run()
//      case 6 => Day6().run()
//      case "7" => Day7().run()
//      case "8" => Day8().run()
//      case "9" => Day9().run()
//      case _ => Day10().run()
      case _ => throw Exception("add the day to this list")
    }
  }

}
