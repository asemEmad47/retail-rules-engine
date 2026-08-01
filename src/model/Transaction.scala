package model

import java.time.Instant
import java.time.LocalDate

case class Transaction(
    timestamp: Instant,
    productName: String,
    expiryDate: LocalDate,
    quantity: Int,
    unitPrice: BigDecimal,
    channel: String,
    paymentMethod: String
)
