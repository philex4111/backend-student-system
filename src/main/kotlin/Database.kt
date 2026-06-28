import org.jetbrains.exposed.sql.Database
import org.jetbrains.exposed.sql.SchemaUtils
import org.jetbrains.exposed.sql.Table
import org.jetbrains.exposed.sql.transactions.transaction
import org.jetbrains.exposed.sql.Column


object Students : Table() {
    val id: Column<Int> = integer("id").autoIncrement()
    val name: Column<String> = varchar("name", 100)
    val grade: Column<Double> = double("grade")
    override val primaryKey = PrimaryKey(id)
}

fun connectToDatabase() {
    val dbUrl = System.getenv("DB_URL") ?: error("DB_URL not set")
    val dbUser = System.getenv("DB_USER") ?: error("DB_USER not set")
    val dbPassword = System.getenv("DB_PASSWORD") ?: error("DB_PASSWORD not set")

    Database.connect(
        url = dbUrl,
        driver = "com.mysql.cj.jdbc.Driver",
        user = dbUser,
        password = dbPassword
    )

    transaction {
        SchemaUtils.create(Students)
    }
}