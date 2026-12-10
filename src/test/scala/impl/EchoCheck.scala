package edu.luc.cs.cs371.echo.impl

import org.scalacheck.Prop.forAll

/** Checks the echo implementations' behavior for arbitrary strings. */
class EchoCheck extends munit.ScalaCheckSuite:

  private val simpleEcho = new SimpleEcho
  private val doubleEcho = new DoubleEcho

  property("A simple echo should echo its argument"):
    forAll: (message: String) =>
      assertEquals(simpleEcho.echo(message), message)

  property("A double echo should echo twice its argument".tag(ExpectedFail)):
    forAll: (message: String) =>
      assertEquals(doubleEcho.echo(message), message + " " + message)

end EchoCheck
