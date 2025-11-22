package com.example.proyecto2_u4.data

import com.example.proyecto2_u4.R

data class Tienda(
    val nombre: String,
    val calle: String,
    val productoPrincipal: String,
    val latitud: Double,
    val longitud: Double,
    val descripcion: String,
    val oferta: Boolean,
    val foto: Int // Recurso drawable
)

// Datos de ejemplo: tiendas en Cádiz
val tiendasCadiz = listOf(
    Tienda(
        nombre = "Mercado Central",
        calle = "Plaza de la Libertad",
        productoPrincipal = "Pescado fresco",
        latitud = 36.5270,
        longitud = -6.2885,
        descripcion = "El mercado más tradicional de Cádiz con los mejores productos del mar. Más de 100 años de historia.",
        oferta = true,
        foto = R.drawable.tienda1
    ),
    Tienda(
        nombre = "Ultramarinos El Puerto",
        calle = "Calle Ancha, 15",
        productoPrincipal = "Vinos y licores",
        latitud = 36.5290,
        longitud = -6.2920,
        descripcion = "Especialistas en vinos de Jerez y productos gourmet desde 1920.",
        oferta = false,
        foto = R.drawable.tienda2
    ),
    Tienda(
        nombre = "Panadería La Tahona",
        calle = "Calle Sacramento, 8",
        productoPrincipal = "Pan artesanal",
        latitud = 36.5255,
        longitud = -6.2900,
        descripcion = "Pan casero horneado cada mañana. Especialidad en pan de pueblo y bollería.",
        oferta = true,
        foto = R.drawable.tienda3
    ),
    Tienda(
        nombre = "Librería Quijote",
        calle = "Plaza de San Juan de Dios, 3",
        productoPrincipal = "Libros y papelería",
        latitud = 36.5283,
        longitud = -6.2950,
        descripcion = "Amplio catálogo de libros de autores locales y material escolar.",
        oferta = false,
        foto = R.drawable.tienda4
    ),
    Tienda(
        nombre = "Frutería La Huerta",
        calle = "Calle Columela, 22",
        productoPrincipal = "Frutas y verduras",
        latitud = 36.5260,
        longitud = -6.2895,
        descripcion = "Productos frescos de la huerta gaditana. Cultivo propio y ecológico.",
        oferta = true,
        foto = R.drawable.tienda5
    ),
    Tienda(
        nombre = "Joyería Andalusí",
        calle = "Calle San Francisco, 10",
        productoPrincipal = "Joyería artesanal",
        latitud = 36.5275,
        longitud = -6.2910,
        descripcion = "Joyería de diseño con técnicas tradicionales andaluzas. Piezas únicas.",
        oferta = false,
        foto = R.drawable.tienda6
    )
)