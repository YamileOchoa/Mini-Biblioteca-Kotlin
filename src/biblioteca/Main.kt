package biblioteca

fun main() {
    val libro1 = Libro("Kotlin para principiantes", "Ana Torres")
    val revista1 = Revista("Ciencia Hoy", "Carlos Ruiz")

    // Mostrar información
    libro1.mostrarInfo()
    revista1.mostrarInfo()

    // Probar prestar y devolver
    libro1.prestar()
    libro1.mostrarInfo()

    libro1.devolver()
    libro1.mostrarInfo()
}