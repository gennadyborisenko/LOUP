package com.example.theloup.ui.screens.shoes

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.theloup.data.repository.ShoesRepository
import com.example.theloup.domain.model.Shoes
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.util.UUID
import javax.inject.Inject

@HiltViewModel
class ShoesViewModel @Inject constructor(
    private val shoesRepository: ShoesRepository
) : ViewModel() {

    val shoes: StateFlow<List<Shoes>> = shoesRepository.getAllShoes()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    fun addShoes(brand: String, model: String) {
        viewModelScope.launch {
            shoesRepository.addShoes(
                Shoes(
                    id = UUID.randomUUID().toString(),
                    brand = brand,
                    model = model,
                    purchaseDate = LocalDate.now()
                )
            )
        }
    }

    fun deleteShoes(shoes: Shoes) {
        viewModelScope.launch {
            shoesRepository.deleteShoes(shoes)
        }
    }
}
