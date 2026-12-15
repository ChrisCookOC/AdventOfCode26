package aoc.Day4

import scala.annotation.tailrec
import scala.io.Source

case class Day4() {

  def run(): Unit = {

    val file = Source.fromResource("Day4Input.txt")

    val list = file
      .getLines()
      .toList

    System.out.println("Thing is " + sumMinInstructionsPt2(list))

  }

  @tailrec
  private def findLongestSubString(barcode: String, currentTry: Int): Int = {
    barcode.length match {
      case length if currentTry == length => length
      case length
          if length % currentTry == 0 && barcode.equals(
            barcode.substring(0, currentTry).repeat(length / currentTry)
          ) =>
        currentTry
      case length
          if barcode.equals(
            barcode
              .substring(0, currentTry)
              .repeat(length / currentTry) + barcode
              .substring(0, length % currentTry)
          ) =>
        currentTry
      case _ => findLongestSubString(barcode, currentTry + 1)
    }
  }

  // roygbv
  @tailrec
  private def generateStrings(
      barcodes: List[String],
      charList: List[String]
  ): List[String] = {
    if (barcodes.isEmpty || !barcodes.head.contains("?")) {
      barcodes
    } else {
      val allPossibilities = for {
        barcode <- barcodes
        ch <- charList
        replaced = barcode.replaceFirst("\\?", ch)
      } yield replaced
      generateStrings(allPossibilities, charList)
    }
  }

  private def getMinInstructions(barcode: String): Int = {
    generateStrings(
      List(barcode),
      barcode.split("").filter(_ != "?").distinct.toList
    )
      .map(findLongestSubString(_, 1))
      .min
  }

  def findMinimumInstructionSize(barcode: String): Int = {

    barcode.count(_ == '?') match
      case 0                        => findLongestSubString(barcode, 1)
      case x if barcode.length == x => 1
      case _                        => getMinInstructions(barcode)

//    val test = barcode.count(_ == '?') match
//      case 0 if barcode.toList.distinct.size == 1 => 1
//      case 0 => findLongestSubString(barcode,2)
//      case 1 if barcode.matches("\\?+") => 1
//      case 1 => barcode.filter(_ != '?').distinct.length
//      case count if barcode.filter(_ != '?').distinct.length == 1 => 1
//      case count if !barcode.exists(_ != '?') => 1
//      case count if barcode.matches("[^?]+\\?+[^?]+") && barcode.length == 2*count => count
//      case _ =>
//        val cleanedUpBarcode = barcode.dropWhile(_=='?').reverse.dropWhile(_=='?').reverse
//        val qs = "(\\?+)".r.findAllMatchIn(cleanedUpBarcode)
//        if (qs.isEmpty) findLongestSubString(cleanedUpBarcode, 2)
//        else {
//          val biggestQ = qs.toList.maxBy(matcher => matcher.end - matcher.start)
//          val charAfter = cleanedUpBarcode.substring(biggestQ.end).takeWhile(_ != '?')
//          val numCharAfter = charAfter.length
//          val charBefore = cleanedUpBarcode.substring(0, biggestQ.start).reverse.takeWhile(_ != '?').reverse
//          val numCharBefore = charBefore.length
//          val qCount = biggestQ.end-biggestQ.start
//          val numChars = numCharBefore + numCharAfter
//          if (qCount > numChars && barcode != cleanedUpBarcode){
//            if (qCount % 2 == 0) numChars
//            else numChars + 1
//          } else if (charBefore.startsWith(charAfter) || charAfter.startsWith(charBefore)){
//            qCount + Math.max(numCharBefore, numCharAfter)
//          }else {
//          qCount + numChars
//        }
//        }
//    println(barcode + " " + test)
//    test

  }

  def sumMinInstructions(list: List[String]): Int = {
    list.map(findMinimumInstructionSize).sum
  }

  def barcodeEquals(str1: String, str2: String): Boolean = {
    str1.zip(str2).forall((a, b) => a == b || a == '?' || b == '?')
  }

  @tailrec
  private def findLongestSubString2(barcode: String, currentTry: Int): Int = {
    barcode.length match {
      case length if currentTry == length => length
      case length
          if length % currentTry == 0 &&
            !barcode.substring(0, currentTry).matches("\\?+")
            && barcodeEquals(
              barcode,
              barcode.substring(0, currentTry).repeat(length / currentTry)
            ) =>
        currentTry
      case length
          if !barcode.substring(0, currentTry).matches("\\?+") &&
            barcodeEquals(
              barcode,
              barcode
                .substring(0, currentTry)
                .repeat(length / currentTry) + barcode
                .substring(0, length % currentTry)
            ) =>
        currentTry
      case _ => findLongestSubString2(barcode, currentTry + 1)
    }
  }

  def sumMinInstructionsPt2(list: List[String]): Int = {
    findLongestSubString2(list.mkString, 1)
  }

}
