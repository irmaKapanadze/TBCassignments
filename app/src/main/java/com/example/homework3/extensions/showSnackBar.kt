package com.example.homework3.extensions

import com.google.android.material.snackbar.Snackbar
import androidx.fragment.app.Fragment

fun Fragment.showSnackBar(message:String,duration:Int=Snackbar.LENGTH_SHORT){
    view?.let{
        Snackbar.make(it,message,duration).show()
    }
}