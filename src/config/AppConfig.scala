package config

import io.github.cdimascio.dotenv.Dotenv

object AppConfig {

  private val dotenv = Dotenv.load()

  val inputFile = "data/input/TRX10M.csv"

  val batchSize = 5000

  val jdbcUrl: String =
    dotenv.get("DB_URL")

  val dbUser: String =
    dotenv.get("DB_USER")

  val dbPassword: String =
    dotenv.get("DB_PASSWORD")
}
