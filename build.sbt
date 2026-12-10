name := "echotest-scala"
version := "0.4"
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
  "com.lihaoyi"   %% "mainargs"         % "0.7.8",
  "org.scalameta" %% "munit"            % "1.2.4" % Test,
  "org.scalameta" %% "munit-scalacheck" % "1.2.0" % Test
)

enablePlugins(JavaAppPackaging)
