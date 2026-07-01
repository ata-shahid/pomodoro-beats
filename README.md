# Pomodoro Beats

Eine JavaFX-Desktop-Anwendung, die einen Pomodoro-Timer mit einem integrierten MP3-Player verbindet, um produktives und konzentriertes Arbeiten zu unterstützen.

## Projektbeschreibung

Pomodoro Beats ist eine Produktivitätsanwendung, die die Pomodoro-Technik implementiert. Diese Zeitmanagement-Methode teilt Arbeitseinheiten in konzentrierte Intervalle (standardmäßig 25 Minuten) auf, die durch kurze Pausen unterbrochen werden. Die Anwendung verfügt über einen eingebauten MP3-Player, der während der Fokusphasen automatisch pausiert und optional während der Pausen Musik abspielen kann.

## Funktionen

- **Pomodoro-Timer**: Drei Timer-Modi mit anpassbaren Zeitintervallen
  - Fokus-Modus (Standard: 25 Minuten)
  - Kurze Pause (Standard: 5 Minuten)
  - Lange Pause (Standard: 15 Minuten)
- **Individueller Timer**: Eigene Zeitintervalle für personalisierte Arbeitssitzungen
- **MP3-Player Integration**: Vollständig integrierter Musikplayer mit Playlist-Verwaltung
  - Automatisches Pausieren während Fokusphasen
  - Optionale Musikwiedergabe während Pausen
  - Lautstärkeregelung und Titelnavigation
  - Verwaltung von Playlists
- **Theme-Wechsel**: Umschalten zwischen hellem und dunklem Design
- **Einstellungen**: Anpassbare Timer-Dauern und Musikpräferenzen
- **Benutzerfreundliche UI**: Übersichtliches Design mit visuellem Feedback

## Verwendete Technologien

- **Java 21**: Programmiersprache
- **JavaFX 21**: GUI-Framework für Desktop-Anwendungen
- **Gradle**: Build-Tool und Dependency-Management
- **Minim-Bibliothek**: Audio-Wiedergabe für MP3-Dateien
- **CSS**: Individuelle Gestaltung der UI
- **MVC-Architektur**: Model-View-Controller-Muster für strukturierten Code

## Ausführung der Anwendung

### Voraussetzungen

- Java Development Kit (JDK) 21 oder höher
- Gradle (über Gradle Wrapper enthalten)

### Anwendung starten

1. In das Projektverzeichnis wechseln:

   ```bash
   cd PomodoroFX
   ```

2. Anwendung mit Gradle starten:

   ```bash
   ./gradlew run
   ```

   Unter Windows:

   ```bash
   gradlew.bat run
   ```

### Projekt bauen

Projekt kompilieren ohne Ausführung:

```bash
./gradlew build
```

## Projektstruktur

Das Projekt folgt einer geschichteten MVC-Architektur:

- **Model**: Geschäftslogik und Zustandsverwaltung
- **View**: JavaFX-Komponenten und Layouts
- **Controller**: Koordination zwischen Model und View
- **Integration**: Verbindung zwischen Musikplayer und Timer-Logik

## Autor

**Ataul Shahid**

Kurs: EIBO - Entwicklung interaktiver Benutzungsoberflächen
Semester: Winter 2025
Hochschule: Hochschule RheinMain Wiesbaden
