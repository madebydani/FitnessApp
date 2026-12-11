# 💪 FitnessApp - Jetpack Compose

Una aplicació Android desenvolupada amb **Kotlin** i **Jetpack Compose** per consultar exercicis i fer el seguiment del perfil d'usuari i del pes. Inclou l'edició del perfil i el càlcul de l'**IMC**.

**Autor: Daniel Chorro**

La secció **Entrenament** carrega exercicis en blocs de 12 a mesura que es desplaça el llistat. El catàleg és local i les imatges es descarreguen per Internet; si falta una imatge o falla la càrrega, es mostra un recurs per defecte.

---

## 🧪 Proves unitàries i d'integració

Pràctica de testing de FitnessApp · Branca **`practica-tests-unitaris`**

S’han executat 16 proves locals i 3 instrumentades, totes correctes.

Les proves locals inclouen els 15 casos de l'IMC i la prova d'exemple existent. Les instrumentades inclouen les dues integracions i la prova de context existent.

### Resultats de les execucions

| Proves de l'IMC | Proves instrumentades |
| :---: | :---: |
| [![15 proves de l'IMC correctes](docs/proves/final.png)](docs/proves/final.png) | [![3 proves instrumentades correctes](docs/proves/integracio-final.png)](docs/proves/integracio-final.png) |

### Codi de les proves

| Fitxer | Què comprova |
| :--- | :--- |
| [CalculadoraIMCUnitTest.kt](app/src/test/java/org/insbaixcamp/fitnessapp/CalculadoraIMCUnitTest.kt) | Càlcul de l'IMC, arrodoniment, casos límit, entrades invàlides i pesos no finits. |
| [PreferencesIntegrationTest.kt](app/src/androidTest/java/org/insbaixcamp/fitnessapp/PreferencesIntegrationTest.kt) | Escriptura i lectura amb el gestor i les preferències reals d'Android. |
| [WeightTrackingIntegrationTest.kt](app/src/androidTest/java/org/insbaixcamp/fitnessapp/WeightTrackingIntegrationTest.kt) | Introducció d'un pes, acció de guardar i actualització del pes actual i de l'IMC. |

### Informes de la pràctica

📄 **[Informe de proves unitàries](informe-proves-unitaries.md)** — taules dels casos, càlculs esperats, regressió controlada i cicle Red–Green.

📄 **[Informe de proves d'integració](informe-proves-integracio.md)** — components comprovats, error detectat a Seguiment, correcció i resultats.

<details>
<summary><strong>Veure les captures del procés de proves</strong></summary>

#### 1. Execució inicial

Les set proves originals passen abans d'ampliar els casos.

![Set proves originals correctes](docs/proves/inicial.png)

#### 2. Regressió controlada

L'arrodoniment temporal a nombres enters provoca cinc fallades. En restaurar el càlcul a dues xifres decimals, les tretze proves tornen a passar.

| Defecte introduït | Càlcul restaurat |
| :---: | :---: |
| ![Cinc fallades amb el defecte temporal](docs/proves/regressio.png) | ![Tretze proves correctes després de restaurar](docs/proves/restauracio.png) |

#### 3. Nou requisit: pesos no finits

Les proves de `NaN` i infinit fallen abans d'afegir la validació amb `isFinite()`. Després del canvi, els quinze casos de l'IMC passen.

![Dues fallades abans de validar els pesos no finits](docs/proves/no-finits-red.png)

#### 4. Error d'integració detectat

La prova de Seguiment detecta que el pes mostrat no s'actualitzava. S'ha corregit la pantalla perquè el pes actual i l'IMC utilitzin el pes desat.

![Fallada d'integració abans de corregir Seguiment](docs/proves/integracio-abans.png)

</details>

Les proves d'integració no demostren la persistència del pes després de tancar l'aplicació. El llistat, la paginació, les fotografies i el recurs per defecte també s'han comprovat a l'emulador.

---

## 🎨 Visualització de la Interfície (UI)

| Perfil | Seguiment del pes | Edició del perfil |
| :---: | :---: | :---: |
| <img src="docs/img/perfil.webp" width="240" alt="Pantalla de perfil" /> | <img src="docs/img/seguiment.webp" width="240" alt="Pantalla de seguiment del pes" /> | <img src="docs/img/editar-perfil.webp" width="240" alt="Pantalla d'edició del perfil" /> |

### Entrenament

<img src="docs/img/entrenament.webp" width="240" alt="Llistat d’exercicis amb imatges i recurs per defecte" />

---

## 📌 Funcionalitats

- **Entrenament:** `LazyColumn` amb càrrega progressiva, fotografies i imatge per defecte.
- **Perfil d'usuari:** nom, correu, data de naixement, gènere, alçada, pes, pes objectiu i objectiu principal, amb l'edat calculada a partir de la data de naixement.
- **Edició del perfil:** formulari amb selector de data, menú desplegable per al gènere i opcions per canviar o eliminar la foto.
- **Seguiment del pes:** targetes amb el pes actual, el pes objectiu i l'**IMC**, i un formulari per registrar un pes nou.
- **Navegació inferior** entre les seccions *Entrenament*, *Seguiment* i *Perfil*.
- **Catàleg local:** 880 exercicis en fitxers JSON, llegits per pàgines.
- **Perfil:** dades de mostra i edició durant la sessió; el projecte també inclou una classe de suport per a `SharedPreferences`.

---

## ⚙️ Especificacions Tècniques

- **Llenguatge de programació:** Kotlin
- **Interfície d'usuari:** Jetpack Compose (Material 3)
- **Navegació:** Navigation Compose
- **Gestió d'estat:** `remember`, `mutableStateOf`
- **Dades dels exercicis:** JSON locals
- **Imatges:** Coil
- **Entorn de desenvolupament:** Android Studio
- **Mínim SDK suportat:** API 24 (Android 7.0)

---

## 🚀 Com executar-la

1. Clona el repositori:
   ```bash
   git clone https://github.com/madebydani/FitnessApp.git
   ```
2. Obre el projecte amb **Android Studio** i espera que Gradle sincronitzi les dependències.
3. Executa l'aplicació en un emulador o en un dispositiu amb Android 7.0 o superior.


## Recursos de tercers

- Dades i fotografies: [Free Exercise DB](https://github.com/yuhonas/free-exercise-db), [Unlicense](https://github.com/yuhonas/free-exercise-db/blob/main/LICENSE.md).
- [Coil](https://github.com/coil-kt/coil), [AndroidX i Jetpack Compose](https://developer.android.com/jetpack/androidx), [Kotlin i coroutines](https://kotlinlang.org): Apache License 2.0.
- [JUnit 4](https://junit.org/junit4/license.html): Eclipse Public License 1.0.

Les dades i les imatges pertanyen a la seva font. L’autor de l’aplicació no es fa responsable de l’ús que es faci dels recursos de tercers.
