# 🚀 Guía: publicar Sismos Chile en Google Play Store

Checklist completo para publicar la app, en orden. Los assets gráficos de la ficha
ya están listos en [`docs/playstore/`](playstore/).

## 1. Cuenta de desarrollador (una sola vez)

1. Entra a [play.google.com/console](https://play.google.com/console) con tu cuenta de Google.
2. Paga la inscripción única de **US$25** (tarjeta de crédito/débito).
3. Completa la verificación de identidad que pide Google (datos personales + documento).
   Puede tardar 1–2 días en aprobarse.

> **Importante (cuentas personales nuevas):** Google exige que las apps de cuentas
> personales creadas después de nov. 2023 pasen primero por una **prueba cerrada con
> al menos 12 testers durante 14 días** antes de poder publicar en producción.
> Planifica ese tiempo: junta 12 conocidos con Android y agrégalos por email como testers.

## 2. Crear la clave de firma (una sola vez — ¡no la pierdas!)

La app de producción debe ir **firmada**. En Android Studio:

1. **Build → Generate Signed App Bundle / APK… → Android App Bundle → Next**.
2. En *Key store path* elige **Create new…** y completa:
   - Ruta: una carpeta FUERA del proyecto, p. ej. `D:\claves\sismos-chile.jks`
   - Contraseñas del keystore y de la key (guárdalas en un gestor de contraseñas)
   - Alias: `sismos-chile` · Validez: 25+ años · Tus datos en el certificado
3. Selecciona la variante **release** y presiona **Create/Finish**.

El archivo resultante queda en `app/release/app-release.aab` — ese `.aab` es lo que se sube
a Play Console (no el APK).

> ⚠️ **Nunca subas el `.jks` ni sus contraseñas al repositorio** (el `.gitignore` ya los excluye).
> Si pierdes la clave y no usas Play App Signing, no podrás actualizar la app nunca más.
> Al subir el primer `.aab`, acepta **Play App Signing** (opción por defecto): Google guarda
> una copia de la clave de firma y te salva ante una pérdida.

## 3. Crear la app en Play Console

**Todas las apps → Crear app**: nombre **Sismos Chile**, idioma español (Latinoamérica),
tipo **App**, **Gratis**.

### Ficha de la tienda (Store listing)

| Elemento | Valor |
|---|---|
| Ícono 512×512 | [`docs/playstore/icon-512.png`](playstore/icon-512.png) |
| Gráfico destacado 1024×500 | [`docs/playstore/feature-1024x500.png`](playstore/feature-1024x500.png) |
| Capturas (mín. 2) | Sácalas del emulador (`docs/screenshots/`) |
| Descripción corta (80 car.) | "Últimos sismos de Chile en tiempo real con datos del Centro Sismológico Nacional" |
| Descripción larga | Usa la sección *Características* del [README](../README.md) |

### Formularios obligatorios (sección *Contenido de la app*)

- **Política de privacidad:** URL pública obligatoria. Como la app no recolecta ningún
  dato personal, basta una página simple que lo declare — puedes agregarla a tu
  portafolio (p. ej. `marcelopizarro…/sismos/privacidad.html`).
- **Seguridad de los datos:** declarar que **no se recopilan ni comparten datos**.
- **Clasificación de contenido:** cuestionario; app informativa, apta para todos.
- **Público objetivo:** 18+ o general (sin contenido infantil dirigido).
- **Anuncios:** declarar que **no tiene anuncios**.

## 4. Prueba cerrada (los 14 días)

1. **Pruebas → Prueba cerrada → Crear versión.**
2. Sube el `app-release.aab` firmado.
3. Crea una lista de emails con tus ≥12 testers y compárteles el link de inscripción.
4. Espera los **14 días** con los testers activos.

## 5. Producción

Cumplidos los 14 días, en Play Console pide acceso a producción
(**Producción → Crear versión**), sube el mismo `.aab` (o uno más nuevo,
subiendo `versionCode`) y envíalo a **revisión** (normalmente 1–7 días).

## Actualizaciones futuras

1. Sube `versionCode` (+1) y `versionName` en `app/build.gradle.kts`.
2. Genera un nuevo `.aab` firmado **con la misma clave**.
3. Play Console → Producción → Crear versión → subir → revisión.

## Mientras tanto: distribuir sin Play Store

- **APK directo:** `app/build/outputs/apk/debug/app-debug.apk` — pásalo por cable,
  Drive o WhatsApp; el teléfono pedirá permitir "orígenes desconocidos".
- **GitHub Releases:** cuando el repo esté en GitHub, crea un *Release* y adjunta el APK;
  cualquiera podrá descargarlo desde el link.
- El workflow de CI ([.github/workflows/android.yml](../.github/workflows/android.yml))
  ya publica el APK como artefacto en cada push.
