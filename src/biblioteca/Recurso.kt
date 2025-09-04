package biblioteca

// Clase abstracta
abstract class Recurso {
    abstract var titulo: String
    abstract var autor: String

    open fun mostrarInfo() {
        println("Título: $titulo, Autor: $autor")
    }
}

// Clase hija Libro
class Libro(
    override var titulo: String,
    override var autor: String
) : Recurso(), Prestable {

    var disponible: Boolean = true
        get() = field              // getter
        set(value) {               // setter
            field = value
        }

    override fun prestar() {
        if (disponible) {
            println("Prestando el libro '$titulo'")
            disponible = false
        } else {
            println("El libro '$titulo' no está disponible")
        }
    }

    override fun devolver() {
        println("Devolviendo el libro '$titulo'")
        disponible = true
    }

    override fun mostrarInfo() {
        println("Libro - Título: $titulo, Autor: $autor, Disponible: $disponible")
    }
}

// Clase hija Revista
class Revista(
    override var titulo: String,
    override var autor: String
) : Recurso() {

    override fun mostrarInfo() {
        println("Revista - Título: $titulo, Autor: $autor")
    }
}