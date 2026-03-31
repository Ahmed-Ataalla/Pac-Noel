package UPsay.myapplication

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val labyrinthe = findViewById<Maze>(R.id.maze)
        val texteScore = findViewById<TextView>(R.id.txtScore)
        val texteVies = findViewById<TextView>(R.id.txtHP)
        val menuOverlay = findViewById<LinearLayout>(R.id.menuOverlay)
        val boutonDemarrer = findViewById<Button>(R.id.btnStart)
        val texteStatut = findViewById<TextView>(R.id.statusText)

        // Ecouteurs pour l'interface
        labyrinthe.setScoreListener { s -> texteScore.text = s.toString() }
        labyrinthe.setLivesListener { v ->
            texteVies.text = "HP: $v"
            if (v <= 0) {
                texteStatut.text = "PARTIE TERMINEE"
                boutonDemarrer.text = "RECOMMENCER"
                menuOverlay.visibility = View.VISIBLE
            }
        }

        boutonDemarrer.setOnClickListener {
            menuOverlay.visibility = View.GONE
            labyrinthe.resetGame()
        }

        // Gestion des boutons de direction
        findViewById<Button>(R.id.btnUp).setOnClickListener { labyrinthe.changePacmanDirection(-1, 0) }
        findViewById<Button>(R.id.btnDown).setOnClickListener { labyrinthe.changePacmanDirection(1, 0) }
        findViewById<Button>(R.id.btnLeft).setOnClickListener { labyrinthe.changePacmanDirection(0, -1) }
        findViewById<Button>(R.id.btnRight).setOnClickListener { labyrinthe.changePacmanDirection(0, 1) }
    }
}