package com.example.canastaapp.core.domain.navigation

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.canastaapp.auth.presentation.AuthScreen
import com.example.canastaapp.auth.presentation.AuthViewModel
import com.example.canastaapp.catalog.presentation.CatalogosScreen
import com.example.canastaapp.catalog.presentation.CatalogosViewModel
import com.example.canastaapp.community.presentation.CommunityScreen
import com.example.canastaapp.community.presentation.CommunityViewModel
import com.example.canastaapp.core.presentation.NavHostViewModel
import com.example.canastaapp.delivery.presentation.DeliveryScreen
import com.example.canastaapp.delivery.presentation.DeliveryViewModel
import com.example.canastaapp.home.presentation.HomeScreen
import com.example.canastaapp.home.presentation.defaultHomeItems
import com.example.canastaapp.home.presentation.homeActionsList
import com.example.canastaapp.producer.presentation.ProducerScreen
import com.example.canastaapp.producer.presentation.ProducerViewModel
import com.example.canastaapp.product.presentation.ProductScreen
import com.example.canastaapp.product.presentation.ProductViewModel
import com.example.canastaapp.quedan.presentation.QuedanViewModel
import com.example.canastaapp.quedan.presentation.create.QuedanCreateScreen
import com.example.canastaapp.quedan.presentation.list.ListQuedanScreen
import com.example.canastaapp.settings.presentation.SettingScreen
import com.example.canastaapp.unit_of_measure.presentation.UOFScreen
import com.example.canastaapp.unit_of_measure.presentation.UnitOfMeasureViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun NavHost(
    navHostViewModel: NavHostViewModel = koinViewModel(),
    finish: () -> Unit
) {
    val authViewModel = koinViewModel<AuthViewModel>()
    val quedanViewModel = koinViewModel<QuedanViewModel>()
    val catalogosViewModel = koinViewModel<CatalogosViewModel>()
    val state by navHostViewModel.state.collectAsState()
    val isLoading = state.isLoading
    val isLoggedIn by navHostViewModel.isLoggedIn.collectAsState()
    val authData by navHostViewModel.authData.collectAsState()
    val getToken by navHostViewModel.getToken.collectAsState()
    val context = LocalContext.current
    val navController = rememberNavController()
    val actions = homeActionsList(
        navController,
        onLogout = {
            Toast.makeText(context, "Cerrando sesión", Toast.LENGTH_SHORT).show()
            authViewModel.signOut()
        },
        finish
    )
    val homeItems = defaultHomeItems(actions) { isLoggedIn }
    // Catalogos
    val productViewModel = koinViewModel<ProductViewModel>()
    val unitOfMeasureViewModel = koinViewModel<UnitOfMeasureViewModel>()
    val producerViewModel = koinViewModel<ProducerViewModel>()
    val communityViewModel = koinViewModel<CommunityViewModel>()
    val deliveryViewModel = koinViewModel<DeliveryViewModel>()
    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) { innerPadding ->
        when (isLoading) {
            true -> {
                Box(
                    modifier = Modifier
                        .background(Color.White)
                        .fillMaxSize()
                        .consumeWindowInsets(innerPadding)
                ) {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
            }

            false -> {
                NavHost(
                    navController = navController,
                    startDestination = AppRoutes.HOME,
                    modifier = Modifier
                        .background(Color.White)
                        .consumeWindowInsets(innerPadding)
                        .fillMaxSize()
                ) {
                    composable(AppRoutes.HOME) { backStackEntry ->
                        HomeScreen(
                            modifier = Modifier
                                .background(Color.White)
                                .padding(innerPadding)
                                .fillMaxSize(),
                            items = homeItems,
                            authViewModel = authViewModel,
                            authData = authData
                        )
                    }
                    composable(AppRoutes.AUTH) { backStackEntry ->
                        AuthScreen(
                            modifier = Modifier
                                .background(Color.White)
                                .padding(innerPadding)
                                .fillMaxSize(),
                            authViewModel = authViewModel,
                            onAuthSuccess = {
                                navController.navigate(AppRoutes.HOME) {
                                    popUpTo(AppRoutes.AUTH) {
                                        inclusive = true
                                    }
                                }
                            },
                            onGuestAccess = {
                                navController.navigate(AppRoutes.HOME) {
                                    popUpTo(AppRoutes.AUTH) {
                                        inclusive = true
                                    }
                                }
                            }
                        )
                    }
                    composable(AppRoutes.CREATE) { backStackEntry ->
                        QuedanCreateScreen(
                            modifier = Modifier
                                .background(Color.White)
                                .padding(innerPadding)
                                .fillMaxSize(),
                            viewModel = quedanViewModel,
                            onBack = {
                                navController.navigate(AppRoutes.HOME) {
                                    popUpTo(AppRoutes.CREATE) {
                                        inclusive = true
                                    }
                                }
                            },
                            onSaved = {
                                navController.navigate(AppRoutes.LIST) {
                                    popUpTo(AppRoutes.CREATE) {
                                        inclusive = true
                                    }
                                }
                            }
                        )
                    }
                    composable(AppRoutes.LIST) { backStackEntry ->
                        ListQuedanScreen(
                            modifier = Modifier
                                .background(Color.White)
                                .padding(innerPadding)
                                .fillMaxSize(),
                            viewModel = quedanViewModel,
                            onItemClick = {},
                            token = getToken,
                            onBack ={
                                navController.navigate(AppRoutes.HOME){
                                    popUpTo(AppRoutes.LIST) {
                                        inclusive = true
                                    }
                                }
                            },
                            goToCreateQuedan = {
                                navController.navigate(AppRoutes.CREATE){
                                    popUpTo(AppRoutes.LIST) {
                                        inclusive = true
                                    }
                                }
                            },
                            onEditQuedan = { quedanId ->
                                navController.navigate(AppRoutes.EDIT.replace("{quedanId}", quedanId.toString()))
                            }
                        )
                    }
                    composable(AppRoutes.EDIT) { backStackEntry ->
                        val quedanId = backStackEntry.arguments?.getString("quedanId")?.toLongOrNull()
                        QuedanCreateScreen(
                            modifier = Modifier
                                .background(Color.White)
                                .padding(innerPadding)
                                .fillMaxSize(),
                            viewModel = quedanViewModel,
                            onBack = {
                                navController.navigate(AppRoutes.LIST) {
                                    popUpTo(AppRoutes.EDIT) {
                                        inclusive = true
                                    }
                                }
                            },
                            onSaved = {
                                navController.navigate(AppRoutes.LIST) {
                                    popUpTo(AppRoutes.EDIT) {
                                        inclusive = true
                                    }
                                }
                            },
                            quedanId = quedanId
                        )
                    }
                    composable(AppRoutes.CATALOG) { backStackEntry ->
                        CatalogosScreen(
                            modifier = Modifier
                                .background(Color.White)
                                .padding(innerPadding)
                                .fillMaxSize(),
                            viewModel = catalogosViewModel,
                            navController = navController,
                            token = getToken,
                            onBack = {
                                navController.navigate(AppRoutes.HOME) {
                                    popUpTo(AppRoutes.CATALOG) {
                                        inclusive = true
                                    }
                                }
                            }
                        )
                    }
                    composable(AppRoutes.SETTINGS) {
                        SettingScreen(
                            modifier = Modifier
                                .background(Color.White)
                                .padding(innerPadding)
                                .fillMaxSize(),
                            onBack = {
                                navController.navigate(AppRoutes.HOME) {
                                    popUpTo(AppRoutes.SETTINGS) {
                                        inclusive = true
                                    }
                                }
                            },
                            onSaveSettings = { database, ip, port ->
                            
                                Toast.makeText(
                                    context,
                                    "Guardando conexión",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        )
                    }

                    composable(AppRoutes.PRODUCT) {
                        ProductScreen(
                            modifier = Modifier
                                .background(Color.White)
                                .padding(innerPadding)
                                .fillMaxSize(),
                            viewModel = productViewModel,
                            onItemClick = {},
                            token = getToken,
                            onBack = {
                                navController.navigate(AppRoutes.CATALOG){
                                    popUpTo(AppRoutes.PRODUCT) {
                                        inclusive = true
                                    }
                                }
                            }
                        )
                    }

                    composable(AppRoutes.PRODUCTORS) {
                        ProducerScreen(
                            modifier = Modifier
                                .background(Color.White)
                                .padding(innerPadding)
                                .fillMaxSize(),
                            viewModel = producerViewModel,
                            onItemClick = {},
                            token = getToken,
                            onBack = {
                                navController.navigate(AppRoutes.CATALOG){
                                    popUpTo(AppRoutes.PRODUCTORS) {
                                        inclusive = true
                                    }
                                }
                            }
                        )
                    }
                    composable(AppRoutes.COMUNITY) {
                        CommunityScreen(
                            modifier = Modifier
                                .background(Color.White)
                                .padding(innerPadding)
                                .fillMaxSize(),
                            viewModel = communityViewModel,
                            onItemClick = {},
                            token = getToken,
                            onBack = {
                                navController.navigate(AppRoutes.CATALOG){
                                    popUpTo(AppRoutes.COMUNITY) {
                                        inclusive = true
                                    }
                                }
                            }
                        )
                    }
                    composable(AppRoutes.DELIVERY) {
                        DeliveryScreen(
                            modifier = Modifier
                                .background(Color.White)
                                .padding(innerPadding)
                                .fillMaxSize(),
                            viewModel = deliveryViewModel,
                            onItemClick = {},
                            token = getToken,
                            onBack = {
                                navController.navigate(AppRoutes.CATALOG){
                                    popUpTo(AppRoutes.DELIVERY) {
                                        inclusive = true
                                    }
                                }
                            }
                        )
                    }
                    composable(AppRoutes.UNIT_OF_MEASURE) {
                        UOFScreen(
                            modifier = Modifier
                                .background(Color.White)
                                .padding(innerPadding)
                                .fillMaxSize(),
                            viewModel = unitOfMeasureViewModel,
                            onItemClick = {},
                            token = getToken,
                            onBack = {
                                navController.navigate(AppRoutes.CATALOG){
                                    popUpTo(AppRoutes.UNIT_OF_MEASURE) {
                                        inclusive = true
                                    }
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}