# Sismos Chile — Monitoreo Sísmico en tiempo real

![Kotlin](https://img.shields.io/badge/Kotlin-2.0.21-7F52FF?logo=kotlin&logoColor=white)
![Android](https://img.shields.io/badge/Android-8.0%2B%20(API%2026)-3DDC84?logo=android&logoColor=white)
![Arquitectura](https://img.shields.io/badge/Arquitectura-MVVM-blue)
![Licencia](https://img.shields.io/badge/Licencia-MIT-green)

Aplicación Android nativa en **Kotlin** que muestra los últimos sismos registrados en Chile en
tiempo real, consumiendo la API REST con datos oficiales del
**Centro Sismológico Nacional de la Universidad de Chile (CSN)**.

> **¿No tienes Android?** Puedes probar la **demo web** con exactamente la misma
> funcionalidad en mi portafolio: sección *Proyectos → Sismos Chile → Ver demo web*.

---

## Características

- **Lista de los últimos sismos** con magnitud, referencia geográfica, fecha local y profundidad.
- **Indicador de color según magnitud**: verde (leve, < 4.0), amarillo (moderado, 4.0–4.9),
  naranjo (fuerte, 5.0–5.9) y rojo (muy fuerte, ≥ 6.0).
- **Filtros por magnitud** con chips de Material 3 (Todos / M ≥ 4.0 / M ≥ 5.0 / M ≥ 6.0).
- **Pantalla de detalle** con coordenadas, unidad de medida, categoría del evento y el
  **mapa oficial del CSN** cargado desde sismologia.cl.
- Acceso directo al **informe oficial** de cada sismo en sismologia.cl.
- **Pull-to-refresh** para actualizar la lista.
- **Manejo de estados**: carga, error de red con reintento y lista vacía.
- Tema oscuro con la misma identidad visual de mi portafolio.

## Stack técnico

| Capa | Tecnología |
|---|---|
| Lenguaje | Kotlin 2.0.21 |
| Arquitectura | MVVM (ViewModel + StateFlow + Repository) |
| Red | Retrofit 2.11 + OkHttp 4.12 + Gson |
| Concurrencia | Corrutinas de Kotlin |
| UI | Material 3, ViewBinding, RecyclerView (ListAdapter + DiffUtil), SwipeRefreshLayout |
| Imágenes | Coil 2.7 |
| Build | Gradle 8.11.1 (Kotlin DSL) + AGP 8.10.1 · compileSdk/targetSdk 36 |

## Arquitectura

```
app/src/main/java/cl/mpizarro/sismos/
├── data/
│   ├── api/          → SismosApi (Retrofit) + RetrofitClient
│   ├── model/        → Sismo, Magnitude, SismosResponse
│   └── repository/   → SismosRepository (única fuente de datos del ViewModel)
├── ui/
│   ├── main/         → MainActivity, SismosViewModel, SismoAdapter
│   └── detail/       → DetailActivity (detalle + mapa oficial)
└── util/             → Formato de fechas, colores por magnitud, corrección de URLs
```

El flujo de datos es unidireccional: la UI observa un `StateFlow<SismosUiState>`
(`Cargando` / `Exito` / `Error`) y el ViewModel es el único que habla con el repositorio.

## API utilizada

**[api.xor.cl/sismo/recent](https://api.xor.cl/sismo/recent)** — API REST pública y gratuita
con los últimos sismos de Chile, basada en los datos del
[Centro Sismológico Nacional](https://www.sismologia.cl) (Universidad de Chile).

```json
{
  "status_code": 0,
  "events": [
    {
      "id": "375363",
      "local_date": "2026-07-18 14:13:38",
      "latitude": -35.128,
      "longitude": -71.092,
      "depth": 97,
      "magnitude": { "value": 3.1, "measure_unit": "Mlv" },
      "geo_reference": "21 km al SE de Curicó",
      "url": "http://sismologia.cl/sismicidad/informes/2026/07/375363.html"
    }
  ]
}
```

> **Nota técnica:** la API entrega las URLs del mapa en una ruta antigua
> (`http://…/map_img/ID.jpeg`) que hoy responde 403. La app corrige la URL en
> `util/Format.kt` (usa `https` y elimina el segmento `map_img/`) para cargar el
> mapa real del informe oficial.

## Cómo compilar

### Requisitos
- Android Studio (Koala o superior) con SDK de Android 36.
- JDK 17 o superior (Android Studio ya incluye uno).

### Desde Android Studio
1. Clona el repositorio:
   ```bash
   git clone https://github.com/TU-USUARIO/APP_terremotoCL.git
   ```
2. Ábrelo en Android Studio (`File → Open`).
3. Espera la sincronización de Gradle y presiona **Run ▶**.

### Desde la terminal
```bash
./gradlew assembleDebug        # Linux/macOS
gradlew.bat assembleDebug      # Windows
```
El APK queda en `app/build/outputs/apk/debug/app-debug.apk`.

## Publicación en Google Play

La guía completa paso a paso (cuenta, firma, ficha, prueba cerrada y producción) está en
[docs/PUBLICAR_PLAY_STORE.md](docs/PUBLICAR_PLAY_STORE.md). Los assets de la ficha
(ícono 512×512 y gráfico destacado 1024×500) están listos en [docs/playstore/](docs/playstore/).

## Integración continua

El repositorio incluye un workflow de **GitHub Actions**
([.github/workflows/android.yml](.github/workflows/android.yml)) que compila el APK debug
en cada push y lo publica como artefacto descargable de la ejecución.

## Capturas

| Lista de sismos | Detalle con mapa oficial |
|---|---|
| _agrega aquí `docs/screenshots/lista.png`_ | _agrega aquí `docs/screenshots/detalle.png`_ |

> Tip: ejecuta la app en el emulador y usa el botón de captura de Android Studio;
> guarda las imágenes en `docs/screenshots/` y actualiza esta tabla.

## Licencia

Este proyecto está bajo la licencia [MIT](LICENSE).

## Autor

**Marcelo Patricio Pizarro Donaire** — Desarrollador de Software / Web · Antofagasta, Chile | Salta, Argentina
- [LinkedIn](https://www.linkedin.com/in/marcelo-patricio-pizarro-donaire-168659272/)
- marcelop.pizarro.d@gmail.com

Los datos sísmicos pertenecen al Centro Sismológico Nacional de la Universidad de Chile.
Esta app es un proyecto personal con fines de portafolio y no reemplaza los canales oficiales
de emergencia.
