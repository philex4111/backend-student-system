import io.ktor.http.HttpStatusCode
import io.ktor.server.application.*
import io.ktor.server.auth.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import org.jetbrains.exposed.sql.deleteWhere
import org.jetbrains.exposed.sql.insert
import org.jetbrains.exposed.sql.selectAll
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import org.jetbrains.exposed.sql.transactions.transaction

fun Route.studentRoutes() {
    // Public — no token needed
    get("/students") {
        val students = transaction {
            Students.selectAll().map {
                StudentResponse(
                    id = it[Students.id],
                    name = it[Students.name],
                    grade = it[Students.grade]
                )
            }
        }
        call.respond(StudentListResponse(students))
    }

    // Protected — valid JWT token required
    authenticate("auth-jwt") {
        post("/students") {
            val request = call.receive<CreateStudentRequest>()

            if (request.name.isBlank()) {
                call.respondText("Name cannot be empty", status = HttpStatusCode.BadRequest)
                return@post
            }

            if (request.grade < 0.0 || request.grade > 100.0) {
                call.respondText("Grade must be between 0 and 100", status = HttpStatusCode.BadRequest)
                return@post
            }

            val newId = transaction {
                Students.insert {
                    it[name] = request.name
                    it[grade] = request.grade
                } get Students.id
            }

            call.respond(StudentResponse(id = newId, name = request.name, grade = request.grade))
        }

        delete("/students/{id}") {
            val id = call.parameters["id"]?.toIntOrNull()

            if (id == null) {
                call.respondText("Invalid id", status = HttpStatusCode.BadRequest)
                return@delete
            }

            val deletedRows = transaction {
                Students.deleteWhere { Students.id eq id }
            }

            if (deletedRows == 0) {
                call.respondText("Student $id not found", status = HttpStatusCode.NotFound)
                return@delete
            }

            call.respondText("Student $id deleted")
        }
    }
}