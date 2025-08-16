package com.hugerot.mystock.data.database

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

/**
 * Entité représentant un produit dans la base de données.
 * Chaque instance de cette classe correspond à une ligne dans la table "products".
 */
@Entity(tableName = "product")
data class Product(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val category: String,
    var quantity: Int,
    val minimumThreshold: Int,
    val addDate: Date
)