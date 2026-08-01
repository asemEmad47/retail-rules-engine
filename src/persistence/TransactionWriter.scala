package persistence

import model.ProcessedTransaction

trait TransactionWriter:

  def writeBatch(
      transactions: List[ProcessedTransaction]
  ): Unit

  def close(): Unit