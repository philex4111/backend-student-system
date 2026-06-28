import com.auth0.jwt.JWT
import com.auth0.jwt.algorithms.Algorithm
import io.ktor.server.auth.*
import io.ktor.server.auth.jwt.*
import io.ktor.server.application.*
import kotlinx.serialization.Serializable

val JWT_SECRET = System.getenv("JWT_SECRET") ?: error("JWT_SECRET not set")
const val JWT_ISSUER = "student-tracker"
const val JWT_AUDIENCE = "student-tracker-users"

// Hardcoded for now — in a real app these would be in a database
val validUsers = mapOf(
    "admin" to "password123",
    "teacher" to "teach456"
)

fun generateToken(username: String): String {
    return JWT.create()
        .withIssuer(JWT_ISSUER)
        .withAudience(JWT_AUDIENCE)
        .withClaim("username", username)
        .sign(Algorithm.HMAC256(JWT_SECRET))
}

@Serializable
data class LoginRequest(val username: String, val password: String)

@Serializable
data class LoginResponse(val token: String)