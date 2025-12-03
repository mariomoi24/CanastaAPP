package com.example.canastaapp

import androidx.room.Room
import com.example.canastaapp.auth.data.database.AuthDao
import com.example.canastaapp.auth.domain.AuthDataSource
import com.example.canastaapp.auth.domain.AuthRepository
import com.example.canastaapp.auth.domain.AuthRepositoryImpl
import com.example.canastaapp.auth.domain.RemoteAuthDataSource
import com.example.canastaapp.auth.presentation.AuthViewModel
import com.example.canastaapp.catalog.presentation.CatalogosViewModel
import com.example.canastaapp.community.data.database.CommunityDao
import com.example.canastaapp.community.domain.CommunityDataSource
import com.example.canastaapp.community.domain.CommunityRepository
import com.example.canastaapp.community.domain.CommunityRepositoryImpl
import com.example.canastaapp.community.domain.RemoteCommunityDataSource
import com.example.canastaapp.community.presentation.CommunityViewModel
import com.example.canastaapp.core.data.database.AppDatabase
import com.example.canastaapp.core.data.network.HttpClientFactory
import com.example.canastaapp.core.data.network.UrlProvider
import com.example.canastaapp.core.presentation.NavHostViewModel
import com.example.canastaapp.delivery.data.database.DeliveryDao
import com.example.canastaapp.delivery.domain.DeliveryDataSource
import com.example.canastaapp.delivery.domain.DeliveryRepository
import com.example.canastaapp.delivery.domain.DeliveryRepositoryImpl
import com.example.canastaapp.delivery.domain.RemoteDeliveryDataSource
import com.example.canastaapp.delivery.presentation.DeliveryViewModel
import com.example.canastaapp.producer.data.database.ProducerDao
import com.example.canastaapp.producer.domain.ProducerDataSource
import com.example.canastaapp.producer.domain.ProducerRepository
import com.example.canastaapp.producer.domain.ProducerRepositoryImpl
import com.example.canastaapp.producer.domain.RemoteProducerDataSource
import com.example.canastaapp.producer.presentation.ProducerViewModel
import com.example.canastaapp.product.data.database.ProductDao
import com.example.canastaapp.product.domain.ProductDataSource
import com.example.canastaapp.product.domain.ProductRepository
import com.example.canastaapp.product.domain.ProductRepositoryImpl
import com.example.canastaapp.product.domain.RemoteProductDataSource
import com.example.canastaapp.product.presentation.ProductViewModel
import com.example.canastaapp.quedan.data.database.QuedanDao
import com.example.canastaapp.quedan.data.database.QuedanLineDao
import com.example.canastaapp.quedan.domain.QuedanDataSource
import com.example.canastaapp.quedan.domain.QuedanLineDataSource
import com.example.canastaapp.quedan.domain.QuedanLineRepository
import com.example.canastaapp.quedan.domain.QuedanLineRepositoryImpl
import com.example.canastaapp.quedan.domain.QuedanRepository
import com.example.canastaapp.quedan.domain.QuedanRepositoryImpl
import com.example.canastaapp.quedan.domain.RemoteQuedanDataSource
import com.example.canastaapp.quedan.domain.RemoteQuedanLineDataSource
import com.example.canastaapp.quedan.presentation.QuedanViewModel
import com.example.canastaapp.unit_of_measure.data.database.UnitOfMeasureDao
import com.example.canastaapp.unit_of_measure.domain.RemoteUnitOfMeasureDataSource
import com.example.canastaapp.unit_of_measure.domain.UnitOfMeasureDataSource
import com.example.canastaapp.unit_of_measure.domain.UnitOfMeasureRepository
import com.example.canastaapp.unit_of_measure.domain.UnitOfMeasureRepositoryImpl
import com.example.canastaapp.unit_of_measure.presentation.UnitOfMeasureViewModel
import com.example.canastaapp.settings.data.database.SettingsDao
import com.example.canastaapp.settings.domain.SettingsDataSource
import com.example.canastaapp.settings.domain.SettingsRepository
import com.example.canastaapp.settings.domain.SettingsRepositoryImpl
import com.example.canastaapp.settings.domain.RemoteSettingsDataSource
import com.example.canastaapp.settings.presentation.SettingsViewModel
import io.ktor.client.engine.cio.CIO
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module


object KoinAppModule {

    val dataModule = module {
        single {
            Room.databaseBuilder(
                androidContext(),
                AppDatabase::class.java,
                "CanastaApp"
            )
            .fallbackToDestructiveMigration()
            .build()
        }

        single<AuthDao> { get<AppDatabase>().authDao() }
        single<CommunityDao> { get<AppDatabase>().communityDao() }
        single<DeliveryDao> { get<AppDatabase>().deliveryDao() }
        single<ProducerDao> { get<AppDatabase>().producerDao() }
        single<ProductDao> { get<AppDatabase>().productDao() }
        single<UnitOfMeasureDao> { get<AppDatabase>().unitOfMeasureDao() }
        single<QuedanDao> { get<AppDatabase>().quedanDao() }
        single<QuedanLineDao> { get<AppDatabase>().quedanLineDao() }
        single<SettingsDao> { get<AppDatabase>().settingsDao() }

        singleOf(::AuthRepositoryImpl).bind<AuthRepository>()
        singleOf(::QuedanRepositoryImpl).bind<QuedanRepository>()
        singleOf(::ProductRepositoryImpl).bind<ProductRepository>()
        singleOf(::UnitOfMeasureRepositoryImpl).bind<UnitOfMeasureRepository>()
        singleOf(::ProducerRepositoryImpl).bind<ProducerRepository>()
        singleOf(::CommunityRepositoryImpl).bind<CommunityRepository>()
        singleOf(::DeliveryRepositoryImpl).bind<DeliveryRepository>()
        singleOf(::SettingsRepositoryImpl).bind<SettingsRepository>()
        singleOf(::QuedanLineRepositoryImpl).bind<QuedanLineRepository>()
    }

    val netWorking = module {
        single { HttpClientFactory.create(CIO.create()) }
        singleOf(::UrlProvider)
        singleOf(::RemoteAuthDataSource).bind<AuthDataSource>()
        singleOf(::RemoteCommunityDataSource).bind<CommunityDataSource>()
        singleOf(::RemoteDeliveryDataSource).bind<DeliveryDataSource>()
        singleOf(::RemoteProducerDataSource).bind<ProducerDataSource>()
        singleOf(::RemoteProductDataSource).bind<ProductDataSource>()
        singleOf(::RemoteUnitOfMeasureDataSource).bind<UnitOfMeasureDataSource>()
        singleOf(::RemoteQuedanDataSource).bind<QuedanDataSource>()
        singleOf(::RemoteQuedanLineDataSource).bind<QuedanLineDataSource>()
        singleOf(::RemoteSettingsDataSource).bind<SettingsDataSource>()
    }

    val viewModelModule = module {
        viewModelOf(::NavHostViewModel)
        viewModelOf(::AuthViewModel)
        viewModelOf(::QuedanViewModel)
        viewModelOf(::CatalogosViewModel)
        viewModelOf(::ProductViewModel)
        viewModelOf(::UnitOfMeasureViewModel)
        viewModelOf(::ProducerViewModel)
        viewModelOf(::CommunityViewModel)
        viewModelOf(::DeliveryViewModel)
        viewModelOf(::SettingsViewModel)
    }
}