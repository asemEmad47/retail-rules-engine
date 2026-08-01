package rules

import model.{DiscountResult, Transaction}

import java.time.ZoneOffset
import java.time.temporal.ChronoUnit

class ExpiryRule extends DiscountRule:

  override def calculate(
      transaction: Transaction
  ): Option[DiscountResult] =

    val transactionDate =
      transaction.timestamp
        .atZone(ZoneOffset.UTC)
        .toLocalDate

    val daysRemaining =
      ChronoUnit.DAYS.between(
        transactionDate,
        transaction.expiryDate
      )

    if daysRemaining > 0 && daysRemaining < 30 then

      Some(
        DiscountResult(
          ruleName = "ExpiryRule",
          discount = 30 - daysRemaining
        )
      )

    else
      None