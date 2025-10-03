package com.example.homework3

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.homework3.databinding.ActivityMainBinding
import android.util.Patterns
import android.widget.Toast


class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    val anagramList: MutableList<String> = mutableListOf()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.saveButton.setOnClickListener {
            saveInfo()
        }
        binding.output.setOnClickListener {
            outputInfo()
        }
        binding.clearButton.setOnClickListener {
            clearInfo()
        }



    }

    private fun saveInfo(){
        val member = binding.anagram.text.toString().trim()
        if (member.isNotEmpty()) {
            anagramList.add(member)
        } else {
            Toast.makeText(this, "Invalid information.Try again.", Toast.LENGTH_LONG).show()
        }
    }
    private fun outputInfo(){
        if (anagramList.isEmpty()) {
            binding.resultInfo.text = "The list is empty."
            binding.numberOfContainers.text = "0"
            return
        }

        val groupedAnagrams = groupAnagrams(anagramList)
        val containerCount = groupedAnagrams.size

        binding.numberOfContainers.text = containerCount.toString()

        val resultText = groupedAnagrams.values.joinToString(separator = "\n\n") { group ->
            "[" + group.joinToString(separator = ", ") { "\"$it\"" } + "]"
        }
        binding.resultInfo.text = resultText
    }

    private fun clearInfo() {
        anagramList.clear()
        binding.anagram.text.clear()
        binding.numberOfContainers.text = "0"
        binding.resultInfo.text = ""


    }


    private fun groupAnagrams(words: List<String>): Map<String, List<String>> {
        return words.groupBy { word ->
            word.lowercase().toCharArray().sorted().joinToString("")
        }

    }


}
