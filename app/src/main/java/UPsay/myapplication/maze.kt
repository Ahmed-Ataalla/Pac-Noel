package UPsay.myapplication

import android.content.Context
import android.graphics.*
import android.os.Handler
import android.os.Looper
import android.util.AttributeSet
import android.view.View
import androidx.core.graphics.scale

class Maze(context: Context, attrs: AttributeSet) : View(context, attrs) {

    private val pinceau = Paint()
    private val donneesPacman = Pacman(context)
    private val fantomes = mutableListOf<fantom>()
    private var pacmanRedimensionne: Bitmap? = null
    private var fantomeRedimensionne: Bitmap? = null
    private var cadeauRedimensionne: Bitmap? = null
    private var largeurCellule = 0f
    private var hauteurCellule = 0f
    private val gestionnaireTimer = Handler(Looper.getMainLooper())
    private var compteurTrames = 0

    var jeuEnCours = false
    private var score = 0
    private var vies = 3
    private var auChangementScore: ((Int) -> Unit)? = null
    private var auChangementVies: ((Int) -> Unit)? = null

    private val modeleNiveau = arrayOf(
        intArrayOf(1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1),
        intArrayOf(1, 2, 2, 2, 2, 2, 2, 2, 2, 1, 2, 2, 2, 2, 2, 2, 2, 2, 1),
        intArrayOf(1, 2, 1, 1, 2, 1, 1, 1, 2, 1, 2, 1, 1, 1, 2, 1, 1, 2, 1),
        intArrayOf(1, 2, 1, 1, 2, 1, 1, 1, 2, 1, 2, 1, 1, 1, 2, 1, 1, 2, 1),
        intArrayOf(1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 1),
        intArrayOf(1, 2, 1, 1, 2, 1, 2, 1, 1, 1, 1, 1, 2, 1, 2, 1, 1, 2, 1),
        intArrayOf(1, 2, 2, 2, 2, 1, 2, 2, 2, 1, 2, 2, 2, 1, 2, 2, 2, 2, 1),
        intArrayOf(1, 1, 1, 1, 2, 1, 1, 1, 2, 1, 2, 1, 1, 1, 2, 1, 1, 1, 1),
        intArrayOf(0, 2, 2, 2, 2, 1, 2, 2, 2, 2, 2, 2, 2, 1, 2, 2, 2, 2, 0),
        intArrayOf(1, 1, 1, 1, 2, 1, 2, 1, 1, 2, 1, 1, 2, 1, 2, 1, 1, 1, 1),
        intArrayOf(1, 2, 2, 2, 2, 2, 2, 1, 2, 2, 2, 1, 2, 2, 2, 2, 2, 2, 1),
        intArrayOf(1, 2, 1, 1, 2, 1, 1, 1, 2, 1, 2, 1, 1, 1, 2, 1, 1, 2, 1),
        intArrayOf(1, 2, 2, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 1, 2, 2, 1),
        intArrayOf(1, 1, 2, 1, 2, 1, 2, 1, 1, 1, 1, 1, 2, 1, 2, 1, 2, 1, 1),
        intArrayOf(1, 2, 2, 2, 2, 1, 2, 2, 2, 1, 2, 2, 2, 1, 2, 2, 2, 2, 1),
        intArrayOf(1, 2, 1, 1, 1, 1, 1, 1, 2, 1, 2, 1, 1, 1, 1, 1, 1, 2, 1),
        intArrayOf(1, 2, 2, 2, 2, 2, 2, 2, 2, 1, 2, 2, 2, 2, 2, 2, 2, 2, 1),
        intArrayOf(1, 2, 1, 1, 1, 1, 2, 1, 1, 1, 1, 1, 2, 1, 1, 1, 1, 2, 1),
        intArrayOf(1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 1),
        intArrayOf(1, 1, 1, 1, 2, 1, 2, 1, 1, 2, 1, 1, 2, 1, 2, 1, 1, 1, 1),
        intArrayOf(0, 2, 2, 2, 2, 1, 2, 2, 2, 2, 2, 2, 2, 1, 2, 2, 2, 2, 0),
        intArrayOf(1, 1, 1, 1, 2, 1, 2, 1, 1, 1, 1, 1, 2, 1, 2, 1, 1, 1, 1),
        intArrayOf(1, 2, 2, 2, 2, 2, 2, 2, 2, 1, 2, 2, 2, 2, 2, 2, 2, 2, 1),
        intArrayOf(1, 2, 1, 1, 2, 1, 1, 1, 2, 1, 2, 1, 1, 1, 2, 1, 1, 2, 1),
        intArrayOf(1, 2, 2, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 1, 2, 2, 1),
        intArrayOf(1, 1, 2, 1, 2, 1, 2, 1, 1, 1, 1, 1, 2, 1, 2, 1, 2, 1, 1),
        intArrayOf(1, 2, 2, 2, 2, 1, 2, 2, 2, 1, 2, 2, 2, 1, 2, 2, 2, 2, 1),
        intArrayOf(1, 2, 1, 1, 1, 1, 1, 1, 2, 1, 2, 1, 1, 1, 1, 1, 1, 2, 1),
        intArrayOf(1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 1),
        intArrayOf(1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1),
        intArrayOf(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0)
    )

    private var niveauActuel = Array(modeleNiveau.size) { modeleNiveau[it].clone() }

    private val boucleJeu = object : Runnable {
        override fun run() {
            if (jeuEnCours) {
                compteurTrames++
                fantomes.forEach { f ->
                    if (compteurTrames % f.vitesse == 0) {
                        f.deplacerAleatoirement(niveauActuel, donneesPacman.ligneJoueur, donneesPacman.colonneJoueur)
                    }
                }
                if (compteurTrames % donneesPacman.vitesse == 0) {
                    donneesPacman.mettreAJourPosition(niveauActuel)
                    verifierRecolteCadeaux()
                }
                verifierCollision()
            }
            invalidate()
            gestionnaireTimer.postDelayed(this, 40)
        }
    }

    init {
        initialiserFantomes()
        gestionnaireTimer.post(boucleJeu)
    }

    private fun initialiserFantomes() {
        fantomes.clear()
        val pointsApparition = listOf(Pair(1, 1), Pair(1, 17), Pair(28, 1), Pair(28, 17))
        pointsApparition.forEach { p ->
            val f = fantom(context)
            f.reinitialiser(p.first, p.second)
            fantomes.add(f)
        }
    }

    fun resetGame() {
        vies = 3
        score = 0
        auChangementVies?.invoke(vies)
        auChangementScore?.invoke(score)
        for (i in modeleNiveau.indices) niveauActuel[i] = modeleNiveau[i].clone()
        donneesPacman.ligneJoueur = 10
        donneesPacman.colonneJoueur = 10
        donneesPacman.changerDirection(0, 0)
        initialiserFantomes()
        jeuEnCours = true
    }

    private fun verifierCollision() {
        val lP = donneesPacman.ligneJoueur
        val cP = donneesPacman.colonneJoueur
        fantomes.forEach { f ->
            if (f.ligneGrinch == lP && f.colonneGrinch == cP) {
                gererCollision()
                return
            }
        }
    }

    private fun gererCollision() {
        vies--
        auChangementVies?.invoke(vies)
        if (vies <= 0) {
            jeuEnCours = false
        } else {
            donneesPacman.ligneJoueur = 10
            donneesPacman.colonneJoueur = 10
            donneesPacman.changerDirection(0, 0)
            initialiserFantomes()
        }
        invalidate()
    }

    fun setScoreListener(l: (Int) -> Unit) { auChangementScore = l }
    fun setLivesListener(l: (Int) -> Unit) { auChangementVies = l }

    private fun verifierRecolteCadeaux() {
        val l = donneesPacman.ligneJoueur
        val c = donneesPacman.colonneJoueur
        if (l in niveauActuel.indices && c in niveauActuel[0].indices && niveauActuel[l][c] == 2) {
            niveauActuel[l][c] = 0
            score += 10
            auChangementScore?.invoke(score)
        }
    }

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)
        largeurCellule = w / niveauActuel[0].size.toFloat()
        hauteurCellule = h / niveauActuel.size.toFloat()
        pacmanRedimensionne = donneesPacman.image.scale(largeurCellule.toInt().coerceAtLeast(1), hauteurCellule.toInt().coerceAtLeast(1))
        fantomeRedimensionne = BitmapFactory.decodeResource(context.resources, R.drawable.grinch).scale(largeurCellule.toInt().coerceAtLeast(1), hauteurCellule.toInt().coerceAtLeast(1))
        cadeauRedimensionne = BitmapFactory.decodeResource(context.resources, R.drawable.cadeau_pacman).scale(largeurCellule.toInt().coerceAtLeast(1), hauteurCellule.toInt().coerceAtLeast(1))
    }

    fun changePacmanDirection(rd: Int, cd: Int) { donneesPacman.changerDirection(rd, cd) }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        canvas.drawColor(Color.BLACK)
        for (i in niveauActuel.indices) {
            for (j in niveauActuel[0].indices) {
                if (niveauActuel[i][j] == 1) {
                    pinceau.color = Color.rgb(0, 120, 255)
                    canvas.drawRect(j * largeurCellule, i * hauteurCellule, (j+1) * largeurCellule, (i+1) * hauteurCellule, pinceau)
                } else if (niveauActuel[i][j] == 2) {
                    cadeauRedimensionne?.let { canvas.drawBitmap(it, j * largeurCellule, i * hauteurCellule, null) }
                }
            }
        }
        pacmanRedimensionne?.let { canvas.drawBitmap(it, donneesPacman.colonneJoueur * largeurCellule, donneesPacman.ligneJoueur * hauteurCellule, null) }
        fantomeRedimensionne?.let { b -> fantomes.forEach { f -> canvas.drawBitmap(b, f.colonneGrinch * largeurCellule, f.ligneGrinch * hauteurCellule, null) } }
    }
}