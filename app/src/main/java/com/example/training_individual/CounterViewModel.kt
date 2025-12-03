package com.example.training_individual

import androidx.lifecycle.ViewModel

class CounterViewModel : ViewModel() {
    var counter:Int = 0

    fun getInitialCounter(): Int{
        return counter
    }
    fun incrementCounter() : Int{
        return ++counter
    }

    fun decrementCounter() : Int {
        return --counter
    }





}