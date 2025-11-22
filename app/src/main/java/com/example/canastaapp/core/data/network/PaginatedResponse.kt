package com.example.canastaapp.core.data.network

/**
* Contenedor común para respuestas paginadas de cualquier tipo de contenido.
* @author Diego Rubi
* @created 2025-11-22
* @modified 2025-11-22
*/
data class PaginatedResponse<T>(
    val content: List<T>,
    val totalElements: Int,
    val totalPages: Int,
    val last: Boolean,
    val first: Boolean,
    val numberOfElements: Int,
    val size: Int,
    val number: Int,
    val sort: String,
    val empty: Boolean
) {
    init {
        require(totalElements >= 0) { "totalElements no puede ser negativo" }
        require(totalPages >= 0) { "totalPages no puede ser negativo" }
        require(number >= 0) { "number no puede ser negativo" }
        require(size >= 0) { "size no puede ser negativo" }
        require(numberOfElements >= 0) { "numberOfElements no puede ser negativo" }
    }

    /**
    * Descripción detallada de la respuesta paginada genérica.
    * @param content Lista de entidades devueltas por la API.
    * @param totalElements Cantidad total de elementos disponibles.
    * @param totalPages Cantidad de páginas disponibles.
    * @param last Indica si es la última página.
    * @param first Indica si es la primera página.
    * @param numberOfElements Número de elementos en esta página.
    * @param size Tamaño declarado de página.
    * @param number Índice de la página actual.
    * @param sort Criterio de orden aplicado.
    * @param empty Indica si la página está vacía.
    * @return Instancia válida de PaginatedResponse.
    * @sample PaginatedResponse.sample()
    * @throws IllegalArgumentException Si alguno de los contadores es menor que cero.
    */
    fun describe(): PaginatedResponse<T> = this

    companion object {
        fun sample(): PaginatedResponse<SampleContent> = PaginatedResponse(
            content = listOf(SampleContent(1, "tomate")),
            totalElements = 4,
            totalPages = 1,
            last = true,
            first = true,
            numberOfElements = 4,
            size = 80,
            number = 1,
            sort = "id desc",
            empty = false
        )

        data class SampleContent(val id: Int, val name: String)
    }
}

