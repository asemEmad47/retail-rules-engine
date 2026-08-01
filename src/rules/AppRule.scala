package rules

import model.{DiscountResult, Transaction}

class AppRule extends DiscountRule:

  override def calculate(
      transaction: Transaction
  ): Option[DiscountResult] =

    if transaction.channel.equalsIgnoreCase("App") then

      val discount =
        math.ceil(transaction.quantity / 5.0) * 5

      Some(
        DiscountResult(
          ruleName = "AppRule",
          discount = discount
        )
      )

    else
      None