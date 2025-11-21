package com.nbo.listadodelugares.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nbo.listadodelugares.model.Turism
import com.nbo.listadodelugares.data.TurismRepository
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class MainViewModel : ViewModel() {

    private val repository : TurismRepository = TurismRepository()

    suspend fun getTurismList(): StateFlow<List<Turism>> = repository.getTurismList().stateIn(viewModelScope)

    suspend fun getTurismById(id: Int) : StateFlow<Turism?> = repository.getTurismById(id).stateIn(viewModelScope)

}