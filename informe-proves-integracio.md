# Proves d'integració de FitnessApp

Daniel Chorro

Referència: [Teoria Testing Android](https://bolder-equipment-678.notion.site/Teoria-Testing-Android-5efa95a620de83a2954f01c40e119b96), apartats 5.2, 6.2 i 7.

## Preparació

Les proves s'han situat a `app/src/androidTest/java/org/insbaixcamp/fitnessapp/`. El projecte ja incloïa les dependències de JUnit, AndroidJUnit4 i Compose UI Testing, i el runner `androidx.test.runner.AndroidJUnitRunner`. No s'han afegit dependències.

S'han executat amb `gradlew.bat :app:connectedDebugAndroidTest`, en un emulador Pixel 10 amb Android 17. El projecte també s'ha obert a Android Studio.

## 1. SharedPreferences

`PreferencesIntegrationTest.guardarIRecuperarText` comprova la col·laboració entre `SharedPreferencesManager` i les preferències reals d'Android:

1. Obté el context de l'aplicació i el gestor de preferències.
2. Desa el text `Dada de prova` en una clau exclusiva amb UUID.
3. Recupera el text amb el gestor i comprova que coincideix.
4. Elimina la clau dins d'un `finally`, encara que la prova falli.

L'exemple del Notion utilitza `putFloat` i `getFloat`. Aquest projecte disposa de `putString` i `getString`: s'han utilitzat aquests mètodes reals per comprovar la mateixa integració sense ampliar el gestor.

## 2. Guardar un pes i actualitzar l'IMC

`WeightTrackingIntegrationTest.guardarPes_actualitzaPesActualIIMC` comprova la interacció entre el camp de text, el botó, l'estat de Compose i `CalculadoraIMC`:

1. Mostra `WeightTrackingScreen` amb pes inicial 70 kg, objectiu 60 kg i alçada 170 cm.
2. Comprova l'IMC inicial: 24.22.
3. Substitueix el contingut del camp per 80 i prem `Guardar pes`.
4. Comprova que apareixen el pes actual 80.0 kg i l'IMC 27.68, calculat independentment com `80 / 1.70²`, arrodonit a dues xifres.

La primera execució va detectar que no es mostrava `80.0 Kg`. La pantalla continuava utilitzant el paràmetre inicial `pes` per mostrar el pes actual i calcular l'IMC, malgrat modificar `pesNou` en guardar.

S'ha corregit la pantalla perquè utilitzi `pesNou` en aquests dos punts. El camp conserva el text que s'edita i el converteix amb `toDoubleOrNull()` en guardar, de manera que es pot buidar durant l'edició sense provocar una excepció. No s'ha modificat el disseny de la pantalla.

![Error detectat abans de corregir la pantalla](docs/proves/integracio-abans.png)

## Resultats

| Classe | Executades | Correctes | Fallides |
| --- | --- | --- | --- |
| `PreferencesIntegrationTest` | 1 | 1 | 0 |
| `WeightTrackingIntegrationTest` | 1 | 1 | 0 |
| `ExampleInstrumentedTest`, existent | 1 | 1 | 0 |
| Total final | 3 | 3 | 0 |

![Resultat final d'integració](docs/proves/integracio-final.png)

L'execució conjunta final de `:app:testDebugUnitTest :app:connectedDebugAndroidTest` ha acabat correctament: **16 proves locals i 3 instrumentades, sense fallades ni proves omeses**. S'ha reinstal·lat l'aplicació i s'ha comprovat visualment la pantalla Seguiment.

## Abast i limitacions

La prova de preferències verifica l'escriptura i la lectura en la mateixa execució; no comprova un reinici del procés. La prova de Seguiment comprova l'actualització de la pantalla, sense demostrar persistència després de tancar-la. No s'han afegit Firebase, APIs, gràfics ni historial de pes. Les proves no utilitzen esperes fixes ni dades personals.
