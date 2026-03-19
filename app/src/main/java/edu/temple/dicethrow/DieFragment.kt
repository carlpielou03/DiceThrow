package edu.temple.dicethrow

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import kotlin.random.Random

class DieFragment : Fragment() {

//    private val DIESIDE = "sidenumber"
//    private val ROLL_KEY = "current_roll"

    lateinit var dieTextView: TextView
    lateinit var dieViewModel : DieViewModel

    var currentRoll: Int = 2

    var dieSides: Int = 20

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        dieViewModel = ViewModelProvider(this)[DieViewModel::class.java]
//        arguments?.let { // Must be weary of the multiple states like the starter state and etc.
////            it.getInt(DIESIDE).run {
////                dieSides = this
////                dieViewModel.setDieSides(dieSides)
////            }
//        }
//
//        savedInstanceState?.run {
////            currentRoll = getInt(ROLL_KEY)
////            dieViewModel.setCurrentRoll(currentRoll)
//        }

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_die, container, false).apply {
            dieTextView = findViewById(R.id.dieTextView)
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        dieViewModel.getCurrentRoll().observe(viewLifecycleOwner){
            if(it == 0) {
                rollDie()
               // dieViewModel.rollDie()
            } else {
                dieTextView.text = it.toString()
            }
        }

//        if(currentRoll == 0) {
//            rollDie()
//        } else {
//            dieTextView.text = currentRoll.toString()
//        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)

//        outState.putInt(ROLL_KEY, currentRoll)
    }

    fun rollDie() {
        dieViewModel.setCurrentRoll(Random.nextInt(1,dieSides + 1))
       // currentRoll = Random.nextInt(1,dieSides + 1)
      //  dieTextView.text = currentRoll.toString()
    }

    companion object {
//        fun newInstance (sides: Int) = DieFragment().apply {
//            arguments = Bundle().apply {
//                //putInt(DIESIDE, sides)
//            }
//        }

        fun newInstance () = DieFragment().apply {

        }
    }
}