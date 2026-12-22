package com.data.bingocard

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class MainActivityViewModel:ViewModel() {
    private val _bingoBoard = MutableLiveData<Array<IntArray>>(Array(5){ IntArray(5)})
    val bingoBoard: LiveData<Array<IntArray>> = _bingoBoard

    var laneB1:Int = 0
    var laneB2:Int = 0
    var laneB3:Int = 0
    var laneB4:Int = 0
    var laneB5:Int = 0

    var laneI1:Int = 0
    var laneI2:Int = 0
    var laneI3:Int = 0
    var laneI4:Int = 0
    var laneI5:Int = 0

    var laneN1:Int = 0
    var laneN2:Int = 0
    var laneN3:Int = 0
    var laneN4:Int = 0
    var laneN5:Int = 0

    var laneG1:Int = 0
    var laneG2:Int = 0
    var laneG3:Int = 0
    var laneG4:Int = 0
    var laneG5:Int = 0

    var laneO1:Int = 0
    var laneO2:Int = 0
    var laneO3:Int = 0
    var laneO4:Int = 0
    var laneO5:Int = 0

    //update a live data
    fun updateBoard(newBoard: Array<IntArray>){
        newBoard [2][2] = 0 // Ensure center FREE slot stays 0
        // Creates a deep copy so mutations elsewhere don't accidentally wipe state
        _bingoBoard.value = Array(5) { row -> newBoard[row].clone() }
    }

    fun getCurrentBoardCopy(): Array<IntArray> {
        val current = _bingoBoard.value ?: Array(5) { IntArray(5) }
        return Array(5) { row -> current[row].clone() }
    }

    //Set to Gray Background
    fun laneB1Gray(){
        laneB1 = 1
    }

    fun laneB2Gray(){
        laneB2 = 1
    }

    fun laneB3Gray(){
        laneB3 = 1
    }

    fun laneB4Gray(){
        laneB4 = 1
    }

    fun laneB5Gray(){
        laneB5 = 1
    }

    fun laneI1Gray(){
        laneI1 = 1
    }

    fun laneI2Gray(){
        laneI2 = 1
    }

    fun laneI3Gray(){
        laneI3 = 1
    }

    fun laneI4Gray(){
        laneI4 = 1
    }

    fun laneI5Gray(){
        laneI5 = 1
    }

    fun laneN1Gray(){
        laneN1 = 1
    }

    fun laneN2Gray(){
        laneN2 = 1
    }

    fun laneN3Gray(){
        laneN3 = 1
    }

    fun laneN4Gray(){
        laneN4 = 1
    }

    fun laneN5Gray(){
        laneN5 = 1
    }

    fun laneG1Gray(){
        laneG1 = 1
    }

    fun laneG2Gray(){
        laneG2 = 1
    }

    fun laneG3Gray(){
        laneG3 = 1
    }

    fun laneG4Gray(){
        laneG4 = 1
    }

    fun laneG5Gray(){
        laneG5 = 1
    }

    fun laneO1Gray(){
        laneO1 = 1
    }

    fun laneO2Gray(){
        laneO2 = 1
    }

    fun laneO3Gray(){
        laneO3 = 1
    }

    fun laneO4Gray(){
        laneO4 = 1
    }

    fun laneO5Gray(){
        laneO5 = 1
    }

    //Set to White Background
    fun laneB1White(){
        laneB1 = 0
    }

    fun laneB2White(){
        laneB2 = 0
    }

    fun laneB3White(){
        laneB3 = 0
    }

    fun laneB4White(){
        laneB4 = 0
    }

    fun laneB5White(){
        laneB5 = 0
    }

    fun laneI1White(){
        laneI1 = 0
    }

    fun laneI2White(){
        laneI2 = 0
    }

    fun laneI3White(){
        laneI3 = 0
    }

    fun laneI4White(){
        laneI4 = 0
    }

    fun laneI5White(){
        laneI5 = 0
    }

    fun laneN1White(){
        laneN1 = 0
    }

    fun laneN2White(){
        laneN2 = 0
    }

    fun laneN3White(){
        laneN3 = 0
    }

    fun laneN4White(){
        laneN4 = 0
    }

    fun laneN5White(){
        laneN5 = 0
    }

    fun laneG1White(){
        laneG1 = 0
    }

    fun laneG2White(){
        laneG2 = 0
    }

    fun laneG3White(){
        laneG3 = 0
    }

    fun laneG4White(){
        laneG4 = 0
    }

    fun laneG5White(){
        laneG5 = 0
    }

    fun laneO1White(){
        laneO1 = 0
    }

    fun laneO2White(){
        laneO2 = 0
    }

    fun laneO3White(){
        laneO3 = 0
    }

    fun laneO4White(){
        laneO4 = 0
    }

    fun laneO5White(){
        laneO5 = 0
    }


}