
import aoc.Day1.Day1
import aoc.Day2.Day2
import aoc.Day3.Day3
import aoc.Day4.Day4
import aoc.Day5.Day5
//import aoc.DayX.DayX

object App {

  @main def main(day: Int): Unit = {

    day match {
      case 1 => Day1().run()
      case 2 => Day2().run()
      case 3 => Day3().run()
      case 4 => Day4().run()
      case 5 => Day5().run()
//      case X => DayX().run()
      case _ => throw Exception("add the day to this list")
    }
  }

}
