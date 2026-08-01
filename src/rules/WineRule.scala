package rules

import model.{DiscountResult, Transaction}

class WineRule extends DiscountRule:

  override def calculate(
      transaction: Transaction
  ): Option[DiscountResult] =

    if transaction.productName.equalsIgnoreCase("Wine") then
      Some(
        DiscountResult(
          ruleName = "WineRule",
          discount = 5.0
        )
      )
    else
      None