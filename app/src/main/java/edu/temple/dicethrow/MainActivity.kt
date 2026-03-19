package edu.temple.dicethrow

import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val dieViewModel  = ViewModelProvider(this)[DieViewModel::class.java]
        val sides: Int = 20
        //dieViewModel.setDieSides(sides)

        if(supportFragmentManager.findFragmentById(R.id.fragmentContainerView) == null) {
         //   val dieFragment = DieFragment.newInstance(20)
            val die1 = DieFragment.newInstance()
            val die2 = DieFragment.newInstance()
            supportFragmentManager.beginTransaction()
                .add(R.id.fragmentContainerView, die1)
                .add(R.id.fragmentContainerView2, die2)
                .commit()
        }
        findViewById<Button>(R.id.rollDiceButton).setOnClickListener {
//            dieFragment.rollDie()
            supportFragmentManager.findFragmentById(R.id.fragmentContainerView)?.run {
                (this as DieFragment).rollDie()

            }

            supportFragmentManager.findFragmentById(R.id.fragmentContainerView2)?.run {
                (this as DieFragment).rollDie()

            }
        }
    }
}