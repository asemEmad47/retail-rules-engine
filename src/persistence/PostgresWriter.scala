package persistence

import config.AppConfig
import model.ProcessedTransaction
import utils.Logger

import java.sql.{Connection, DriverManager, Timestamp}

class PostgresWriter extends TransactionWriter with Logger:

  private val connection: Connection =
    DriverManager.getConnection(
      AppConfig.jdbcUrl,
      AppConfig.dbUser,
      AppConfig.dbPassword
    )

  logger.info("PostgreSQL connection opened")


  override def writeBatch(
      transactions: List[ProcessedTransaction]
  ): Unit =

    logger.info(
      s"Writing batch to PostgreSQL. Batch size: ${transactions.size}"
    )

    connection.setAutoCommit(false)

    val sql =
      """
      INSERT INTO processed_transactions (
          transaction_id,
          product_name,
          expiry_date,
          quantity,
          unit_price,
          channel,
          payment_method,
          transaction_date,
          discount,
          final_price
      )
      VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
      """

    val statement =
      connection.prepareStatement(sql)

    try

      transactions.foreach { processed =>

        val transaction =
          processed.transaction

        statement.setLong(
          1,
          0L
        )

        statement.setString(
          2,
          transaction.productName
        )

        statement.setDate(
          3,
          java.sql.Date.valueOf(transaction.expiryDate)
        )

        statement.setInt(
          4,
          transaction.quantity
        )

        statement.setBigDecimal(
          5,
          transaction.unitPrice.bigDecimal
        )

        statement.setString(
          6,
          transaction.channel
        )

        statement.setString(
          7,
          transaction.paymentMethod
        )

        statement.setTimestamp(
          8,
          Timestamp.from(transaction.timestamp)
        )

        statement.setDouble(
          9,
          processed.discount
        )

        statement.setBigDecimal(
          10,
          processed.finalPrice.bigDecimal
        )

        statement.addBatch()
      }


      statement.executeBatch()

      connection.commit()

      logger.info(
        s"Successfully inserted ${transactions.size} transactions into PostgreSQL"
      )


    catch

      case ex: Exception =>

        connection.rollback()

        logger.error(
          "Failed inserting batch into PostgreSQL",
          ex
        )

        throw ex


    finally

      statement.close()



  override def close(): Unit =

    if !connection.isClosed then

      connection.close()

      logger.info(
        "PostgreSQL connection closed"
      )