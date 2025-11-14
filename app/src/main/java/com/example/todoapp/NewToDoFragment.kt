package com.example.todoapp

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.todoapp.databinding.FragmentNewToDoBinding


class NewToDoFragment : Fragment() {
    private lateinit var binding: FragmentNewToDoBinding
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding = FragmentNewToDoBinding.inflate(inflater, container,false)
        return binding.root
    }
}