import config.AppConfig
import persistence.PostgresWriter
import rules.*
import service.*
import utils.{Logger, SystemMetrics}

import java.nio.file.Paths
import java.time.LocalDateTime


object Main extends Logger:

  @main
  def run(): Unit =

    logger.info("=================================")
    logger.info("Functional Rule Engine Started")
    logger.info(s"Execution started at: ${LocalDateTime.now()}")
    logger.info("=================================")


    val startTime =
      System.nanoTime()


    val beforeMemory =
      SystemMetrics.memoryUsage()

    val beforeCpu =
      SystemMetrics.cpuUsage()


    val inputPath =
      Paths.get(
        AppConfig.inputFile
      )


    logger.info(
      s"Input file: $inputPath"
    )

    logger.info(
      s"Batch size: ${AppConfig.batchSize}"
    )


    val rules =
      List(
        ExpiryRule(),
        CheeseRule(),
        WineRule(),
        DateRule(),
        VisaRule(),
        QuantityRule()
      )


    val reader =
      new MicroBatchCsvReader(
        batchSize = AppConfig.batchSize
      )


    val engine =
      new RuleEngine(rules)


    val writer =
      new PostgresWriter()


    val processor =
      new TransactionProcessor(
        reader,
        engine,
        writer
      )


    try

      logger.info(
        "Starting transaction processing..."
      )


      processor.run(inputPath)


      logger.info(
        "Transaction processing finished successfully"
      )


    catch

      case ex: Exception =>

        logger.error(
          "Processing failed",
          ex
        )


    finally

      writer.close()


      val endTime =
        System.nanoTime()


      val durationSeconds =
        (endTime - startTime) / 1_000_000_000.0


      val afterMemory =
        SystemMetrics.memoryUsage()

      val afterCpu =
        SystemMetrics.cpuUsage()


      // Final benchmark report
      logger.info("")
      logger.info("========== PROCESSING SUMMARY ==========")

      logger.info(
        s"Input file: $inputPath"
      )

      logger.info(
        s"Batch size: ${AppConfig.batchSize}"
      )

      logger.info(
        s"Execution time: $durationSeconds%.3f seconds"
      )

      logger.info(
        "----- Memory -----"
      )

      logger.info(
        s"Before: $beforeMemory"
      )

      logger.info(
        s"After : $afterMemory"
      )

      logger.info(
        "----- CPU -----"
      )

      logger.info(
        s"Before: $beforeCpu"
      )

      logger.info(
        s"After : $afterCpu"
      )

      logger.info(
        "========================================"
      )

      logger.info(
        "Functional Rule Engine Finished"
      )

      logger.info(
        "========================================"
      )