val scala3Version = "3.3.1"

lazy val root = (project in file("."))
  .settings(
    name := "poker",
    version := "0.1.0-SNAPSHOT",
    scalaVersion := scala3Version,
    libraryDependencies += "org.scalatest" %% "scalatest" % "3.2.15" % Test,
    libraryDependencies += "org.scalamock" %% "scalamock" % "6.0.0" % Test,
    libraryDependencies += "org.scala-lang.modules" %% "scala-swing" % "3.0.0",
    libraryDependencies += "com.google.inject" % "guice" % "7.0.0",
    libraryDependencies += "com.tngtech.archunit" % "archunit" % "1.5.1" % Test,
    Test / classLoaderLayeringStrategy := ClassLoaderLayeringStrategy.Flat,
    Test / parallelExecution := false,
    coverageMinimumStmtTotal := 100,
    coverageFailOnMinimum := true
  )