package com.example.training_individual

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import com.example.training_individual.databinding.FragmentHomeBinding


class HomeFragment : Fragment() {

    private lateinit var binding: FragmentHomeBinding
    private lateinit var counter: CounterViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding = FragmentHomeBinding.inflate(layoutInflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        counter = ViewModelProvider(this).get(CounterViewModel::class.java)

        binding.counter.text = counter.getInitialCounter().toString()

        binding.increment.setOnClickListener {
            binding.counter.text = counter.incrementCounter().toString()
        }
        binding.decrement.setOnClickListener {
            binding.counter.text = counter.decrementCounter().toString()
        }



    }

}