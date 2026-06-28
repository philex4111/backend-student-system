import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.authRoutes() {
    post("/login") {
        val request = call.receive<LoginRequest>()

        val expectedPassword = validUsers[request.username]

        if (expectedPassword == null || expectedPassword != request.password) {
            call.respondText("Invalid username or password", status = HttpStatusCode.Unauthorized)
            return@post
        }

        val token = generateToken(request.username)
        call.respond(LoginResponse(token = token))
    }
}