package rules

import model.{DiscountResult, Transaction}

class VisaRule extends DiscountRule:

  override def calculate(
      transaction: Transaction
  ): Option[DiscountResult] =

    if transaction.paymentMethod.equalsIgnoreCase("Visa") then
      Some(
        DiscountResult(
          ruleName = "VisaRule",
          discount = 5.0
        )
      )
    else
      None