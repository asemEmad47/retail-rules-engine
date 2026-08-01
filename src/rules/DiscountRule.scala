package rules

import model.Transaction
import model.DiscountResult

trait DiscountRule:

  def calculate(transaction: Transaction): Option[DiscountResult]