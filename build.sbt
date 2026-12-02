ThisBuild / version := "0.1.0-SNAPSHOT"

ThisBuild / scalaVersion := "3.9.0"

lazy val root = (project in file("."))
  .settings(
    name := "Advent-of-Code-2026",
    libraryDependencies ++= testDeps
  )

val testDeps = Seq("org.scalatestplus" %% "mockito-5-23" % "3.2.20.0",
"org.scalatest" %% "scalatest" % "3.2.20").map(_ % "test")
