package com.hugerot.mystock.data.repository

import com.hugerot.mystock.data.database.Product
import com.hugerot.mystock.data.database.ProductDao
import kotlinx.coroutines.flow.Flow

/**
 * Repository pour gérer les données des produits.
 * Il abstrait la source de données (ici, Room) du reste de l'application.
 * Les ViewModels utiliseront ce repository pour interagir avec les données.
 */
class ProductRepository(private val productDao: ProductDao) {

    fun getAllCategories(): Flow<List<String>> = productDao.getAllCategories()

    fun getProductsByCategory(category: String): Flow<List<Product>> = productDao.getProductsByCategory(category)

    fun getProductById(productId: Int): Flow<Product?> = productDao.getProductById(productId)

    suspend fun addProduct(product: Product) {
        productDao.insertProduct(product)
    }

    suspend fun updateProduct(product: Product) {
        productDao.updateProduct(product)
    }

    suspend fun deleteProduct(product: Product) {
        productDao.deleteProduct(product)
    }
}
