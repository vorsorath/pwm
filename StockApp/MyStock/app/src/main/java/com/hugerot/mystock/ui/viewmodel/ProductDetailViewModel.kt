package com.hugerot.mystock.ui.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.hugerot.mystock.data.database.Product
import com.hugerot.mystock.data.repository.ProductRepository
import com.hugerot.mystock.notification.NotificationHelper
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.Date

/**
 * ViewModel pour l'écran de détail, d'ajout et de modification d'un produit.
 */
class ProductDetailViewModel(
    private val repository: ProductRepository,
    private val productId: Int
) : ViewModel() {

    // StateFlow pour contenir les détails du produit actuel.
    private val _productState = MutableStateFlow<Product?>(null)
    val productState: StateFlow<Product?> = _productState.asStateFlow()

    init {
        if (productId != -1) { // -1 signifie un nouveau produit
            viewModelScope.launch {
                repository.getProductById(productId).collect { product ->
                    _productState.value = product
                }
            }
        }
    }

    fun saveProduct(name: String, category: String, quantity: String, threshold: String) {
        viewModelScope.launch {
            val quant = quantity.toIntOrNull() ?: 0
            val thresh = threshold.toIntOrNull() ?: 0

            if (productId == -1) { // Ajout
                val newProduct = Product(
                    name = name,
                    category = category,
                    quantity = quant,
                    minimumThreshold = thresh,
                    addDate = Date()
                )
                repository.addProduct(newProduct)
            } else { // Modification
                _productState.value?.let { currentProduct ->
                    val updatedProduct = currentProduct.copy(
                        name = name,
                        category = category,
                        quantity = quant,
                        minimumThreshold = thresh
                    )
                    repository.updateProduct(updatedProduct)
                }
            }
        }
    }

    fun deleteProduct() {
        viewModelScope.launch {
            _productState.value?.let {
                repository.deleteProduct(it)
            }
        }
    }

    fun updateQuantity(amount: Int, context: Context) {
        viewModelScope.launch {
            _productState.value?.let { product ->
                val newQuantity = product.quantity + amount
                if (newQuantity >= 0) {
                    val updatedProduct = product.copy(quantity = newQuantity)
                    repository.updateProduct(updatedProduct)

                    // Vérification du seuil et envoi de la notification
                    checkThresholdAndNotify(updatedProduct, context)
                }
            }
        }
    }

    private fun checkThresholdAndNotify(product: Product, context: Context) {
        val notificationHelper = NotificationHelper(context)
        if (product.quantity == 0) {
            notificationHelper.sendNotification(
                "Stock épuisé !",
                "Le produit '${product.name}' est en rupture de stock."
            )
        } else if (product.quantity <= product.minimumThreshold) {
            notificationHelper.sendNotification(
                "Alerte de stock faible",
                "La quantité de '${product.name}' (${product.quantity}) est sous le seuil minimum (${product.minimumThreshold})."
            )
        }
    }
}
