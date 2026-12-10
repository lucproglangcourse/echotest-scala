# Overview

Very simple example including an App and MUnit tests illustrating
example-based and ScalaCheck property-based testing.

# Running the app

    sbt run

# Running the tests

    sbt test

Run the CLI acceptance smoke tests (requires `uv`, `sbt`, and Java):

    uv run scripts/smoke_test.py

# Determining test coverage

    sbt clean coverage test coverageReport
	
Now open this file in a web browser:

    target/scala-*/scoverage-report/index.html

Note that the Scala version number might vary depending on what's defined in the build configuration (`build.sbt`).    

# Running a Scala console

This allows you to explore the functionality of the classes in this
project in a Scala REPL while letting sbt set the classpath for you.

    sbt console
