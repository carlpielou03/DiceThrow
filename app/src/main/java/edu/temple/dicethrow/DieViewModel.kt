package edu.temple.dicethrow

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import kotlin.random.Random

class DieViewModel : ViewModel() {
    private val currentRoll = MutableLiveData<Int>()
    private val dieSides = MutableLiveData<Int>()
    fun setCurrentRoll(roll : Int) {
        currentRoll.value = roll
    }

    fun getCurrentRoll(): LiveData<Int> {
        return currentRoll
    }

    fun setDieSides(sides : Int) {
        dieSides.value = sides
    }

    fun getDieSides(): LiveData<Int> {
        return dieSides
    }



}