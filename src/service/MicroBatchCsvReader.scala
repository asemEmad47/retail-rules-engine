package service

import model.Transaction

import java.nio.file.Path
import java.time.{Instant, LocalDate}
import scala.io.Source
import scala.util.{Try, Using}

class MicroBatchCsvReader(batchSize: Int):

  def read(path: Path): Iterator[List[Transaction]] =

    val source = Source.fromFile(path.toFile)

    source
      .getLines()
      .drop(1) // Skip header
      .flatMap(parseTransaction(_).toOption)
      .grouped(batchSize)
      .map(_.toList)

  private def parseTransaction(
      line: String
  ): Either[String, Transaction] =

    val columns = line.split(",", -1).map(_.trim)

    if columns.length != 7 then
      Left(s"Invalid column count: ${columns.length}")

    else

      for

        timestamp <-
          Try(Instant.parse(columns(0))).toEither.left.map(_ =>
            "Invalid timestamp"
          )

        expiryDate <-
          Try(LocalDate.parse(columns(2))).toEither.left.map(_ =>
            "Invalid expiry date"
          )

        quantity <-
          Try(columns(3).toInt).toEither.left.map(_ =>
            "Invalid quantity"
          )

        unitPrice <-
          Try(BigDecimal(columns(4))).toEither.left.map(_ =>
            "Invalid unit price"
          )

      yield

        Transaction(
          timestamp,
          columns(1),
          expiryDate,
          quantity,
          unitPrice,
          columns(5),
          columns(6)
        )