package aoc.Day5

import scala.annotation.tailrec
import scala.collection.SortedSet
import scala.io.Source

case class Day5() {
  
  def run(): Unit = {

    val file = Source.fromResource("Day5Input.txt")

    val list = file
      .getLines()
      .toList
      .head
      .split(" ")
      .toList

    System.out.println("Thing is " + sumAllResultsFromAllButtonCombosPt2(list))

  }

  def updateScreenWithButtonPress(curDisplay: String, buttonPush: String): String = {
    val newResult = buttonPush match
      case "[oct]" => Integer.toOctalString(curDisplay.toInt)
      case "[bksp]" if curDisplay.length == 1 => "0"
      case "[bksp]" => curDisplay.dropRight(1)
      case s"[*$button]" => (curDisplay.toInt * button.toInt).toString
      case s"[/$button]" => (curDisplay.toInt / button.toInt).toString
      case s"[$first->$second]" => curDisplay.replace(first, second)
      case s"[$button]" if curDisplay == "0" => button
      case s"[$button]" => curDisplay + button
      case _ => ""
      if newResult.length > 4 then curDisplay else newResult
  }

  def doButtonPresses(buttons: List[String]): Int = {
    buttons.foldLeft("0")((cur, nextButton) => updateScreenWithButtonPress(cur, nextButton)).toInt
  }

  def sumAllResultsFromAllButtonCombos(possButtons: List[String]): Int = {
    val oneButton = possButtons.map(List(_))
    val twoButton = for {
      button1 <- possButtons
      button2 <- possButtons
    } yield List(button1, button2)
    val threeButton = for {
      button1 <- possButtons
      button2 <- possButtons
      button3 <- possButtons
    } yield List(button1, button2, button3)

    val allCombos = oneButton.appendedAll(twoButton).appendedAll(threeButton)
    allCombos.map(doButtonPresses).distinct.sum
  }

  def sumAllResultsFromAllButtonCombosPt2(possButtons: List[String]): Int = {
    // apply one button to 0
    // for each resulting display, find distinct. then apply second button.
    // take only those NOT in the last list. apply third button. etc
    tryButtonsForEachNewResult(possButtons, SortedSet("0"),List("0"))
      .map(_.toInt)
      .sum
  }

  @tailrec
  final def tryButtonsForEachNewResult(possButtons: List[String], allResults: SortedSet[String], onesToApplyTo: List[String]): SortedSet[String] = {
    if (onesToApplyTo.isEmpty){
      allResults
    } else {
      val results = for {
        test <- onesToApplyTo
        button <- possButtons
        result = updateScreenWithButtonPress(test, button)
      } yield result

      // Potential opts - ordered list? store res as num rather than str?
      tryButtonsForEachNewResult(possButtons,
        allResults.union(results.toSet),
        results.filterNot(allResults.contains))
    }
  }
}
