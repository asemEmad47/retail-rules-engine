package rules

import model.{DiscountResult, Transaction}

class CheeseRule extends DiscountRule:

  override def calculate(
      transaction: Transaction
  ): Option[DiscountResult] =

    if transaction.productName.equalsIgnoreCase("Cheese") then
      Some(
        DiscountResult(
          ruleName = "CheeseRule",
          discount = 10.0
        )
      )
    else
      None