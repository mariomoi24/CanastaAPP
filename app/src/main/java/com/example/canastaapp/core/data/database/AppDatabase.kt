package com.example.canastaapp.core.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.canastaapp.auth.data.AuthDao
import com.example.canastaapp.auth.data.AuthEntity
import com.example.canastaapp.community.data.CommunityDao
import com.example.canastaapp.community.data.CommunityEntity
import com.example.canastaapp.delivery.data.DeliveryDao
import com.example.canastaapp.delivery.data.DeliveryEntity
import com.example.canastaapp.producer.data.ProducerDao
import com.example.canastaapp.producer.data.ProducerEntity
import com.example.canastaapp.product.data.ProductDao
import com.example.canastaapp.product.data.ProductEntity
import com.example.canastaapp.quedan.data.QuedanDao
import com.example.canastaapp.quedan.data.QuedanEntity
import com.example.canastaapp.unit_of_measure.data.UnitOfMeasureDao
import com.example.canastaapp.unit_of_measure.data.UnitOfMeasureEntity

/**
 * Base de datos Room que agrupa todas las entidades y DAOs de la aplicación.
 *
 * Contiene los DAOs para Auth, Community, Delivery, Producer, Product y UnitOfMeasure.
 *
 * @created 2025-10-27
 * @modified 2025-10-31
 */
@Database(
    entities = [
        AuthEntity::class,
        CommunityEntity::class,
        DeliveryEntity::class,
        ProducerEntity::class,
        ProductEntity::class,
        UnitOfMeasureEntity::class,
        QuedanEntity::class,
    ],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {
    // DAOs
    abstract fun authDao(): AuthDao
    abstract fun communityDao(): CommunityDao
    abstract fun deliveryDao(): DeliveryDao
    abstract fun producerDao(): ProducerDao
    abstract fun productDao(): ProductDao
    abstract fun unitOfMeasureDao(): UnitOfMeasureDao
    abstract fun quedanDao(): QuedanDao
}