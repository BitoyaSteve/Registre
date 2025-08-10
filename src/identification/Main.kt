package identification


fun main() {

    val identite= mutableListOf<Gens>()

    do {
        println("""
            Choisissez a pour s'inscrire b pour voir la liste et y pour quitter
        """.trimIndent())

        val choix= readln()[0]
        when(choix){
           'a' ->{
               println("Entrez votre nom")
               val nom= readln()
               println("Entrez votre prenom")
               val prenom= readln()
               println("Entrez votre email")
               val email= readln()
               println("Entrez votre age")
               val age= readln().toInt()
               println("Entrez votre adresse")
               val adresse= readln()

               val gens= Gens(nom=nom, prenom=prenom, email=email, age= age, adresse=adresse)
               identite.add(gens)
               println("""
                   nouvelle liste
               """.trimIndent())
               continue
           }
           'b' ->{
               if (identite.isEmpty()){
                   println("""
                       Aucune personne ajoute
                   """.trimIndent()
                   )
               }
           }
           'y' -> println("Au revoir")
            else -> println("La lettre choix est invalide")
        }
        identite.forEachIndexed { i, gens ->
            println("""
                _______________________________________________
                ${i + 1}. Nom=${gens.nom} prenom=${gens.prenom} email=${gens.email} âge:${gens.age} adresse:${gens.adresse}
                _______________________________________________
            """.trimIndent())
        }
    }while (choix !='y')
}

data class Gens(
    var nom:String,
    var prenom:String,
    var email:String,
    var age:Int,
    var adresse: String
)