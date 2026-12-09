# 💪 FitnessApp - Jetpack Compose

Una aplicació Android desenvolupada amb **Kotlin** i **Jetpack Compose** per a fer el seguiment del perfil d'usuari i del pes. Permet editar les dades personals, registrar el pes i calcular l'**IMC** automàticament, amb tota la informació guardada al dispositiu.

> 🚧 **Projecte en desenvolupament:** la secció d'entrenaments encara està en construcció.

---

## 🎨 Visualització de la Interfície (UI)

| Perfil | Seguiment del pes | Edició del perfil |
| :---: | :---: | :---: |
| <img src="docs/img/perfil.webp" width="240" alt="Pantalla de perfil" /> | <img src="docs/img/seguiment.webp" width="240" alt="Pantalla de seguiment del pes" /> | <img src="docs/img/editar-perfil.webp" width="240" alt="Pantalla d'edició del perfil" /> |

---

## 📌 Funcionalitats

- **Perfil d'usuari:** nom, correu, data de naixement, gènere, alçada, pes, pes objectiu i objectiu principal, amb l'edat calculada a partir de la data de naixement.
- **Edició del perfil:** formulari amb selector de data, menú desplegable per al gènere i opcions per canviar o eliminar la foto.
- **Seguiment del pes:** targetes amb el pes actual, el pes objectiu i l'**IMC**, i un formulari per registrar un pes nou.
- **Navegació inferior** entre les seccions *Entrenament*, *Seguiment* i *Perfil*.
- **Persistència local:** les dades es desen al dispositiu amb `SharedPreferences`.

---

## ⚙️ Especificacions Tècniques

- **Llenguatge de programació:** Kotlin
- **Interfície d'usuari:** Jetpack Compose (Material 3)
- **Navegació:** Navigation Compose
- **Gestió d'estat:** `remember`, `mutableStateOf`
- **Emmagatzematge:** `SharedPreferences`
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
