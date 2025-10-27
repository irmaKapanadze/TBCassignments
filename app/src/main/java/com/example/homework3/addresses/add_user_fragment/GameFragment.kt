package com.example.homework3.addresses.add_user_fragment

import com.example.homework3.showSnackBar
import androidx.recyclerview.widget.GridLayoutManager
import androidx.navigation.fragment.navArgs
import com.example.homework3.R
import com.example.homework3.addresses.GameAdapter
import com.example.homework3.databinding.FragmentGameBinding
import com.example.homework3.base.BaseClass
import java.nio.file.Files.size
class GameFragment : BaseClass<FragmentGameBinding>(FragmentGameBinding::inflate) {
    private lateinit var gameAdapter: GameAdapter
    private var currentPlayer: ItemType = ItemType.X
    private val args:GameFragmentArgs by navArgs()

    private val boardSize by lazy{args.boardSize}
    private val winningCombos by lazy { generateWinningCombos(boardSize) }
    override fun listeners() {
     //wdmwkndwkdjwdnwjd
    }

    override fun bind() {
        setUpRecyclerView()
        restartGame()
    }

    private fun setUpRecyclerView() {
        gameAdapter = GameAdapter { clickedItem ->
            handleItemClick(clickedItem)
        }
        binding.recyclerView.apply {
            layoutManager = GridLayoutManager(requireContext(), boardSize)
            adapter=gameAdapter
            setHasFixedSize(true)
        }
    }
    private fun restartGame(){
        currentPlayer=ItemType.X
        val cellCount=boardSize*boardSize
        val initialBoard=List(cellCount){index->GameItem(index,ItemType.EMPTY)}
        gameAdapter.submitList(initialBoard)
    }

    private fun handleItemClick(clickedItem: GameItem) {
        val newBoard=gameAdapter.currentList.map{
                item ->
            if (item.id == clickedItem.id) {
                item.copy(type = currentPlayer)
            } else {
                item
            }
        }
        gameAdapter.submitList(newBoard)
        if (checkForWinner(newBoard)) {
            showSnackBar(" ${currentPlayer} winned")
            return
        }
        val isBoardFull = newBoard.none { it.type == ItemType.EMPTY }
        if (isBoardFull) {
            showSnackBar("fre!")
            return
        }
        currentPlayer = if (currentPlayer == ItemType.X) {
            ItemType.O
        } else {
            ItemType.X
        }

    }
    private fun generateWinningCombos(size: Int): List<List<Int>> {
        val combos = mutableListOf<List<Int>>()
        for (row in 0 until size) {
            val horizontalCombo = (0 until size).map { col -> row * size + col }
            combos.add(horizontalCombo)
        }
        for (col in 0 until size) {
            val verticalCombo = (0 until size).map { row -> row * size + col }
            combos.add(verticalCombo)
        }
        val mainDiagonal = (0 until size).map { i -> i * size + i }
        combos.add(mainDiagonal)
        val antiDiagonal = (0 until size).map { i -> i * size + (size - 1 - i) }
        combos.add(antiDiagonal)

        return combos
    }
    private fun checkForWinner(board: List<GameItem>): Boolean {
        for (combo in winningCombos) {
            val firstCellType = board[combo[0]].type
            if (firstCellType == ItemType.EMPTY) {
                continue
            }
            val isWinningCombo = combo.all { index -> board[index].type == firstCellType }
            if (isWinningCombo) {
                return true
            }
        }
        return false
    }

}