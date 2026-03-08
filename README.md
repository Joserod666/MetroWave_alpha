# MetroWave 2026 — Android Music App

## Versiones exactas (sin errores)

| Herramienta | Versión |
|---|---|
| Android Studio | Hedgehog 2023.1.1+ o Iguana 2024.1.1+ |
| AGP (Android Gradle Plugin) | **8.3.2** |
| Gradle Wrapper | **8.6** |
| Kotlin | **1.9.23** |
| Compose BOM | **2024.05.00** |
| Compose Compiler | **1.5.13** |
| JDK | **17** (el embebido en Android Studio) |
| Min SDK | 26 (Android 8.0) |
| Target/Compile SDK | 34 |

---

## Setup en Android Studio (paso a paso)

### 1. Abrir el proyecto
- File → Open → selecciona la carpeta `MetroWave`
- Espera que Gradle sincronice (puede tardar 2-3 minutos la primera vez)

### 2. Verificar JDK
- File → Settings → Build, Execution, Deployment → Build Tools → Gradle
- **Gradle JDK**: selecciona `jbr-17` (el de Android Studio, NO instales uno externo)

### 3. Last.fm API Key
- Ve a https://www.last.fm/api/account/create y crea una app gratuita
- Abre `LastFmRepository.kt`
- Reemplaza `"YOUR_LASTFM_API_KEY"` con tu API key real

### 4. Ejecutar
- Conecta un dispositivo físico O usa un emulador API 26+
- Run → Run 'app' (▶)

---

## Estructura del proyecto

```
app/src/main/java/com/metrowave/app/
├── MainActivity.kt          ← Navegación principal
├── MetroWaveApp.kt          ← Application class
├── data/
│   ├── model/Models.kt      ← Song, Artist, Album, PlayerState
│   └── local/
│       ├── MediaStoreScanner.kt  ← Lee música del dispositivo
│       └── LastFmRepository.kt  ← API Last.fm
├── player/
│   ├── MetroWavePlayerService.kt ← Foreground service Media3
│   └── PlayerController.kt      ← Puente ViewModel ↔ ExoPlayer
├── viewmodel/
│   └── MainViewModel.kt     ← Estado central
├── ui/
│   ├── theme/               ← Colores, tipografía, tema
│   ├── components/Components.kt  ← Botones, barra progreso, A-Z
│   └── screens/
│       ├── SplashScreen.kt
│       ├── NowPlayingScreen.kt
│       ├── LibraryScreen.kt
│       ├── ArtistDetailScreen.kt
│       ├── AlbumDetailScreen.kt
│       ├── EqualizerScreen.kt
│       └── LastFmScreen.kt
└── widget/MetroWaveWidget.kt
```

---

## Funcionalidades implementadas

- ✅ Splash screen animado (2.5s) con frase nostálgica
- ✅ Now Playing con foto de artista de fondo + blur suave
- ✅ Barra de progreso deslizable con carátula del álbum
- ✅ Botones circulares transparentes con efecto de luz (imagen 2)
- ✅ Shuffle y Repeat con indicador activo
- ✅ Al tocar artista → reproduce SOLO canciones de ese artista
- ✅ Al tocar álbum → reproduce SOLO canciones de ese álbum
- ✅ Lista con scroll A-Z en Songs, Artists y Albums
- ✅ Mini player en todas las pantallas
- ✅ Fondo elegante cuando no hay foto del artista
- ✅ Foreground Service (reproduce con pantalla apagada)
- ✅ Widget 4×2 para pantalla de inicio
- ✅ Conexión con Last.fm (imágenes de artistas)
- ✅ Ecualizador con sliders arrastrables
- ✅ Visualizador animado en ecualizador

---

## Notas importantes

- La app lee música local del dispositivo (MediaStore)
- Las imágenes de artistas se obtienen de Last.fm API
- El reproductor corre como Foreground Service (Media3/ExoPlayer)
- JDK: usa SIEMPRE el JDK 17 embebido en Android Studio, nunca uno externo
