package com.example.canastaapp.core.data.network

object Endpoints {
    // Base path
    private const val BASE_PATH = "/rest"
    private const val MODELS_PATH = "$BASE_PATH/models"

    // Autenticación
    const val AUTH = "$BASE_PATH/auth"

    // Status
    const val STATUS = "/monitoring/status"

    // Catalogos
    const val PRODUCTS = "$MODELS_PATH/product.template"
    const val PRODUCERS = "$MODELS_PATH/res.partner"
    const val COMMUNITIES = "$MODELS_PATH/sv.comunidad"
    const val DELIVERIES = "$MODELS_PATH/entrega"
    const val UNITS_OF_MEASURE = "$MODELS_PATH/uom.uom"

    //Quedan
    const val QUEDAN = "$MODELS_PATH/quedan"
    const val QUEDAN_LINE = "$MODELS_PATH/quedan.line"
    const val QUEDAN_VALIDATION_NUMBER = "$MODELS_PATH/quedan?_fields=id,numero&numero_in"

    //Párametros de campos
    object Fields {
        const val BASE = "?_fields="

        // Productos
        const val PRODUCT_FIELDS = BASE + "id,name,uom_id"

        // Productores
        const val PRODUCER_FIELDS = BASE + "id,name,comunidad_id&is_productor=true"

        // Comunidades
        const val COMMUNITY_FIELDS = BASE + "id,nombre"

        // Entregas
        const val DELIVERY_FIELDS = BASE + "id,nombre"

        // Unidades de medida
        const val UOM_FIELDS = BASE + "id,name,category_id"
    }

    // Headers
    const val AUTH_HEADER = "Authorization"
    const val BEARER = "Bearer "
    const val CONTENT_TYPE_HEADER = "Content-Type"
    const val JSON_CONTENT_TYPE = "application/json"

    // Timeouts
    const val CONNECT_TIMEOUT = 30_000L // 30 segundos
    const val SOCKET_TIMEOUT = 30_000L // 30 segundos
}