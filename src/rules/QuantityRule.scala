package rules

import model.{DiscountResult, Transaction}

class QuantityRule extends DiscountRule:

  override def calculate(
      transaction: Transaction
  ): Option[DiscountResult] =

    val discount =
      transaction.quantity match

        case q if q >= 15 => 10.0
        case q if q >= 10 => 7.0
        case q if q >= 6  => 5.0
        case _            => 0.0

    if discount > 0 then
      Some(
        DiscountResult(
          ruleName = "QuantityRule",
          discount = discount
        )
      )
    else
      None