package com.data.bingocard

import android.util.Log
import android.graphics.Color
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.lifecycle.ViewModelProvider
import com.data.bingocard.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: MainActivityViewModel
    private var bingoBoard: Array<IntArray> = Array(5) { IntArray(5) }
    // Global column/row ranges (B, I, N, G, O)
    private val ranges: Array<IntRange> = arrayOf(
        1..15,   // Index 0
        16..30,  // Index 1
        31..45,  // Index 2
        46..60,  // Index 3
        61..75   // Index 4
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        bingoBoard[2][2] = 0
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        
        //Textview
        val textviewLaneB1 : TextView = findViewById(R.id.laneB1)
        val textviewLaneB2 : TextView = findViewById(R.id.laneB2)
        val textviewLaneB3 : TextView = findViewById(R.id.laneB3)
        val textviewLaneB4 : TextView = findViewById(R.id.laneB4)
        val textviewLaneB5 : TextView = findViewById(R.id.laneB5)

        val textviewLaneI1 : TextView = findViewById(R.id.laneI1)
        val textviewLaneI2 : TextView = findViewById(R.id.laneI2)
        val textviewLaneI3 : TextView = findViewById(R.id.laneI3)
        val textviewLaneI4 : TextView = findViewById(R.id.laneI4)
        val textviewLaneI5 : TextView = findViewById(R.id.laneI5)

        val textviewLaneN1 : TextView = findViewById(R.id.laneN1)
        val textviewLaneN2 : TextView = findViewById(R.id.laneN2)
        val textviewLaneN4 : TextView = findViewById(R.id.laneN4)
        val textviewLaneN5 : TextView = findViewById(R.id.laneN5)

        val textviewLaneG1 : TextView = findViewById(R.id.laneG1)
        val textviewLaneG2 : TextView = findViewById(R.id.laneG2)
        val textviewLaneG3 : TextView = findViewById(R.id.laneG3)
        val textviewLaneG4 : TextView = findViewById(R.id.laneG4)
        val textviewLaneG5 : TextView = findViewById(R.id.laneG5)

        val textviewLaneO1 : TextView = findViewById(R.id.laneO1)
        val textviewLaneO2 : TextView = findViewById(R.id.laneO2)
        val textviewLaneO3 : TextView = findViewById(R.id.laneO3)
        val textviewLaneO4 : TextView = findViewById(R.id.laneO4)
        val textviewLaneO5 : TextView = findViewById(R.id.laneO5)

        viewModel = ViewModelProvider(this)[MainActivityViewModel::class.java]
        //Initial Background Color
        resetBackground()

        //LaneB
        binding.laneB1.setOnClickListener {
            if (viewModel.laneB1==0){
                viewModel.laneB1Gray()
                setLaneB1Background(viewModel.laneB1)
            }else{
                viewModel.laneB1White()
                setLaneB1Background(viewModel.laneB1)
            }
        }

        binding.laneB2.setOnClickListener {
            if (viewModel.laneB2==0){
                viewModel.laneB2Gray()
                setLaneB2Background(viewModel.laneB2)
            }else{
                viewModel.laneB2White()
                setLaneB2Background(viewModel.laneB2)
            }
        }

        binding.laneB3.setOnClickListener {
            if (viewModel.laneB3==0){
                viewModel.laneB3Gray()
                setLaneB3Background(viewModel.laneB3)
            }else{
                viewModel.laneB3White()
                setLaneB3Background(viewModel.laneB3)
            }
        }

        binding.laneB4.setOnClickListener {
            if (viewModel.laneB4==0){
                viewModel.laneB4Gray()
                setLaneB4Background(viewModel.laneB4)
            }else{
                viewModel.laneB4White()
                setLaneB4Background(viewModel.laneB4)
            }
        }

        binding.laneB5.setOnClickListener {
            if (viewModel.laneB5==0){
                viewModel.laneB5Gray()
                setLaneB5Background(viewModel.laneB5)
            }else{
                viewModel.laneB5White()
                setLaneB5Background(viewModel.laneB5)
            }
        }

        //LaneI
        binding.laneI1.setOnClickListener {
            if (viewModel.laneI1==0){
                viewModel.laneI1Gray()
                setLaneI1Background(viewModel.laneI1)
            }else{
                viewModel.laneI1White()
                setLaneI1Background(viewModel.laneI1)
            }
        }

        binding.laneI2.setOnClickListener {
            if (viewModel.laneI2==0){
                viewModel.laneI2Gray()
                setLaneI2Background(viewModel.laneI2)
            }else{
                viewModel.laneI2White()
                setLaneI2Background(viewModel.laneI2)
            }
        }

        binding.laneI3.setOnClickListener {
            if (viewModel.laneI3==0){
                viewModel.laneI3Gray()
                setLaneI3Background(viewModel.laneI3)
            }else{
                viewModel.laneI3White()
                setLaneI3Background(viewModel.laneI3)
            }
        }

        binding.laneI4.setOnClickListener {
            if (viewModel.laneI4==0){
                viewModel.laneI4Gray()
                setLaneI4Background(viewModel.laneI4)
            }else{
                viewModel.laneI4White()
                setLaneI4Background(viewModel.laneI4)
            }
        }

        binding.laneI5.setOnClickListener {
            if (viewModel.laneI5==0){
                viewModel.laneI5Gray()
                setLaneI5Background(viewModel.laneI5)
            }else{
                viewModel.laneI5White()
                setLaneI5Background(viewModel.laneI5)
            }
        }

        //LaneN
        binding.laneN1.setOnClickListener {
            if (viewModel.laneN1==0){
                viewModel.laneN1Gray()
                setLaneN1Background(viewModel.laneN1)
            }else{
                viewModel.laneN1White()
                setLaneN1Background(viewModel.laneN1)
            }
        }

        binding.laneN2.setOnClickListener {
            if (viewModel.laneN2==0){
                viewModel.laneN2Gray()
                setLaneN2Background(viewModel.laneN2)
            }else{
                viewModel.laneN2White()
                setLaneN2Background(viewModel.laneN2)
            }
        }

        binding.laneN3.setOnClickListener {
            if (viewModel.laneN3==0){
                viewModel.laneN3Gray()
                setLaneN3Background(viewModel.laneN3)
            }else{
                viewModel.laneN3White()
                setLaneN3Background(viewModel.laneN3)
            }
        }

        binding.laneN4.setOnClickListener {
            if (viewModel.laneN4==0){
                viewModel.laneN4Gray()
                setLaneN4Background(viewModel.laneN4)
            }else{
                viewModel.laneN4White()
                setLaneN4Background(viewModel.laneN4)
            }
        }

        binding.laneN5.setOnClickListener {
            if (viewModel.laneN5==0){
                viewModel.laneN5Gray()
                setLaneN5Background(viewModel.laneN5)
            }else{
                viewModel.laneN5White()
                setLaneN5Background(viewModel.laneN5)
            }
        }

        //LaneG
        binding.laneG1.setOnClickListener {
            if (viewModel.laneG1==0){
                viewModel.laneG1Gray()
                setLaneG1Background(viewModel.laneG1)
            }else{
                viewModel.laneG1White()
                setLaneG1Background(viewModel.laneG1)
            }
        }

        binding.laneG2.setOnClickListener {
            if (viewModel.laneG2==0){
                viewModel.laneG2Gray()
                setLaneG2Background(viewModel.laneG2)
            }else{
                viewModel.laneG2White()
                setLaneG2Background(viewModel.laneG2)
            }
        }

        binding.laneG3.setOnClickListener {
            if (viewModel.laneG3==0){
                viewModel.laneG3Gray()
                setLaneG3Background(viewModel.laneG3)
            }else{
                viewModel.laneG3White()
                setLaneG3Background(viewModel.laneG3)
            }
        }

        binding.laneG4.setOnClickListener {
            if (viewModel.laneG4==0){
                viewModel.laneG4Gray()
                setLaneG4Background(viewModel.laneG4)
            }else{
                viewModel.laneG4White()
                setLaneG4Background(viewModel.laneG4)
            }
        }

        binding.laneG5.setOnClickListener {
            if (viewModel.laneG5==0){
                viewModel.laneG5Gray()
                setLaneG5Background(viewModel.laneG5)
            }else{
                viewModel.laneG5White()
                setLaneG5Background(viewModel.laneG5)
            }
        }

        //LaneO
        binding.laneO1.setOnClickListener {
            if (viewModel.laneO1==0){
                viewModel.laneO1Gray()
                setLaneO1Background(viewModel.laneO1)
            }else{
                viewModel.laneO1White()
                setLaneO1Background(viewModel.laneO1)
            }
        }

        binding.laneO2.setOnClickListener {
            if (viewModel.laneO2==0){
                viewModel.laneO2Gray()
                setLaneO2Background(viewModel.laneO2)
            }else{
                viewModel.laneO2White()
                setLaneO2Background(viewModel.laneO2)
            }
        }

        binding.laneO3.setOnClickListener {
            if (viewModel.laneO3==0){
                viewModel.laneO3Gray()
                setLaneO3Background(viewModel.laneO3)
            }else{
                viewModel.laneO3White()
                setLaneO3Background(viewModel.laneO3)
            }
        }

        binding.laneO4.setOnClickListener {
            if (viewModel.laneO4==0){
                viewModel.laneO4Gray()
                setLaneO4Background(viewModel.laneO4)
            }else{
                viewModel.laneO4White()
                setLaneO4Background(viewModel.laneO4)
            }
        }

        binding.laneO5.setOnClickListener {
            if (viewModel.laneO5==0){
                viewModel.laneO5Gray()
                setLaneO5Background(viewModel.laneO5)
            }else{
                viewModel.laneO5White()
                setLaneO5Background(viewModel.laneO5)
            }
        }

        viewModel.bingoBoard.observe(this) { textList ->
            textviewLaneB1.text = textList[0][0].toString()
            textviewLaneB2.text = textList[0][1].toString()
            textviewLaneB3.text = textList[0][2].toString()
            textviewLaneB4.text = textList[0][3].toString()
            textviewLaneB5.text = textList[0][4].toString()

            textviewLaneI1.text = textList[1][0].toString()
            textviewLaneI2.text = textList[1][1].toString()
            textviewLaneI3.text = textList[1][2].toString()
            textviewLaneI4.text = textList[1][3].toString()
            textviewLaneI5.text = textList[1][4].toString()

            textviewLaneN1.text = textList[2][0].toString()
            textviewLaneN2.text = textList[2][1].toString()
            textviewLaneN4.text = textList[2][3].toString()
            textviewLaneN5.text = textList[2][4].toString()

            textviewLaneG1.text = textList[3][0].toString()
            textviewLaneG2.text = textList[3][1].toString()
            textviewLaneG3.text = textList[3][2].toString()
            textviewLaneG4.text = textList[3][3].toString()
            textviewLaneG5.text = textList[3][4].toString()

            textviewLaneO1.text = textList[4][0].toString()
            textviewLaneO2.text = textList[4][1].toString()
            textviewLaneO3.text = textList[4][2].toString()
            textviewLaneO4.text = textList[4][3].toString()
            textviewLaneO5.text = textList[4][4].toString()
        }

        //MenuBar
        binding.materialToolbar.setOnMenuItemClickListener{selectItem->
            when(selectItem.itemId){
                R.id.editNumber-> {
                    showEditDialog()
                }
                R.id.menuModify-> {
                    showModifyDialog()
                }
                R.id.menuClearColor->{
                    makeBackgroundWhite()
                    resetBackground()
                }
            }
            true
        }
    }
    private fun makeBackgroundWhite(){
        viewModel.laneB1White()
        viewModel.laneB2White()
        viewModel.laneB3White()
        viewModel.laneB4White()
        viewModel.laneB5White()

        viewModel.laneI1White()
        viewModel.laneI2White()
        viewModel.laneI3White()
        viewModel.laneI4White()
        viewModel.laneI5White()

        viewModel.laneN1White()
        viewModel.laneN2White()
        viewModel.laneN3White()
        viewModel.laneN4White()
        viewModel.laneN5White()

        viewModel.laneG1White()
        viewModel.laneG2White()
        viewModel.laneG3White()
        viewModel.laneG4White()
        viewModel.laneG5White()
        
        viewModel.laneO1White()
        viewModel.laneO2White()
        viewModel.laneO3White()
        viewModel.laneO4White()
        viewModel.laneO5White()
        
    }
    private fun resetBackground(){
        setLaneB1Background(viewModel.laneB1)
        setLaneB2Background(viewModel.laneB2)
        setLaneB3Background(viewModel.laneB3)
        setLaneB4Background(viewModel.laneB4)
        setLaneB5Background(viewModel.laneB5)

        setLaneI1Background(viewModel.laneI1)
        setLaneI2Background(viewModel.laneI2)
        setLaneI3Background(viewModel.laneI3)
        setLaneI4Background(viewModel.laneI4)
        setLaneI5Background(viewModel.laneI5)

        setLaneN1Background(viewModel.laneN1)
        setLaneN2Background(viewModel.laneN2)
        setLaneN3Background(viewModel.laneN3)
        setLaneN4Background(viewModel.laneN4)
        setLaneN5Background(viewModel.laneN5)

        setLaneG1Background(viewModel.laneG1)
        setLaneG2Background(viewModel.laneG2)
        setLaneG3Background(viewModel.laneG3)
        setLaneG4Background(viewModel.laneG4)
        setLaneG5Background(viewModel.laneG5)

        setLaneO1Background(viewModel.laneO1)
        setLaneO2Background(viewModel.laneO2)
        setLaneO3Background(viewModel.laneO3)
        setLaneO4Background(viewModel.laneO4)
        setLaneO5Background(viewModel.laneO5)
    }

    private fun showEditDialog(){
        val dialogLayout = layoutInflater.inflate(R.layout.edit_input,null)
        
        val inputB1 = dialogLayout.findViewById<EditText>(R.id.inputNumberB1)
        val inputB2 = dialogLayout.findViewById<EditText>(R.id.inputNumberB2)
        val inputB3 = dialogLayout.findViewById<EditText>(R.id.inputNumberB3)
        val inputB4 = dialogLayout.findViewById<EditText>(R.id.inputNumberB4)
        val inputB5 = dialogLayout.findViewById<EditText>(R.id.inputNumberB5)

        val inputI1 = dialogLayout.findViewById<EditText>(R.id.inputNumberI1)
        val inputI2 = dialogLayout.findViewById<EditText>(R.id.inputNumberI2)
        val inputI3 = dialogLayout.findViewById<EditText>(R.id.inputNumberI3)
        val inputI4 = dialogLayout.findViewById<EditText>(R.id.inputNumberI4)
        val inputI5 = dialogLayout.findViewById<EditText>(R.id.inputNumberI5)

        val inputN1 = dialogLayout.findViewById<EditText>(R.id.inputNumberN1)
        val inputN2 = dialogLayout.findViewById<EditText>(R.id.inputNumberN2)
        val inputN4 = dialogLayout.findViewById<EditText>(R.id.inputNumberN4)
        val inputN5 = dialogLayout.findViewById<EditText>(R.id.inputNumberN5)

        val inputG1 = dialogLayout.findViewById<EditText>(R.id.inputNumberG1)
        val inputG2 = dialogLayout.findViewById<EditText>(R.id.inputNumberG2)
        val inputG3 = dialogLayout.findViewById<EditText>(R.id.inputNumberG3)
        val inputG4 = dialogLayout.findViewById<EditText>(R.id.inputNumberG4)
        val inputG5 = dialogLayout.findViewById<EditText>(R.id.inputNumberG5)

        val inputO1 = dialogLayout.findViewById<EditText>(R.id.inputNumberO1)
        val inputO2 = dialogLayout.findViewById<EditText>(R.id.inputNumberO2)
        val inputO3 = dialogLayout.findViewById<EditText>(R.id.inputNumberO3)
        val inputO4 = dialogLayout.findViewById<EditText>(R.id.inputNumberO4)
        val inputO5 = dialogLayout.findViewById<EditText>(R.id.inputNumberO5)
        
        
        val alertDialogBuilder = AlertDialog.Builder(this,R.style.MyDialogTheme)
            .setTitle("Input Card Number")
            .setView(dialogLayout)
            .setPositiveButton("Save",null)
            .setNegativeButton("Cancel",null)
            .create()
        alertDialogBuilder.show()

        alertDialogBuilder.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener {
            val newBoard = Array(5){ IntArray(5) }
            val allInputs = listOf(
                inputB1, inputB2, inputB3, inputB4, inputB5,
                inputI1, inputI2, inputI3, inputI4, inputI5,
                inputN1, inputN2, /* skip N3 */ inputN4, inputN5,
                inputG1, inputG2, inputG3, inputG4, inputG5,
                inputO1, inputO2, inputO3, inputO4, inputO5
            )

            var hasEmptyField = false

            for (editText in allInputs) {
                if (editText.text.isNullOrBlank()) {
                    editText.error = "Required"
                    hasEmptyField = true
                }
            }

            if (hasEmptyField) {
                Toast.makeText(applicationContext,"The cell is empty", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            else{
                newBoard[0][0]= inputB1.text.toString().trim().toInt()
                newBoard[0][1]= inputB2.text.toString().trim().toInt()
                newBoard[0][2]= inputB3.text.toString().trim().toInt()
                newBoard[0][3]= inputB4.text.toString().trim().toInt()
                newBoard[0][4]= inputB5.text.toString().trim().toInt()

                newBoard[1][0]= inputI1.text.toString().trim().toInt()
                newBoard[1][1]= inputI2.text.toString().trim().toInt()
                newBoard[1][2]= inputI3.text.toString().trim().toInt()
                newBoard[1][3]= inputI4.text.toString().trim().toInt()
                newBoard[1][4]= inputI5.text.toString().trim().toInt()

                newBoard[2][0]= inputN1.text.toString().trim().toInt()
                newBoard[2][1]= inputN2.text.toString().trim().toInt()
                newBoard[2][3]= inputN4.text.toString().trim().toInt()
                newBoard[2][4]= inputN5.text.toString().trim().toInt()

                newBoard[3][0]= inputG1.text.toString().trim().toInt()
                newBoard[3][1]= inputG2.text.toString().trim().toInt()
                newBoard[3][2]= inputG3.text.toString().trim().toInt()
                newBoard[3][3]= inputG4.text.toString().trim().toInt()
                newBoard[3][4]= inputG5.text.toString().trim().toInt()

                newBoard[4][0]= inputO1.text.toString().trim().toInt()
                newBoard[4][1]= inputO2.text.toString().trim().toInt()
                newBoard[4][2]= inputO3.text.toString().trim().toInt()
                newBoard[4][3]= inputO4.text.toString().trim().toInt()
                newBoard[4][4]= inputO5.text.toString().trim().toInt()

                if(validateBoard(newBoard, ranges)){
                    // Set the center cell [2][2] to 0 to represent "FREE" space
                    newBoard[2][2] = 0
                    viewModel.updateBoard(newBoard)
                    makeBackgroundWhite()
                    resetBackground()
                    alertDialogBuilder.dismiss()
                }else{
                    Toast.makeText(applicationContext,"Enter valid numbers within each column's range.", Toast.LENGTH_LONG).show()
                    return@setOnClickListener
                }
            }
        }

        alertDialogBuilder.getButton(AlertDialog.BUTTON_NEGATIVE).setOnClickListener {
            alertDialogBuilder.dismiss()
        }
    }

    private fun showModifyDialog(){
        val dialogLayout = layoutInflater.inflate(R.layout.edit_input,null)
        val previousBoard = viewModel.getCurrentBoardCopy()
        dialogLayout.findViewById<EditText>(R.id.inputNumberB1).setText(previousBoard[0][0].toString())
        dialogLayout.findViewById<EditText>(R.id.inputNumberB2).setText(previousBoard[0][1].toString())
        dialogLayout.findViewById<EditText>(R.id.inputNumberB3).setText(previousBoard[0][2].toString())
        dialogLayout.findViewById<EditText>(R.id.inputNumberB4).setText(previousBoard[0][3].toString())
        dialogLayout.findViewById<EditText>(R.id.inputNumberB5).setText(previousBoard[0][4].toString())

        dialogLayout.findViewById<EditText>(R.id.inputNumberI1).setText(previousBoard[1][0].toString())
        dialogLayout.findViewById<EditText>(R.id.inputNumberI2).setText(previousBoard[1][1].toString())
        dialogLayout.findViewById<EditText>(R.id.inputNumberI3).setText(previousBoard[1][2].toString())
        dialogLayout.findViewById<EditText>(R.id.inputNumberI4).setText(previousBoard[1][3].toString())
        dialogLayout.findViewById<EditText>(R.id.inputNumberI5).setText(previousBoard[1][4].toString())

        dialogLayout.findViewById<EditText>(R.id.inputNumberN1).setText(previousBoard[2][0].toString())
        dialogLayout.findViewById<EditText>(R.id.inputNumberN2).setText(previousBoard[2][1].toString())
        dialogLayout.findViewById<EditText>(R.id.inputNumberN4).setText(previousBoard[2][3].toString())
        dialogLayout.findViewById<EditText>(R.id.inputNumberN5).setText(previousBoard[2][4].toString())

        dialogLayout.findViewById<EditText>(R.id.inputNumberG1).setText(previousBoard[3][0].toString())
        dialogLayout.findViewById<EditText>(R.id.inputNumberG2).setText(previousBoard[3][1].toString())
        dialogLayout.findViewById<EditText>(R.id.inputNumberG3).setText(previousBoard[3][2].toString())
        dialogLayout.findViewById<EditText>(R.id.inputNumberG4).setText(previousBoard[3][3].toString())
        dialogLayout.findViewById<EditText>(R.id.inputNumberG5).setText(previousBoard[3][4].toString())

        dialogLayout.findViewById<EditText>(R.id.inputNumberO1).setText(previousBoard[4][0].toString())
        dialogLayout.findViewById<EditText>(R.id.inputNumberO2).setText(previousBoard[4][1].toString())
        dialogLayout.findViewById<EditText>(R.id.inputNumberO3).setText(previousBoard[4][2].toString())
        dialogLayout.findViewById<EditText>(R.id.inputNumberO4).setText(previousBoard[4][3].toString())
        dialogLayout.findViewById<EditText>(R.id.inputNumberO5).setText(previousBoard[4][4].toString())
        
        
        val inputB1 = dialogLayout.findViewById<EditText>(R.id.inputNumberB1)
        val inputB2 = dialogLayout.findViewById<EditText>(R.id.inputNumberB2)
        val inputB3 = dialogLayout.findViewById<EditText>(R.id.inputNumberB3)
        val inputB4 = dialogLayout.findViewById<EditText>(R.id.inputNumberB4)
        val inputB5 = dialogLayout.findViewById<EditText>(R.id.inputNumberB5)

        val inputI1 = dialogLayout.findViewById<EditText>(R.id.inputNumberI1)
        val inputI2 = dialogLayout.findViewById<EditText>(R.id.inputNumberI2)
        val inputI3 = dialogLayout.findViewById<EditText>(R.id.inputNumberI3)
        val inputI4 = dialogLayout.findViewById<EditText>(R.id.inputNumberI4)
        val inputI5 = dialogLayout.findViewById<EditText>(R.id.inputNumberI5)

        val inputN1 = dialogLayout.findViewById<EditText>(R.id.inputNumberN1)
        val inputN2 = dialogLayout.findViewById<EditText>(R.id.inputNumberN2)
        val inputN4 = dialogLayout.findViewById<EditText>(R.id.inputNumberN4)
        val inputN5 = dialogLayout.findViewById<EditText>(R.id.inputNumberN5)

        val inputG1 = dialogLayout.findViewById<EditText>(R.id.inputNumberG1)
        val inputG2 = dialogLayout.findViewById<EditText>(R.id.inputNumberG2)
        val inputG3 = dialogLayout.findViewById<EditText>(R.id.inputNumberG3)
        val inputG4 = dialogLayout.findViewById<EditText>(R.id.inputNumberG4)
        val inputG5 = dialogLayout.findViewById<EditText>(R.id.inputNumberG5)

        val inputO1 = dialogLayout.findViewById<EditText>(R.id.inputNumberO1)
        val inputO2 = dialogLayout.findViewById<EditText>(R.id.inputNumberO2)
        val inputO3 = dialogLayout.findViewById<EditText>(R.id.inputNumberO3)
        val inputO4 = dialogLayout.findViewById<EditText>(R.id.inputNumberO4)
        val inputO5 = dialogLayout.findViewById<EditText>(R.id.inputNumberO5)


        val alertDialogBuilder = AlertDialog.Builder(this,R.style.MyDialogTheme)
            .setTitle("Input Card Number")
            .setView(dialogLayout)
            .setPositiveButton("Save",null)
            .setNegativeButton("Cancel",null)
            .create()
        alertDialogBuilder.show()

        alertDialogBuilder.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener {
            val newBoard = Array(5){ IntArray(5) }
            val allInputs = listOf(
                inputB1, inputB2, inputB3, inputB4, inputB5,
                inputI1, inputI2, inputI3, inputI4, inputI5,
                inputN1, inputN2, /* skip N3 */ inputN4, inputN5,
                inputG1, inputG2, inputG3, inputG4, inputG5,
                inputO1, inputO2, inputO3, inputO4, inputO5
            )

            var hasEmptyField = false

            for (editText in allInputs) {
                if (editText.text.isNullOrBlank()) {
                    editText.error = "Required"
                    hasEmptyField = true
                }
            }

            if (hasEmptyField) {
                Toast.makeText(applicationContext,"The cell is empty", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            else{
                newBoard[0][0]= inputB1.text.toString().trim().toInt()
                newBoard[0][1]= inputB2.text.toString().trim().toInt()
                newBoard[0][2]= inputB3.text.toString().trim().toInt()
                newBoard[0][3]= inputB4.text.toString().trim().toInt()
                newBoard[0][4]= inputB5.text.toString().trim().toInt()

                newBoard[1][0]= inputI1.text.toString().trim().toInt()
                newBoard[1][1]= inputI2.text.toString().trim().toInt()
                newBoard[1][2]= inputI3.text.toString().trim().toInt()
                newBoard[1][3]= inputI4.text.toString().trim().toInt()
                newBoard[1][4]= inputI5.text.toString().trim().toInt()

                newBoard[2][0]= inputN1.text.toString().trim().toInt()
                newBoard[2][1]= inputN2.text.toString().trim().toInt()
                newBoard[2][3]= inputN4.text.toString().trim().toInt()
                newBoard[2][4]= inputN5.text.toString().trim().toInt()

                newBoard[3][0]= inputG1.text.toString().trim().toInt()
                newBoard[3][1]= inputG2.text.toString().trim().toInt()
                newBoard[3][2]= inputG3.text.toString().trim().toInt()
                newBoard[3][3]= inputG4.text.toString().trim().toInt()
                newBoard[3][4]= inputG5.text.toString().trim().toInt()

                newBoard[4][0]= inputO1.text.toString().trim().toInt()
                newBoard[4][1]= inputO2.text.toString().trim().toInt()
                newBoard[4][2]= inputO3.text.toString().trim().toInt()
                newBoard[4][3]= inputO4.text.toString().trim().toInt()
                newBoard[4][4]= inputO5.text.toString().trim().toInt()

                if(validateBoard(newBoard, ranges)){
                    // Set the center cell [2][2] to 0 to represent "FREE" space
                    newBoard[2][2] = 0
                    viewModel.updateBoard(newBoard)
                    alertDialogBuilder.dismiss()
                }else{
                    Toast.makeText(applicationContext,"Enter valid numbers within each column's range.", Toast.LENGTH_LONG).show()
                    return@setOnClickListener
                }
            }
        }

        alertDialogBuilder.getButton(AlertDialog.BUTTON_NEGATIVE).setOnClickListener {
            alertDialogBuilder.dismiss()
        }
    }

    fun validateBoard(board: Array<IntArray>, colRanges: Array<IntRange>): Boolean {
        for (row in 0 until 5) {
            val seenInRow = mutableSetOf<Int>() // Resets for every row

            for (col in 0 until 5) {
                if (row == 2 && col == 2) continue // Skip center FREE space if applicable

                val num = board[row][col]
                val allowedRange = colRanges[row]

                // 1. Check if number is within the column's specific range
                if (num !in allowedRange) {
                    return false
                }

                // 2. Check if number already appeared in this row
                if (!seenInRow.add(num)) {
                    return false
                }
            }
        }
        return true
    }


    private fun setLaneB1Background(laneB1: Int) {
        if(laneB1 == 0){
            binding.laneB1.setBackgroundColor(Color.WHITE)
        }else{
            binding.laneB1.setBackgroundColor(Color.GRAY)
        }
    }

    private fun setLaneB2Background(laneB2: Int) {
        if(laneB2 == 0){
            binding.laneB2.setBackgroundColor(Color.WHITE)
        }else{
            binding.laneB2.setBackgroundColor(Color.GRAY)
        }
    }

    private fun setLaneB3Background(laneB3: Int) {
        if(laneB3 == 0){
            binding.laneB3.setBackgroundColor(Color.WHITE)
        }else{
            binding.laneB3.setBackgroundColor(Color.GRAY)
        }
    }

    private fun setLaneB4Background(laneB4: Int) {
        if(laneB4 == 0){
            binding.laneB4.setBackgroundColor(Color.WHITE)
        }else{
            binding.laneB4.setBackgroundColor(Color.GRAY)
        }
    }

    private fun setLaneB5Background(laneB5: Int) {
        if(laneB5 == 0){
            binding.laneB5.setBackgroundColor(Color.WHITE)
        }else{
            binding.laneB5.setBackgroundColor(Color.GRAY)
        }
    }

    private fun setLaneI1Background(laneI1: Int) {
        if(laneI1 == 0){
            binding.laneI1.setBackgroundColor(Color.WHITE)
        }else{
            binding.laneI1.setBackgroundColor(Color.GRAY)
        }
    }

    private fun setLaneI2Background(laneI2: Int) {
        if(laneI2 == 0){
            binding.laneI2.setBackgroundColor(Color.WHITE)
        }else{
            binding.laneI2.setBackgroundColor(Color.GRAY)
        }
    }

    private fun setLaneI3Background(laneI3: Int) {
        if(laneI3 == 0){
            binding.laneI3.setBackgroundColor(Color.WHITE)
        }else{
            binding.laneI3.setBackgroundColor(Color.GRAY)
        }
    }

    private fun setLaneI4Background(laneI4: Int) {
        if(laneI4 == 0){
            binding.laneI4.setBackgroundColor(Color.WHITE)
        }else{
            binding.laneI4.setBackgroundColor(Color.GRAY)
        }
    }

    private fun setLaneI5Background(laneI5: Int) {
        if(laneI5 == 0){
            binding.laneI5.setBackgroundColor(Color.WHITE)
        }else{
            binding.laneI5.setBackgroundColor(Color.GRAY)
        }
    }

    private fun setLaneN1Background(laneN1: Int) {
        if(laneN1 == 0){
            binding.laneN1.setBackgroundColor(Color.WHITE)
        }else{
            binding.laneN1.setBackgroundColor(Color.GRAY)
        }
    }

    private fun setLaneN2Background(laneN2: Int) {
        if(laneN2 == 0){
            binding.laneN2.setBackgroundColor(Color.WHITE)
        }else{
            binding.laneN2.setBackgroundColor(Color.GRAY)
        }
    }

    private fun setLaneN3Background(laneN3: Int) {
        if(laneN3 == 0){
            binding.laneN3.setBackgroundColor(Color.WHITE)
        }else{
            binding.laneN3.setBackgroundColor(Color.GRAY)
        }
    }

    private fun setLaneN4Background(laneN4: Int) {
        if(laneN4 == 0){
            binding.laneN4.setBackgroundColor(Color.WHITE)
        }else{
            binding.laneN4.setBackgroundColor(Color.GRAY)
        }
    }

    private fun setLaneN5Background(laneN5: Int) {
        if(laneN5 == 0){
            binding.laneN5.setBackgroundColor(Color.WHITE)
        }else{
            binding.laneN5.setBackgroundColor(Color.GRAY)
        }
    }

    private fun setLaneG1Background(laneG1: Int) {
        if(laneG1 == 0){
            binding.laneG1.setBackgroundColor(Color.WHITE)
        }else{
            binding.laneG1.setBackgroundColor(Color.GRAY)
        }
    }

    private fun setLaneG2Background(laneG2: Int) {
        if(laneG2 == 0){
            binding.laneG2.setBackgroundColor(Color.WHITE)
        }else{
            binding.laneG2.setBackgroundColor(Color.GRAY)
        }
    }

    private fun setLaneG3Background(laneG3: Int) {
        if(laneG3 == 0){
            binding.laneG3.setBackgroundColor(Color.WHITE)
        }else{
            binding.laneG3.setBackgroundColor(Color.GRAY)
        }
    }

    private fun setLaneG4Background(laneG4: Int) {
        if(laneG4 == 0){
            binding.laneG4.setBackgroundColor(Color.WHITE)
        }else{
            binding.laneG4.setBackgroundColor(Color.GRAY)
        }
    }

    private fun setLaneG5Background(laneG5: Int) {
        if(laneG5 == 0){
            binding.laneG5.setBackgroundColor(Color.WHITE)
        }else{
            binding.laneG5.setBackgroundColor(Color.GRAY)
        }
    }

    private fun setLaneO1Background(laneO1: Int) {
        if(laneO1 == 0){
            binding.laneO1.setBackgroundColor(Color.WHITE)
        }else{
            binding.laneO1.setBackgroundColor(Color.GRAY)
        }
    }

    private fun setLaneO2Background(laneO2: Int) {
        if(laneO2 == 0){
            binding.laneO2.setBackgroundColor(Color.WHITE)
        }else{
            binding.laneO2.setBackgroundColor(Color.GRAY)
        }
    }

    private fun setLaneO3Background(laneO3: Int) {
        if(laneO3 == 0){
            binding.laneO3.setBackgroundColor(Color.WHITE)
        }else{
            binding.laneO3.setBackgroundColor(Color.GRAY)
        }
    }

    private fun setLaneO4Background(laneO4: Int) {
        if(laneO4 == 0){
            binding.laneO4.setBackgroundColor(Color.WHITE)
        }else{
            binding.laneO4.setBackgroundColor(Color.GRAY)
        }
    }

    private fun setLaneO5Background(laneO5: Int) {
        if(laneO5 == 0){
            binding.laneO5.setBackgroundColor(Color.WHITE)
        }else{
            binding.laneO5.setBackgroundColor(Color.GRAY)
        }
    }

}

