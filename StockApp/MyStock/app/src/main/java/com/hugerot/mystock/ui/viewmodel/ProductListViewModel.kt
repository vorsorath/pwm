package com.hugerot.mystock.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.hugerot.mystock.data.database.Product
import com.hugerot.mystock.data.repository.ProductRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

/**
 * ViewModel pour l'écran affichant la liste des produits d'une catégorie donnée.
 */
class ProductListViewModel(repository: ProductRepository, categoryName: String) : ViewModel() {
    val products: StateFlow<List<Product>> = repository.getProductsByCategory(categoryName)
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000L),
            initialValue = emptyList()
        )
}