package com.example.canastaapp.quedan.data.database

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Entidad Room que representa un registro de "quedan" sincronizable con Odoo.
 *
 * Campos principales según la API de Odoo:
 * - id: ID asignado por Odoo (nullable hasta que se sincronice)
 * - numero: cadena de control/temporal enviada en el POST
 * - fecha: fecha en formato YYYY-MM-DD (capturada automáticamente)
 * - contacto_id: ID del productor (selector)
 * - entrega_id: ID de la ruta/entrega (selector)
 * - total: suma calculada de las líneas (decimal)
 *
 * Se utiliza un identificador local (`localId`) autogenerado como primary key
 * para soportar registros creados localmente antes de recibir el `id` de Odoo.
 *
 * @created 2025-11-05
 * @modified 2025-11-05
 *
 * @example
 * ```kotlin
 * // Crear un Quedan local antes de sincronizar con Odoo
 * val quedan = QuedanEntity(
 *     numero = "TMP-20251105-001",
 *     fecha = "2025-11-05",
 *     contactoId = 42L,
 *     entregaId = 7L,
 *     total = 1234.56
 * )
 *
 * // Después de sincronizar con Odoo se puede recibir el `id` en la respuesta
 * val synced = quedan.copy(id = 1001L)
 * ```
 */
@Entity(tableName = "quedan")

data class QuedanEntity(
    /**
     * Identificador local autogenerado por Room. No corresponde al ID en Odoo.
     */
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "local_id")
    val localId: Long = 0L,

    /**
     * ID asignado por Odoo. Nullable hasta que la sincronización (POST) devuelva el valor.
     */
    @ColumnInfo(name = "id")
    val id: Long? = null,

    /**
     * Número de control interno o temporal. Se envía en el POST a /rest/models/quedan
     */
    @ColumnInfo(name = "numero")
    val numero: String,

    /**
     * Fecha en formato YYYY-MM-DD (capturada automáticamente). Se envía en el POST.
     */
    @ColumnInfo(name = "fecha")
    val fecha: String,

    /**
     * ID del productor (contacto). Se envía en el POST.
     */
    @ColumnInfo(name = "contacto_id")
    val contactoId: Long,

    /**
     * ID de la ruta/entrega. Se envía en el POST.
     */
    @ColumnInfo(name = "entrega_id")
    val entregaId: Long,

    /**
     * Total calculado (decimal). Puede obtenerse en la respuesta GET.
     */
    @ColumnInfo(name = "total")
    val total: Double
)
