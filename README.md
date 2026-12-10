# 💪 FitnessApp - Jetpack Compose

Una aplicació Android desenvolupada amb **Kotlin** i **Jetpack Compose** per consultar exercicis i fer el seguiment del perfil d'usuari i del pes. Inclou l'edició del perfil i el càlcul de l'**IMC**.

**Autor: Daniel Chorro**

La secció **Entrenament** carrega exercicis en blocs de 12 a mesura que es desplaça el llistat. El catàleg és local i les imatges es descarreguen per Internet; si falta una imatge o falla la càrrega, es mostra un recurs per defecte.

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


## Comprovacions

Compilació debug i 8 proves unitàries superades. Llistat, paginació, fotografies i recurs per defecte comprovats a l’emulador d’Android Studio.

## Recursos de tercers

- Dades i fotografies: [Free Exercise DB](https://github.com/yuhonas/free-exercise-db), [Unlicense](https://github.com/yuhonas/free-exercise-db/blob/main/LICENSE.md).
- [Coil](https://github.com/coil-kt/coil), [AndroidX i Jetpack Compose](https://developer.android.com/jetpack/androidx), [Kotlin i coroutines](https://kotlinlang.org): Apache License 2.0.
- [JUnit 4](https://junit.org/junit4/license.html): Eclipse Public License 1.0.

Les dades i les imatges pertanyen a la seva font. L’autor de l’aplicació no es fa responsable de l’ús que es faci dels recursos de tercers.
