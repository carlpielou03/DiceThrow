package edu.temple.dicethrow

import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val sides: Int = 20
        if(supportFragmentManager.findFragmentById(R.id.fragmentContainerView) == null) {
         //   val dieFragment = DieFragment.newInstance(20)
            supportFragmentManager.beginTransaction()
                .add(R.id.fragmentContainerView, DieFragment.newInstance(sides))
                .add(R.id.fragmentContainerView2, DieFragment.newInstance(sides))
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