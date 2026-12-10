package edu.luc.cs.cs371.echo
package impl

import java.io.{ByteArrayOutputStream, PrintStream}
import java.nio.charset.StandardCharsets.UTF_8

/** Exercises concrete echo examples and the command-line entry points. */
class EchoTest extends munit.FunSuite:

  test("simple echo accepts an empty message"):
    assertEquals((new SimpleEcho).echo(""), "")

  test("simple echo returns a nonempty message"):
    assertEquals((new SimpleEcho).echo("hello"), "hello")

  test("double echo accepts an empty message".tag(ExpectedFail)):
    assertEquals((new DoubleEcho).echo(""), " ")

  test("double echo repeats a nonempty message".tag(ExpectedFail)):
    assertEquals((new DoubleEcho).echo("hello"), "hello hello")

  test("simple echo in a list returns an empty message".tag(ExpectedFail)):
    val echos = List(new SimpleEcho)
    assertEquals(echos(1).echo(""), "")

  test("accessing an echo outside the list throws"):
    val echos = List(new SimpleEcho)
    intercept[IndexOutOfBoundsException]:
      echos(1).echo("")

  test("main prints both echoes"):
    val ba = new ByteArrayOutputStream
    val os = new PrintStream(ba)
    scala.Console.withOut(os):
      main.Main.main(Array.empty[String])
    val lines = ba.toString(UTF_8).linesIterator.toList
    assertEquals(lines, List("hello", "hello  hello"))

  test("interactive main echoes input with prompts"):
    val ba = new ByteArrayOutputStream
    val os = new PrintStream(ba)
    val in = new java.io.ByteArrayInputStream("hello\nworld\n".getBytes(UTF_8))
    scala.Console.withOut(os):
      scala.Console.withIn(in):
        main.Interactive.main(Array("--prompt"))
    val lines = ba.toString(UTF_8).linesIterator.toList
    assertEquals(
      lines,
      List(
        "Enter a message to echo (EOF to exit) >hello",
        "Enter a message to echo (EOF to exit) >world",
        "Enter a message to echo (EOF to exit) >"
      )
    )

end EchoTest
