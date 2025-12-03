package com.example.canastaapp.core.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.canastaapp.auth.data.database.AuthDao
import com.example.canastaapp.auth.data.database.AuthEntity
import com.example.canastaapp.community.data.database.CommunityDao
import com.example.canastaapp.community.data.database.CommunityEntity
import com.example.canastaapp.delivery.data.database.DeliveryDao
import com.example.canastaapp.delivery.data.database.DeliveryEntity
import com.example.canastaapp.producer.data.database.ProducerDao
import com.example.canastaapp.producer.data.database.ProducerEntity
import com.example.canastaapp.product.data.database.ProductDao
import com.example.canastaapp.product.data.database.ProductEntity
import com.example.canastaapp.quedan.data.database.QuedanDao
import com.example.canastaapp.quedan.data.database.QuedanEntity
import com.example.canastaapp.quedan.data.database.QuedanLineDao
import com.example.canastaapp.quedan.data.database.QuedanLineEntity
import com.example.canastaapp.unit_of_measure.data.database.UnitOfMeasureDao
import com.example.canastaapp.unit_of_measure.data.database.UnitOfMeasureEntity
import com.example.canastaapp.settings.data.database.SettingsDao
import com.example.canastaapp.settings.data.database.SettingsEntity

@Database(
    entities = [
        AuthEntity::class,
        CommunityEntity::class,
        DeliveryEntity::class,
        ProducerEntity::class,
        ProductEntity::class,
        UnitOfMeasureEntity::class,
        QuedanEntity::class,
        QuedanLineEntity::class,
        SettingsEntity::class,
    ],
    version = 6
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun authDao(): AuthDao
    abstract fun communityDao(): CommunityDao
    abstract fun deliveryDao(): DeliveryDao
    abstract fun producerDao(): ProducerDao
    abstract fun productDao(): ProductDao
    abstract fun unitOfMeasureDao(): UnitOfMeasureDao
    abstract fun quedanDao(): QuedanDao
    abstract fun quedanLineDao(): QuedanLineDao
    abstract fun settingsDao(): SettingsDao
}