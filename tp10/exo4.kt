package tp10

fun addition(a: Int, b: Int, callback: (Int) -> Unit) {
    val resultat = a + b
    callback(resultat)
}

fun main() {
    addition(5, 7) { res ->
        println("Le résultat de l’addition est : $res")
    }
}
