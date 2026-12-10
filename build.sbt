name := "misc-explorations-scala"
version := "0.2"
scalaVersion := "3.9.0"

scalacOptions ++= Seq(
  "-deprecation",
  "-feature",
  "-unchecked",
  "-language:strictEquality",
  "-Wunused:all",
  "-Wvalue-discard",
  "-Wnonunit-statement",
  "-Yexplicit-nulls",
  "-Wsafe-init"
) ++ Option.when(sys.env.contains("CI"))("-Werror")

libraryDependencies ++= Seq(
  "org.scalaz"     %% "scalaz-core" % "7.4.0-M17",
  "org.scalatest"  %% "scalatest"   % "3.2.20"    % Test,
  "org.scalacheck" %% "scalacheck"  % "1.20.0"    % Test
)

console / initialCommands := """

                             |import scalaz._

                             |import Scalaz._

                             |""".stripMargin
