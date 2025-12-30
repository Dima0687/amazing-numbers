
<div align=center>

# Amazing Numbers

</div>

<p align=center>
<img src="./amazing_numbers.png" style="align: center; width: 400px">
</p>

#

<details>
<summary>German</summary>

###

Dieses Projekt entstand unter besonderen Bedingungen: Mit über 39 Grad Fieber habe ich mich durch den Hyperskill-Kurs gekämpft. Wenn man Großes erreichen will, muss man Opfer bringen - auch wenn das bedeutet, dass die KI dieses Mal mein "erweiterter Arm" war, um die Konzepte umzusetzen, während mein Kopf glühte.

Ich habe in diesem Projekt konsequent Design Patterns eingesetzt: **Command Pattern, Factory Pattern und das Strategy Pattern** (in Form der Property-Prädikate). Als Anfänger ist es oft schwer, diese Patterns von vornherein zu nutzen, aber sie machen den Code so viel leserlicher, wartbarer und nachvollziehbarer. Auch wenn ich die Umsetzung dieses Mal mit Unterstützung gemeistert habe, hilft mir die Struktur enorm zu verstehen, wie professionelle Software aufgebaut ist.

<div align=center>

## Zu der App
</div>

- Die App ist eine interaktive Konsolen-Anwendung zur Zahlenanalyse.
- Sie nutzt das Command-Pattern, um verschiedene Benutzeranfragen (Einzelzahl, 
  Liste, gefilterte Suche) sauber zu trennen.
- **Features**:
  - Analyse von Zahlen auf Eigenschaften wie **BUZZ, DUCK, PALINDROMIC, GAPFUL, SPY, SQUARE, SUNNY, JUMPING, HAPPY und SAD.**
  - Suche nach Zahlenbereichen, die bestimmte Kriterien erfüllen.
  - Unterstützung für **negative Filter** (z.B. finde Zahlen, die EVEN aber nicht BUZZ sind).
  - Validierung komplexer Eingaben und Ausschluss sich widersprechender Eigenschaften.


<div align=center>

## Wie kann ich diese testen?
</div>

- `git clone git@github.com:Dima0687/amazing-numbers.git` 
- mit einer IDE öffnen, z.B. mit IntelliJ Community Edition
- Unter `src/main/java/de/eisner` auf `Main` gehen und `run` drücken!
- Anweisungen in der Konsole folgen (z.B. 123 10 even -buzz eingeben).

<div align=center>

## Fazit

</div>

Es war eine Herausforderung, die Logik hinter "Amazing Numbers" sauber zu strukturieren, während die Konzentration krankheitsbedingt im Keller war. Dank der Factory-Struktur ist das Programm jedoch extrem erweiterbar - neue mathematische Eigenschaften lassen sich in Sekunden hinzufügen.

Ich schaffe es als Anfänger noch nicht immer, diese Patterns in der Praxis sofort selbst aus dem Ärmel zu schütteln. Aber jedes Mal, wenn ich sehe, wie Single Responsibility (SoC) den Code entwirrt, macht es ein kleines Stück mehr "Klick". Ich freue mich auf den Tag, an dem diese Architektur mein natürlicher Schreibstil wird.

</br>
</br>
</details>
<details open>
<summary>English</summary>

###

This project was created under challenging circumstances: battling a fever of 39°C+, I pushed through the Hyperskill course. Achieving great things requires sacrifice – even if it meant using AI as my "extended brain" to implement these complex patterns while my head was spinning.

I strictly implemented several design patterns: **Command Pattern, Factory Pattern, and the Strategy Pattern.** As a beginner, it's hard to use these from the start, but they make the code so much more readable, maintainable, and comprehensible. Even with AI assistance this time, the resulting structure helps me immensely in understanding professional software architecture.

<div align=center>

## About the app
</div>

- A console-based application for advanced number property analysis.
- Uses the Command Pattern to decouple user requests (single, list, filtered search) 
  from the main logic.
- Key Features:
  - Checks properties like **BUZZ, DUCK, PALINDROMIC, GAPFUL, SPY, SQUARE, SUNNY, JUMPING, HAPPY, and SAD.**
  - Search for ranges of numbers matching specific criteria.
  - Supports **exclusionary filters** (e.g., finding numbers that are EVEN but not
    BUZZ).
  - Robust validation for complex inputs and mutually exclusive properties.

<div align=center>

## How can I test it?
</div>

- `git clone git@github.com:Dima0687/amazing-numbers.git` 
- Open with an IDE, e.g., IntelliJ Community Edition
- Go to `Main` under `src/main/java/de/eisner` and press `run`!
- Follow the console instructions (e.g., enter 123 10 even -buzz).

<div align=center>

## Conclusion

</div>

Structuring the logic for "Amazing Numbers" while being ill was tough. However, thanks to the Factory and Command structure, the program is highly extensible – adding new mathematical properties takes only seconds.

As a beginner, I might not yet be able to pull these patterns out of thin air every time. But every time I see how Single Responsibility (SoC) untangles the code, I get closer to that "aha!" moment. I can't wait for the day when this level of architecture becomes my second nature.
</details>