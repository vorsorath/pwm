package com.hugerot.mystock.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.hugerot.mystock.data.repository.ProductRepository

/**
 * Factory pour pouvoir passer des arguments (comme l'ID du produit ou le nom de la catégorie)
 * aux constructeurs des ViewModels. C'est une pratique standard en MVVM lorsque les
 * ViewModels ont des dépendances dans leur constructeur.
 */
class ViewModelFactory(private val repository: ProductRepository, private val param: Any? = null) : ViewModelProvider.Factory {

    /**
     * Crée une instance du ViewModel demandé.
     * @param modelClass La classe du ViewModel à créer.
     * @return Une instance du ViewModel.
     * @throws IllegalArgumentException si la classe du ViewModel n'est pas reconnue.
     */
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            // Si la classe demandée est CategoryViewModel...
            modelClass.isAssignableFrom(CategoryViewModel::class.java) -> {
                CategoryViewModel(repository) as T
            }
            // Si la classe demandée est ProductListViewModel...
            modelClass.isAssignableFrom(ProductListViewModel::class.java) -> {
                // On s'assure que le paramètre est bien une chaîne (le nom de la catégorie)
                requireNotNull(param as? String) { "Category name parameter is missing for ProductListViewModel" }
                ProductListViewModel(repository, param) as T
            }
            // Si la classe demandée est ProductDetailViewModel...
            modelClass.isAssignableFrom(ProductDetailViewModel::class.java) -> {
                // On s'assure que le paramètre est bien un entier (l'ID du produit)
                requireNotNull(param as? Int) { "Product ID parameter is missing for ProductDetailViewModel" }
                ProductDetailViewModel(repository, param) as T
            }
            // Sinon, on lève une exception
            else -> throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
        }
    }
}
