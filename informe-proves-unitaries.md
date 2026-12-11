# Proves unitàries de FitnessApp

Daniel Chorro

Pràctica: [Practica Proves Unitaries](https://bolder-equipment-678.notion.site/Practica-Proves-Unitaries-6eba95a620de825db865013acb74c46a).

Repositori: [madebydani/FitnessApp](https://github.com/madebydani/FitnessApp). Branca de treball: [`practica-tests-unitaris`](https://github.com/madebydani/FitnessApp/tree/practica-tests-unitaris).

## Preparació

S'ha creat la branca de treball i s'han localitzat `CalculadoraIMC.kt` i `CalculadoraIMCUnitTest.kt`. La dependència `testImplementation(libs.junit)` ja estava configurada. Les proves locals s'han executat amb JUnit 4 mitjançant `gradlew.bat :app:testDebugUnitTest`.

## Activitat 1. Proves existents

| Mètode | Pes (kg), alçada (cm) | Esperat | Tipus | Resultat inicial |
| --- | --- | --- | --- | --- |
| `testCalcularIMC_ValorsStandard` | 70, 170 | 24.22 | Normal | Passa |
| `testCalcularIMC_AlçadaBaixa` | 70, 100 | 70.0 | Límit d'alçada baixa | Passa |
| `testCalcularIMC_AlçadaAlta` | 70, 250 | 11.2 | Límit d'alçada alta | Passa |
| `testCalcularIMC_PesVariat` | 60, 170 / 85, 180 | 20.76 / 26.23 | Normal | Passa |
| `testCalcularIMC_PesZero` | 0, 170 | 0.0 | Límit | Passa |
| `testCalcularIMC_AlçadaZeroOInvalida` | 70, 0 / 70, −170 | 0.0 / 0.0 | Invàlid | Passa |
| `testCalcularIMC_PesNegatiu` | −70, 170 | 0.0 | Invàlid | Passa |

Hi ha set mètodes però nou combinacions d'entrada: `PesVariat` i `AlçadaZeroOInvalida` comproven dos casos cadascun. El tercer paràmetre d'`assertEquals` és la diferència màxima admesa entre els valors decimals. No cal un emulador perquè el càlcul només utilitza Kotlin i s'executa a la JVM.

![Execució inicial: 7 proves correctes](docs/proves/inicial.png)

## Activitat 2. Ampliació

Els resultats s'han calculat independentment amb `pes / (alçada / 100)²` i s'han arrodonit a dues xifres decimals. Cada mètode nou prepara les dades, crida la funció i verifica un resultat amb tolerància `0.000001`.

| Cas | Pes (kg) | Alçada (cm) | Càlcul o validació independent | Esperat | Resultat |
| --- | --- | --- | --- | --- | --- |
| Exemple guiat | 80.0 | 200 | 80 / 2² | 20.0 | Passa |
| U01: pes decimal | 72.5 | 175 | 72.5 / 1.75² = 23.673469… | 23.67 | Passa |
| U02: arrodoniment | 65.0 | 173 | 65 / 1.73² = 21.718066… | 21.72 | Passa |
| U03: límit positiu | 1.0 | 1 | 1 / 0.01² | 10000.0 | Passa |
| U04: dues entrades zero | 0.0 | 0 | Alçada no vàlida | 0.0 | Passa |
| U05: pes negatiu pròxim a zero | −0.01 | 180 | Pes negatiu | 0.0 | Passa |

Resultat d'aquesta fase: **13 proves executades, 13 correctes i 0 fallides**. U03 és un límit matemàtic, sense interpretació clínica.

## Activitat 3. Regressió controlada

S'ha conservat una còpia del fitxer correcte. Temporalment s'ha substituït `return round(imc * 100) / 100` per `return round(imc)`. Les tretze proves s'han executat amb el defecte: **8 correctes i 5 fallides**.

| Mètode | Esperat | Obtingut amb el defecte | Després de restaurar |
| --- | --- | --- | --- |
| `testCalcularIMC_ValorsStandard` | 24.22 | 24.0 | Passa: 24.22 |
| `calcularIMC_arrodoneixADosDecimals` | 21.72 | 22.0 | Passa: 21.72 |

Algunes proves continuen passant perquè el resultat correcte ja és enter, com 20.0 o 10000.0, o perquè la validació retorna zero abans de calcular l'IMC. Per això una sola prova correcta no detecta tots els defectes.

S'ha restaurat l'arrodoniment a dues xifres i s'han tornat a executar les tretze proves: **13 correctes i 0 fallides**. El defecte temporal no forma part del codi final.

![Regressió: 5 proves fallides](docs/proves/regressio.png)

![Restauració: 13 proves correctes](docs/proves/restauracio.png)

## Activitat 4. Pesos no finits

1. **Red:** s'han afegit dues proves independents amb alçada 170 cm: pes `Double.NaN` i pes `Double.POSITIVE_INFINITY`. Totes dues esperen 0.0. Abans de modificar la funció, els resultats reals eren `NaN` i `Infinity`: **15 executades, 13 correctes i 2 fallides**.
2. **Green:** s'ha afegit `!pes.isFinite()` a la validació inicial. Les quinze proves passen.
3. **Refactor:** s'ha mantingut la validació en una sola condició i s'han conservat el càlcul i les proves originals.

La condició `pes < 0` no és suficient: la comparació amb `NaN` és falsa i l'infinit positiu no és negatiu. `isFinite()` permet rebutjar aquests valors i també l'infinit negatiu.

![Fase Red: 2 proves fallides](docs/proves/no-finits-red.png)

![Resultat final: 15 proves correctes](docs/proves/final.png)

## Resultats i limitació

| Execució | Executades | Correctes | Fallides |
| --- | --- | --- | --- |
| Classe original | 7 | 7 | 0 |
| Ampliació | 13 | 13 | 0 |
| Defecte temporal | 13 | 8 | 5 |
| Restauració | 13 | 13 | 0 |
| Nou requisit, fase Red | 15 | 13 | 2 |
| Classe final | 15 | 15 | 0 |
| Mòdul complet, inclòs `ExampleUnitTest` | 16 | 16 | 0 |

Aquestes proves comproven els casos indicats de la calculadora. No cobreixen totes les entrades possibles ni verifiquen la interfície o la persistència. Les proves d'integració es documenten a `informe-proves-integracio.md`.
