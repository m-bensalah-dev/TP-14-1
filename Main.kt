import kotlinx.coroutines.*


suspend fun verifierDisponibilite(): Boolean {
    println("Vérification des ingrédients en cours...")
    delay(2000L)
    println("Ingrédients disponibles.")
    return true
}

suspend fun preparerCommande() {
    println("Préparation de la commande en cours...")
    delay(5000L)
    println("Commande prête.")
}

suspend fun livrerRepas() {
    println("Livraison du repas en cours...")
    delay(3000L)
    println("Repas livré.")
}




fun main() = runBlocking {

    val disponibilite = verifierDisponibilite()

    if (disponibilite == true) {

        preparerCommande()


        withContext(Dispatchers.IO) {
            livrerRepas()
        }
    } else {
        println("Ingredients non disponibles, la commande ne peut pas être prepare.")
    }
}


