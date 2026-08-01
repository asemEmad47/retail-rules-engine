package model

case class ProcessedTransaction(
    transaction: Transaction,
    discount: Double,
    finalPrice: BigDecimal
)
