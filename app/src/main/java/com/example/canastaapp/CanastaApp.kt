package com.example.canastaapp

import android.app.Application
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

/**
 * Clase Application que inicializa Koin como contenedor de dependencias.
 *
 * Esta clase arranca el contexto de Koin con el logger y el contexto Android.
 * Agregar los módulos de la aplicación en la sección indicada.
 *
 * @since 1.0.0
 * @see org.koin.core.context.startKoin
 */
class CanastaApp : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@CanastaApp)
            modules(listOf())
        }
    }
}