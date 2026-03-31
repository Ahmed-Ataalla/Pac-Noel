package UPsay.myapplication

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import kotlin.math.abs

class fantom(context: Context) {
    val imageGrinch: Bitmap = BitmapFactory.decodeResource(context.resources, R.drawable.grinch)
    var ligneGrinch = 1
    var colonneGrinch = 1
    var vitesse: Int = 6

    private var dLigneCourante = 0
    private var dColonneCourante = 1

    fun deplacerAleatoirement(niveau: Array<IntArray>, cibleLigne: Int, cibleCol: Int) {
        val nbLignes = niveau.size
        val nbColonnes = niveau[0].size

        val directions = listOf(Pair(-1, 0), Pair(1, 0), Pair(0, -1), Pair(0, 1))
        val dirValides = directions.filter { (dl, dc) ->
            val verifLigne = ligneGrinch + dl
            var verifCol = colonneGrinch + dc

            if (verifCol < 0) verifCol = nbColonnes - 1
            else if (verifCol >= nbColonnes) verifCol = 0

            verifLigne in 0 until nbLignes && niveau[verifLigne][verifCol] != 1
        }

        val estBloque = dirValides.none { it.first == dLigneCourante && it.second == dColonneCourante }
        val estIntersection = dirValides.size > 2

        if (estBloque || estIntersection) {
            val meilleureDir = dirValides.minByOrNull { (dl, dc) ->
                var nc = colonneGrinch + dc
                if (nc < 0) nc = nbColonnes - 1 else if (nc >= nbColonnes) nc = 0
                abs((ligneGrinch + dl) - cibleLigne) + abs(nc - cibleCol)
            }

            if (meilleureDir != null) {
                dLigneCourante = meilleureDir.first
                dColonneCourante = meilleureDir.second
            }
        }

        ligneGrinch += dLigneCourante
        colonneGrinch += dColonneCourante

        if (colonneGrinch < 0) colonneGrinch = nbColonnes - 1
        else if (colonneGrinch >= nbColonnes) colonneGrinch = 0
    }

    fun reinitialiser(l: Int, c: Int) {
        ligneGrinch = l
        colonneGrinch = c
        dLigneCourante = 0
        dColonneCourante = 1
    }
}