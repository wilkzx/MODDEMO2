# The Forgotten World (NeoForge 1.21.4)

Mroczny, fabularny mod: skażony świat, opuszczone laboratoria i energia z innego wymiaru.

## Co jest (v0.1.0)
- 4 bloki: Skażony kamień (świeci), Starożytny blok, Żywa materia, Metal laboratoryjny
- przedmiot fabularny: Fragment starożytnej wiadomości
- zakładka w trybie kreatywnym, tłumaczenia PL/EN, loot tabele, tagi narzędzi, tekstury-placeholdery 16x16

## Budowanie .jar (opcja 1: GitHub, bez instalowania)
1. Utwórz repo na github.com i wrzuć do niego zawartość tego folderu (razem z .github).
2. Zakładka Actions -> "build" -> Run workflow.
3. Po kilku minutach pobierz artefakt "forgottenworld-jar", w środku jest .jar -> do .minecraft/mods.

## Budowanie .jar (opcja 2: lokalnie)
JDK 21 + Gradle 8.x, w folderze: `gradle build` -> build/libs/forgottenworld-1.21.4-0.1.0.jar
Do uruchomienia potrzebny NeoForge 21.4.x dla Minecrafta 1.21.4.

## Gdyby build zgłosił błąd wersji
W build.gradle zmień `version = '21.4.140'` na aktualną wersję NeoForge 21.4.x z neoforged.net.

## Do zrobienia
- Stworzenia: The Watcher, The Lost, The Experiment
- Struktury: laboratoria, bunkry, ruiny, świątynie; biom Skażone lasy
- Mechaniki: znajdowane wiadomości, odkrywanie historii, ukryte przejścia
