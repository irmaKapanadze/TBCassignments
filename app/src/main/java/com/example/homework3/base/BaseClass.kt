package com.example.homework3.base

import androidx.fragment.app.Fragment
import androidx.viewbinding.ViewBinding
import android.view.LayoutInflater
import android.view.ViewGroup
import android.os.Bundle
import android.view.View

abstract class BaseClass<VB : ViewBinding>(private val inflate: (LayoutInflater, ViewGroup?, Boolean) -> VB) :
    Fragment() {
    private var _binding: VB? = null
    protected val binding get() = _binding!!
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = inflate.invoke(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        listeners()
        bind()
    }

    override fun onResume() {
        super.onResume()
        observeResult()
    }

    abstract fun listeners()
    abstract fun bind()
    abstract fun observeResult()
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}