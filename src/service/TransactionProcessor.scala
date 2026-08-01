package service

import model.Transaction
import persistence.TransactionWriter
import utils.Logger

import java.nio.file.Path

class TransactionProcessor(
    reader: MicroBatchCsvReader,
    engine: RuleEngine,
    writer: TransactionWriter
) extends Logger:

  def run(path: Path): Unit =

    logger.info(s"Starting processing file: $path")

    reader
      .read(path)
      .foreach { batch =>

        logger.info(
          s"Processing batch size: ${batch.size}"
        )

        val processedBatch =
          batch.map(engine.process)

        writer.writeBatch(processedBatch)

        logger.info(
          s"Batch written successfully: ${processedBatch.size} transactions"
        )
      }

    logger.info("Processing completed")