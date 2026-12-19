# Taller KMP · AEA1

App **Kotlin Multiplatform + Compose Multiplatform** per a l'alumnat de DAM (mòduls 0488/0489).
Recull els 23 temes de l'**AEA1**. Per cada tema mostra:

1. **Teoria** resumida amb les definicions dels paràmetres clau.
2. **El codi** Kotlin que es veu a classe.
3. **Prova-ho**: un component de Compose **real i interactiu** que l'alumne pot manipular.

Plataformes: **Android** i **Escriptori (JVM)** — totes dues corren al PC sense Mac.

---

## Com obrir i executar

Obre la carpeta `TallerKMP-AEA1/` amb **Android Studio** (amb el plugin de Kotlin Multiplatform
instal·lat) i deixa que Gradle sincronitzi.

### Android
1. Selecciona la configuració **composeApp** a la barra superior.
2. Tria un emulador (Device Manager) o un mòbil connectat.
3. Prem **Run** (▶).

### Escriptori (Windows/Mac/Linux)
Des del terminal, a l'arrel del projecte:

```
./gradlew :composeApp:run
```

(o, a Android Studio: tauler de **Gradle → composeApp → Tasks → compose desktop → run**)

---

## ⚠️ Dos avisos importants

Aquest projecte s'ha generat **sense compilar-lo** en un entorn sense Android SDK. És molt
probable que funcioni tal com està, però tingues en compte dues coses:

### 1) El Gradle wrapper (`gradle-wrapper.jar`)
Per mida, **no s'inclou el fitxer binari** `gradle/wrapper/gradle-wrapper.jar`. Tens dues opcions:

- **Opció A (la més senzilla):** genera un projecte buit a **https://kmp.jetbrains.com**
  (Android + Desktop, amb Compose Multiplatform), i copia-hi a sobre:
  - la carpeta `composeApp/src/`
  - el fitxer `composeApp/build.gradle.kts`
  - el fitxer `gradle/libs.versions.toml`

  Així tens el wrapper i les versions correctes garantides, i el meu codi a dins.

- **Opció B:** si tens Gradle instal·lat al sistema, a l'arrel del projecte executa una vegada:
  ```
  gradle wrapper --gradle-version 8.9
  ```
  i ja tindràs el wrapper. Després, obre a Android Studio.

### 2) Versions
El projecte està fet amb aquestes versions (a `gradle/libs.versions.toml`):

- Kotlin **2.0.21** · Compose Multiplatform **1.7.3** · AGP **8.5.2** · Gradle **8.9**
- compileSdk/targetSdk **35** · minSdk **24** · Java **17**

Si en sincronitzar et surt algun avís de compatibilitat, actualitza aquests números a les
versions estables més recents (Android Studio t'ho sol suggerir).

---

## Estructura

```
composeApp/src/
├─ commonMain/kotlin/com/itb/tallerkmp/
│   ├─ App.kt        // navegació (llista ↔ detall) i pantalla de tema
│   ├─ Topics.kt     // els 23 temes: teoria, codi i id del demo
│   ├─ Common.kt     // tema ITB, colors i controls reutilitzables
│   └─ Demos.kt      // els 23 demos interactius de Compose
├─ androidMain/      // MainActivity + Manifest + recursos
└─ desktopMain/      // main() de l'app d'escriptori
```

Per **afegir o editar un tema**: toca `Topics.kt` (teoria/codi) i, si cal un demo nou,
afegeix un `@Composable` a `Demos.kt` i enllaça'l al `when` de `TopicDemo(...)`.

---

## Properes AEA

Aquesta app cobreix l'AEA1. Les AEA 2–4 poden seguir el mateix patró: afegir els temes a
`Topics.kt` i els seus demos a `Demos.kt`, o fer una app per AEA.
