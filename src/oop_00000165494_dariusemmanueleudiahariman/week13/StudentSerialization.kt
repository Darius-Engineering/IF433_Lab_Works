package oop_00000165494_dariusemmanueleudiahariman.week13
import java.io.File
import java.io.FileNotFoundException

data class Student(val name: String, val age: Int, val gpa: Double)

fun Student.toCsv(): String = "$name, $age, $gpa"

fun fromCSV(line: String): Student {
    val parts = line.split(",")
    return Student(parts[0], parts[1].toInt(), parts[2].toDouble())
}

fun saveStudent(students: List<Student>, path: String) {
    File(path).writeText(students.joinToString("\n") {it.toCsv()})
}

fun loadStudents(path: String): List<Student> {
    return try {
        File(path).readLines().map { fromCSV(it) }
    } catch (e: FileNotFoundException) {
        println("Error: File tidak ditemukan!")
        emptyList()
    }
}