import kotlinx.serialization.Serializable

@Serializable
data class StudentResponse(val id: Int, val name: String, val grade: Double)

@Serializable
data class StudentListResponse(val students: List<StudentResponse>)

@Serializable
data class CreateStudentRequest(val name: String, val grade: Double)