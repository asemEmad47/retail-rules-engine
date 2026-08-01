package service

import model.{DiscountResult, ProcessedTransaction, Transaction}
import rules.DiscountRule

class RuleEngine(rules: List[DiscountRule]):

  def process(transaction: Transaction): ProcessedTransaction =

    val discounts =
      collectDiscounts(transaction)

    val finalDiscount =
      calculateFinalDiscount(discounts)

    val finalPrice =
      calculateFinalPrice(transaction, finalDiscount)

    ProcessedTransaction(
      transaction = transaction,
      discount = finalDiscount,
      finalPrice = finalPrice
    )

  private def collectDiscounts(
      transaction: Transaction
  ): List[DiscountResult] =

    rules.flatMap(_.calculate(transaction))

  private def calculateFinalDiscount(
      discounts: List[DiscountResult]
  ): Double =

    discounts match

      case Nil =>
        0.0

      case _ =>

        discounts
          .sortBy(-_.discount)
          .take(2)
          .map(_.discount)
          .sum /
          math.min(discounts.size, 2)

  private def calculateFinalPrice(
      transaction: Transaction,
      discount: Double
  ): BigDecimal =

    val originalPrice =
      transaction.unitPrice * transaction.quantity

    originalPrice * (BigDecimal(1) - BigDecimal(discount) / 100)