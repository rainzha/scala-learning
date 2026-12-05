package org.rainzha.eop.chapter04

import zio.*

trait Bread:
  val eat: ZIO[Any, Nothing, Unit] = ZIO.debug("Bread: Eating")

class BreadStoreBought extends Bread

// purchaseBread：等价原 defer 块，顺序执行打印，然后返回Bread实例
val purchaseBread: ZIO[Any, Nothing, Bread] =
  ZIO.debug("Buying bread") *> ZIO.succeed(BreadStoreBought())

val storeBoughtBread: ZLayer[Any, Nothing, Bread] =
  ZLayer.fromZIO(purchaseBread)

val eatBread: ZIO[Bread, Nothing, Unit] =
  ZIO.serviceWithZIO[Bread](bread => bread.eat)

// 原生ZIO入口 ZIOAppDefault
object App0 extends ZIOAppDefault:
  override def run =
    eatBread.provide(storeBoughtBread)
