package com.example.tbc_projects.presentation.extension

import android.view.View

fun View.setVisible(condition: Boolean) {
    visibility = if (condition) View.VISIBLE else View.GONE
}