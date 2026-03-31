package UPsay.myapplication

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory

class Pacman(context: Context) {
    val image: Bitmap = BitmapFactory.decodeResource(context.resources, R.drawable.perenoel)
    var ligneJoueur = 10
    var colonneJoueur = 10
    var vitesse = 6

    private var dLigneCourante = 0
    private var dColonneCourante = 0
    private var dLigneSuivante = 0
    private var dColonneSuivante = 0

    fun mettreAJourPosition(niveau: Array<IntArray>) {
        val nbLignes = niveau.size
        val nbColonnes = niveau[0].size

        var tentativeLigne = ligneJoueur + dLigneSuivante
        var tentativeCol = colonneJoueur + dColonneSuivante

        if (tentativeCol < 0) tentativeCol = nbColonnes - 1
        else if (tentativeCol >= nbColonnes) tentativeCol = 0

        if (niveau[tentativeLigne][tentativeCol] != 1) {
            dLigneCourante = dLigneSuivante
            dColonneCourante = dColonneSuivante
        }

        var prochaineLigne = ligneJoueur + dLigneCourante
        var prochaineCol = colonneJoueur + dColonneCourante

        if (prochaineCol < 0) prochaineCol = nbColonnes - 1
        else if (prochaineCol >= nbColonnes) prochaineCol = 0

        if (prochaineLigne in 0 until nbLignes && prochaineCol in 0 until nbColonnes) {
            if (niveau[prochaineLigne][prochaineCol] != 1) {
                ligneJoueur = prochaineLigne
                colonneJoueur = prochaineCol
            }
        }
    }

    fun changerDirection(nouvelleDLigne: Int, nouvelleDCol: Int) {
        dLigneSuivante = nouvelleDLigne
        dColonneSuivante = nouvelleDCol
    }
}