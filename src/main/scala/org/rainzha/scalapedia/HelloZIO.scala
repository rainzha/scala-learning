package org.rainzha.scalapedia

import zio.*

import java.io.IOException

object HelloZIO extends ZIOAppDefault:
  override def run: ZIO[Any, IOException, Unit] =
    for
      _ <- Console.printLine("Hello! What is your name?")
      name <- Console.readLine
      _ <- Console.printLine(s"Welcome to the world of ZIO, $name!")
    yield ()
