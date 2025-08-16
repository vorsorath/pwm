package com.hugerot.mystock.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.hugerot.mystock.data.database.AppDatabase
import com.hugerot.mystock.data.repository.ProductRepository
import com.hugerot.mystock.ui.screens.CategoryListScreen
import com.hugerot.mystock.ui.screens.ProductDetailScreen
import com.hugerot.mystock.ui.screens.ProductListScreen
import com.hugerot.mystock.ui.viewmodel.ViewModelFactory

/**
 * Gère la navigation de l'application.
 * C'est ici qu'on définit les différentes "routes" (écrans) et
 * qu'on passe les arguments nécessaires (ex: nom de la catégorie).
 */
@Composable
fun AppNavigation(navController: NavHostController) {
    // Initialisation du repository (qui sera passé aux ViewModels via la Factory)
    val context = LocalContext.current
    val productDao = AppDatabase.getDatabase(context).productDao()
    val repository = ProductRepository(productDao)

    NavHost(navController = navController, startDestination = "categories") {
        // Écran 1: Liste des catégories
        composable("categories") {
            val viewModel: com.hugerot.mystock.ui.viewmodel.CategoryViewModel = viewModel(
                factory = ViewModelFactory(repository)
            )
            CategoryListScreen(
                viewModel = viewModel,
                onCategoryClick = { categoryName ->
                    navController.navigate("products/$categoryName")
                }
            )
        }

        // Écran 2: Liste des produits d'une catégorie
        composable(
            route = "products/{categoryName}",
            arguments = listOf(navArgument("categoryName") { type = NavType.StringType })
        ) { backStackEntry ->
            val categoryName = backStackEntry.arguments?.getString("categoryName") ?: ""
            val viewModel: com.hugerot.mystock.ui.viewmodel.ProductListViewModel = viewModel(
                factory = ViewModelFactory(repository, categoryName)
            )
            ProductListScreen(
                categoryName = categoryName,
                viewModel = viewModel,
                onProductClick = { productId ->
                    navController.navigate("productDetail/$productId")
                },
                onAddProductClick = {
                    // On passe -1 pour signifier un nouveau produit
                    navController.navigate("productDetail/-1?category=$categoryName")
                },
                onBack = { navController.popBackStack() }
            )
        }

        // Écran 3: Détail / Ajout / Modification d'un produit
        composable(
            route = "productDetail/{productId}?category={category}",
            arguments = listOf(
                navArgument("productId") { type = NavType.IntType },
                navArgument("category") { type = NavType.StringType; nullable = true }
            )
        ) { backStackEntry ->
            val productId = backStackEntry.arguments?.getInt("productId") ?: -1
            val category = backStackEntry.arguments?.getString("category")
            val viewModel: com.hugerot.mystock.ui.viewmodel.ProductDetailViewModel = viewModel(
                factory = ViewModelFactory(repository, productId)
            )
            ProductDetailScreen(
                viewModel = viewModel,
                preselectedCategory = category,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
