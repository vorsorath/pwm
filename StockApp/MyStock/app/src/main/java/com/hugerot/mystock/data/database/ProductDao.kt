package com.hugerot.mystock.data.database

import androidx.room.*
import kotlinx.coroutines.flow.Flow

/**
 * DAO (Data Access Object) pour les produits.
 * Définit les opérations possibles sur la table "products".
 * Utilise Flow pour que l'UI se mette à jour automatiquement en cas de changement.
 */
@Dao
interface ProductDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProduct(product: Product)

    @Update
    suspend fun updateProduct(product: Product)

    @Delete
    suspend fun deleteProduct(product: Product)

    @Query("SELECT * FROM product WHERE id = :productId")
    fun getProductById(productId: Int): Flow<Product?>

    @Query("SELECT * FROM product ORDER BY category, name ASC")
    fun getAllProducts(): Flow<List<Product>>

    @Query("SELECT * FROM product WHERE category = :categoryName ORDER BY name ASC")
    fun getProductsByCategory(categoryName: String): Flow<List<Product>>

    @Query("SELECT DISTINCT category FROM product ORDER BY category ASC")
    fun getAllCategories(): Flow<List<String>>

    // Retirer X unités sans passer en négatif
    @Query("UPDATE product SET quantity = MAX(quantity - :count, 0) WHERE id = :productId")
    suspend fun decrementStock(productId: Int, count: Int)
}