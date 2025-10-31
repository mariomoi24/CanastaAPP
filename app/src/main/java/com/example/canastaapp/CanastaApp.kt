package com.example.canastaapp

import android.app.Application
import com.example.canastaapp.KoinAppModule.database
import com.example.canastaapp.KoinAppModule.viewModels
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

/**
 * Clase Application que inicializa Koin como contenedor de dependencias.
 *
 * Esta clase arranca el contexto de Koin con el logger y el contexto Android.
 * Agregar los módulos de la aplicación en la sección indicada.
 *
 * @created 2025-10-27
 * @modified 2025-10-27
 * @see org.koin.core.context.startKoin
 */
class CanastaApp : Application() {
    /**
     * Inicializa la aplicación y configura el contenedor de dependencias.
     *
     * Método llamado automáticamente por el sistema Android al crear la aplicación.
     * Configura Koin con el contexto Android y registra los módulos necesarios.
     */
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@CanastaApp)
            modules(
                database,
                viewModels
            )
        }
    }
}