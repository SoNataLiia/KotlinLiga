⚽ Mega Super League 2
Aplicación Android desarrollada en Kotlin para el módulo Programación Multimedia y Dispositivos Móviles (PMDM) — DAM2.

Funcionalidades

Login y Registro con Firebase Authentication
Lista de ligas de fútbol cargada desde JSON local
Lista de equipos por liga cargada desde la API de TheSportsDB
Marcar equipos como favoritos y verlos en una pantalla dedicada
Menú en el Toolbar: Inicio / Favoritos / Salir
Imágenes cargadas con Glide
Favoritos almacenados en Firebase Realtime Database


Pantallas
PantallaDescripciónLoginInicio de sesión con email y contraseñaRegistroCreación de nueva cuenta en FirebasePrincipalLista de ligas con nombre e iconoLigaLista de equipos de la liga seleccionadaFavoritosEquipos marcados como favoritos por el usuario

Tecnologías utilizadas

Kotlin
Android Navigation Component
Firebase Authentication
Firebase Realtime Database
Glide 4.16.0
RecyclerView
TheSportsDB API (conexiones de red)


Estructura del proyecto
app/src/main/
├── java/com/example/mega_super_league2/
│   ├── Models.kt
│   ├── MainActivity.kt
│   ├── LoginFragment.kt
│   ├── RegisterFragment.kt
│   ├── MainFragment.kt
│   ├── LigaFragment.kt
│   ├── FavoritosFragment.kt
│   ├── LigaAdapter.kt
│   ├── EquipoAdapter.kt
│   ├── LigasHelper.kt
│   └── NetworkHelper.kt
└── res/
    ├── layout/
    ├── navigation/nav_graph.xml
    ├── menu/menu_main.xml
    └── raw/ligas.json

API utilizada
TheSportsDB — API gratuita para datos deportivos.

Equipos por liga: https://www.thesportsdb.com/api/v1/json/123/search_all_teams.php?id={ligaId}
Badge de liga: https://www.thesportsdb.com/api/v1/json/123/search_all_seasons.php?id={ligaId}&badge=1


Configuración Firebase

Crear proyecto en Firebase Console
Añadir app Android con el package com.example.mega_super_league2
Descargar google-services.json y colocarlo en /app
Activar Authentication (Email/Password)
Activar Realtime Database
