package rules

import model.{DiscountResult, Transaction}

import java.time.ZoneOffset

class DateRule extends DiscountRule:

  override def calculate(
      transaction: Transaction
  ): Option[DiscountResult] =

    val transactionDate =
      transaction.timestamp
        .atZone(ZoneOffset.UTC)
        .toLocalDate

    if transactionDate.getMonthValue == 3 &&
       transactionDate.getDayOfMonth == 23 then

      Some(
        DiscountResult(
          ruleName = "DateRule",
          discount = 50.0
        )
      )

    else
      None