package tp10

class Personne {
    lateinit var name: String

    val description: String by lazy {
        "Nom: $name"
    }
}

fun main() {
    val p = Personne()
    try {
        println(p.description)
    } catch (e: UninitializedPropertyAccessException) {
        println("Erreur : la propriété 'name' n'est pas encore initialisée !")
    }

    p.name = "Aymen"

    println(p.description)
}
