# 🚗 Autowaschanlage – Java Console Application

> **Title:** Autowaschanlage mit Warteschlangen-Thread, Add, Delete und Wasch-Funktion
> **Purpose:** A fully functional car wash manager with interactive console UI and multithreading

---

## 📋 Projektinformationen

| Feld                   | Inhalt                                                                              |
|------------------------|-------------------------------------------------------------------------------------|
| **Projektname**        | Autowaschanlage                                                                     |
| **Beschreibung**       | Autowaschanlage mit Warteschlange, Erstellen, Löschen, Starten und Stoppen         |
| **Typ**                | Schulaufgabe / JAVA – Anwendung                                                     |
| **Programmiersprache** | Java                                                                                |
| **Version**            | 2.0                                                                                 |
| **Status**             | ✅ Produktionsreife                                                                  |
| **Datum**              | 2026                                                                                |
| **Entwickler**         | Bashar Salmo                                                                        |
| **Lehrer**             | G.Jarz                                                                              |
| **Institution**        | BFI-Leoben                                                                          |

---

## 🎯 Projektbeschreibung

Die **Autowaschanlage** ist eine Java-Konsolenanwendung zur Verwaltung von Fahrzeugen in einer Waschanlage. Benutzer können Autos mit Farbe, Typ und Kennzeichen erfassen, einen Waschvorgang als separaten Thread starten und stoppen sowie Autos aus der Warteschlange löschen.

### 📈 Programmfunktionen

1. **Neues Auto hinzufügen (1)** – Farbe, Typ und Kennzeichen eingeben, Auto in Warteschlange speichern
2. **Auto löschen (2)** – Fahrzeug aus der Liste mit Bestätigungsdialog (j/n) entfernen
3. **Alle Autos anzeigen (3)** – Alle gespeicherten Autos in der Warteschlange ausgeben
4. **Waschvorgang starten (4)** – Wasch-Thread starten, Autos werden automatisch alle 4 Sekunden gewaschen
5. **Waschvorgang stoppen (5)** – Laufenden Wasch-Thread sicher unterbrechen
6. **Programm beenden (6)** – Anwendung beenden

### 📝 Datenverwaltung

| Feld           | Typ              | Beschreibung                        | Validierung                          |
|----------------|------------------|-------------------------------------|--------------------------------------|
| `carColor`     | `String`         | Farbe des Autos                     | Nur Buchstaben (inkl. Umlaute)       |
| `carType`      | `String`         | Typ / Modell des Autos              | Nur Buchstaben (inkl. Umlaute)       |
| `carLicenses`  | `String`         | Kennzeichen                         | Freitext, automatisch UPPERCASE      |
| `myWashList`   | `List<t_Auto>`   | Warteschlange aller Autos           | `synchronizedList` (thread-safe)     |

---

## 🛠️ Entwicklungsumgebung

### Software & Tools

| Tool / Software      | Version              | Zweck                              |
|----------------------|----------------------|------------------------------------|
| **IntelliJ IDEA**    | 2025+                | Integrated Development Environment |
| **Java JDK**         | 8, 11, 17, 21+       | Programmiersprache & Compiler      |
| **Terminal/Console** | Windows/Linux/macOS  | Programmausführung                 |

### 💻 Betriebssystem

- ✅ **Windows** 10/11
- ✅ **macOS** 10.13+
- ✅ **Linux** (Ubuntu, Debian, CentOS, etc.)

### 📦 Abhängigkeiten

- **Keine externen Abhängigkeiten!** Nur die Java Standard Library wird verwendet.
    - `java.util.Scanner` – Benutzereingaben lesen
    - `java.util.ArrayList` – Laufzeitspeicher für Autos
    - `java.util.Collections` – Thread-sicheres `synchronizedList`
- Kompatibel mit **Java 8 und neuer**

---

## 📥 Installation & Setup

### Voraussetzungen

- **Java JDK 8+** installiert ([Download](https://www.oracle.com/java/technologies/downloads/))
- **IDE** (IntelliJ IDEA, Eclipse, VS Code) oder **Terminal/Eingabeaufforderung**

### Schritt 1: Projektstruktur anlegen

```bash
mkdir AutowaschanlageProjekt
cd AutowaschanlageProjekt
```

### Schritt 2: Java-Dateien vorbereiten

```
AutowaschanlageProjekt/
└── src/
    ├── t_Auto.java
    ├── t_Warteschlange.java
    ├── InvalidInputException.java
    └── Main.java
```

### Schritt 3: Programm kompilieren

**In IntelliJ IDEA:**
```
Build → Build Project
```

**Im Terminal:**
```bash
javac t_Auto.java t_Warteschlange.java InvalidInputException.java Main.java
```

### Schritt 4: Programm starten

**In IntelliJ IDEA:**
```
Right-click auf main() → Run 'Main.main()'
Shortcut: Shift+F10 (Windows) / Ctrl+R (macOS)
```

**Im Terminal:**
```bash
java Main
```

---

## 🚀 Verwendung

### 📘 Programmablauf

```
START
  ↓
printWelcome() – Willkommensbanner anzeigen
  ↓
WHILE running:
  │
  ├─ printMenu() – Menü anzeigen & Auswahl lesen (1–6)
  │
  ├─ SWITCH Auswahl:
  │  ├─ 1: add()           – Farbe, Typ, Kennzeichen lesen → t_Auto speichern
  │  ├─ 2: delete()        – Liste anzeigen → Index wählen → bestätigen → entfernen
  │  ├─ 3: alleAnzeigen()  – Alle Autos mit printAuto() ausgeben
  │  ├─ 4: startWaschen()  – Thread-Zustand prüfen → Wasch-Thread starten
  │  ├─ 5: stopWaschen()   – Laufenden Thread mit interrupt() stoppen
  │  └─ 6: printGoodbye()  – Abschlussmeldung → running = false
  │
  └─ Zurück zum Menü
  ↓
ENDE
```

### 📊 Beispielausführung

```
========================================
   Willkommen bei der Autowaschanlage!
========================================

(1) Neues Auto hinzufügen
(2) Auto löschen
(3) Alle Autos anzeigen
(4) Waschvorgang starten
(5) Waschvorgang stoppen
(6) Programm beenden
Wählen Sie eine Option (1–6): 1

=== Neues Auto hinzufügen ===
Farbe des Autos     : Rot
Typ des Autos       : Kombi
Kennzeichen         : LB-AB123

=== Auto erfolgreich gespeichert! ===

Wählen Sie eine Option (1–6): 4
Waschanlage läuft...

Wasche Auto: Rot Kombi (Kennzeichen: LB-AB123)...
Fertig! Noch 0 Auto(s) in der Warteschlange.

Wählen Sie eine Option (1–6): 6

Vielen Dank, dass Sie die Autowaschanlage genutzt haben.
Bis zum nächsten Mal!
```

---

## 🧵 Threading & Parallelverarbeitung

### t_Warteschlange – Thread-Klasse

Die Klasse `t_Warteschlange` **extends Thread** und verwaltet den automatischen Waschvorgang:

- Alle **4 Sekunden** wird das erste Auto aus der Warteschlange gewaschen und entfernt
- Der Thread prüft `isInterrupted()` in der Schleifenbedingung für **sauberes Stoppen**
- `Thread.currentThread().interrupt()` stellt das Interrupt-Flag nach `InterruptedException` wieder her
- Die gemeinsame Liste ist mit `Collections.synchronizedList()` **thread-sicher**

### Thread-Zustandsmaschine

```
NEW ──[start()]──► RUNNABLE ──[interrupt()]──► TERMINATED
                       │                            │
                  läuft Waschzyklus          TERMINATED-Check
                  alle 4 Sekunden          → neuer Thread wird
                                             bei nächstem Start
                                             automatisch erstellt
```

---

## 💻 Code-Struktur & Erklärung

### 📂 Dateiübersicht

```
AutowaschanlageProjekt/
│
├── src/
│   ├── t_Auto.java               # Datenmodell – Felder, Getter/Setter, printAuto()
│   ├── t_Warteschlange.java      # Thread – Waschlogik alle 4 Sekunden
│   ├── InvalidInputException.java # Eigene Exception für Eingabevalidierung
│   └── Main.java                 # UI & Programmablauf – Menü, add, delete, waschen
│
└── README.md
```

---

### 🔍 Code-Analyse – t_Auto.java

| Code-Element     | Beschreibung                                           | Typ      |
|------------------|--------------------------------------------------------|----------|
| `carColor`       | Farbe des Autos (z.B. `"Rot"`, `"Weiß"`)              | Variable |
| `carType`        | Typ des Autos (z.B. `"Kombi"`, `"SUV"`)               | Variable |
| `carLicenses`    | Kennzeichen in Großbuchstaben (z.B. `"LB-AB123"`)     | Variable |
| `printAuto()`    | Gibt formatiertes Auto-Display auf der Konsole aus     | Methode  |
| `toString()`     | Einzeilige Zusammenfassung für die Listenansicht       | Override |

### 🔍 Code-Analyse – Main.java

| Methode             | Beschreibung                                                                        |
|---------------------|-------------------------------------------------------------------------------------|
| `main()`            | Einstiegspunkt: Willkommen ausgeben, Menüschleife starten                           |
| `printMenu()`       | Menüblock ausgeben, eine Zeile lesen, Bereich 1–6 validieren, Auswahl zurückgeben  |
| `add()`             | Farbe, Typ, Kennzeichen lesen → `t_Auto` erstellen → in `myWashList` speichern     |
| `delete()`          | Liste anzeigen, Index wählen, mit j/n bestätigen, aus Liste entfernen              |
| `alleAnzeigen()`    | Über `myWashList` iterieren und `printAuto()` für jeden Eintrag aufrufen           |
| `startWaschen()`    | Thread-Zustand prüfen, neuen Thread erstellen falls nötig, starten                 |
| `stopWaschen()`     | Laufenden Thread mit `interrupt()` sicher stoppen                                  |
| `validateInput()`   | Nur Buchstaben + Umlaute erlauben, sonst `InvalidInputException` werfen            |

---

### 🎯 Schlüsselkonzepte im Code

#### 1. `Collections.synchronizedList()` – Thread-sichere Warteschlange

```java
public static List<t_Auto> myWashList = Collections.synchronizedList(new ArrayList<>());
```

Da Main-Thread und Wasch-Thread gleichzeitig auf die Liste zugreifen, wird `synchronizedList` verwendet, um `ConcurrentModificationException` zu verhindern.

#### 2. Thread-sicheres Stoppen – `isInterrupted()`

```java
while (!Thread.currentThread().isInterrupted()) {
    // Waschlogik...
    Thread.sleep(4000);
}
```

Statt `while(true)` prüft der Thread das Interrupt-Flag, sodass `interrupt()` aus `stopWaschen()` den Thread sauber beendet.

#### 3. Thread-Neustart nach Beendigung

```java
if (myWarteschlange.getState() == Thread.State.TERMINATED) {
    myWarteschlange = new t_Warteschlange(myWashList);
}
myWarteschlange.start();
```

Ein beendeter Thread kann in Java nicht erneut gestartet werden. `startWaschen()` erkennt den `TERMINATED`-Zustand und erstellt automatisch einen neuen Thread.

#### 4. `nextLine()` + `parseInt()` – Kein Scanner-Buffer-Bug

```java
String line = scanner.nextLine().trim();
option = Integer.parseInt(line);
```

`nextInt()` lässt `\n` im Buffer, was beim nächsten `nextLine()` eine leere Zeile liefert. `nextLine()` + `parseInt()` überall verhindert dies vollständig.

#### 5. Umlaut-Unterstützung in der Validierung

```java
if (!input.matches("^[a-zA-ZäöüÄÖÜß]+$")) {
    throw new InvalidInputException("Eingabe enthält ungültige Zeichen!");
}
```

Die Regex erlaubt deutsche Umlaute, sodass Farben wie `"Weiß"` oder `"Grün"` akzeptiert werden.

---

## 🧪 Tests & Validierung

| #  | Eingabe                              | Erwartete Ausgabe                                   | Status |
|----|--------------------------------------|-----------------------------------------------------|--------|
| 1  | Auto `"Rot Kombi LB-AB123"` hinzufügen | Auto gespeichert                                  | ✅     |
| 2  | Zweites Auto hinzufügen              | Beide in der Warteschlange gespeichert              | ✅     |
| 3  | Alle Autos anzeigen (Option 3)       | Beide Autos vollständig ausgegeben                  | ✅     |
| 4  | Auto 1 löschen, bestätigen mit `j`   | Auto entfernt, Zähler dekrementiert                 | ✅     |
| 5  | Löschen mit `n` bestätigen           | `Löschen abgebrochen.`                              | ✅     |
| 6  | Löschen bei leerer Liste             | `Keine Autos gespeichert – nichts zu löschen.`      | ✅     |
| 7  | Waschvorgang starten (Option 4)      | Thread startet, Autos werden alle 4 Sek. gewaschen  | ✅     |
| 8  | Waschvorgang erneut starten          | `Der Waschvorgang läuft bereits.`                   | ✅     |
| 9  | Waschvorgang stoppen (Option 5)      | Thread wird unterbrochen, Meldung ausgegeben        | ✅     |
| 10 | Stoppen wenn kein Thread aktiv       | `Kein aktiver Waschvorgang zum Stoppen.`            | ✅     |
| 11 | Farbe: `"Rot123"`                    | `Ungültige Eingabe: Nur Buchstaben erlaubt!`        | ✅     |
| 12 | Farbe: *(Enter / leer)*              | `Ungültige Eingabe: Nur Buchstaben erlaubt!`        | ✅     |
| 13 | Farbe: `"Weiß"`                      | ✅ Akzeptiert (Umlaut erlaubt)                      | ✅     |
| 14 | Menüoption `7`                       | `Fehler: Die Zahl muss zwischen 1 und 6 liegen.`    | ✅     |
| 15 | Menüoption `abc`                     | `Fehler: Bitte geben Sie eine gültige Zahl ein.`    | ✅     |

---

## ⚠️ Fehlerbehandlung

- ✅ Ungültige Menüoption abgelehnt – Bereich 1–6 erzwungen
- ✅ Eingaben mit Zahlen oder Sonderzeichen bei Farbe/Typ abgelehnt
- ✅ Leere Eingabe bei Farbe/Typ abgelehnt
- ✅ Löschen bei leerer Liste gibt freundliche Meldung ohne Absturz
- ✅ Ungültiger Index beim Löschen löst erneute Abfrage aus
- ✅ Waschvorgang starten bei leerer Liste zeigt Hinweismeldung
- ✅ Waschvorgang starten wenn bereits läuft gibt Hinweis
- ✅ Waschvorgang stoppen wenn inaktiv gibt Hinweis
- ✅ Thread-Sicherheit durch `Collections.synchronizedList()`

### Fehlermeldungen

```
Fehler: Bitte geben Sie eine gültige Zahl ein.
Fehler: Die Zahl muss zwischen 1 und 6 liegen.
Ungültige Eingabe: Nur Buchstaben erlaubt!
Fehler: Bitte eine gültige Zahl eingeben!
Keine Autos gespeichert – nichts zu löschen.
Löschen abgebrochen.
Keine Autos in der Warteschlange.
Der Waschvorgang läuft bereits.
Kein aktiver Waschvorgang zum Stoppen.
```

---

## 📚 Verwendete Konzepte (Schulstoff)

| Konzept                      | Verwendung im Projekt                                              |
|------------------------------|--------------------------------------------------------------------|
| **Klassen & Objekte**        | `t_Auto`, `t_Warteschlange`, `Main`                               |
| **Konstruktoren**            | `t_Auto()` Default + parameterisierter Konstruktor                |
| **Kapselung**                | Private Felder mit Getter/Setter-Methoden in `t_Auto`             |
| **Vererbung**                | `t_Warteschlange extends Thread`                                  |
| **ArrayList / Collections**  | `synchronizedList<t_Auto>` speichert alle Autos zur Laufzeit      |
| **Threads**                  | `t_Warteschlange` als eigenständiger Wasch-Thread                 |
| **Schleifen (while)**        | Hauptmenüschleife, Eingabevalidierungsschleifen                   |
| **Switch-Anweisung**         | Menüoptionen-Routing (Fälle 1–6)                                  |
| **If / Try-Catch**           | Eingabevalidierung, `NumberFormatException`-Behandlung            |
| **Eigene Exception**         | `InvalidInputException` für ungültige Buchstabeneingaben          |
| **Statische Methoden**       | Alle Methoden und Zustände in `Main` sind `static`                |
| **String-Methoden**          | `matches()`, `trim()`, `toUpperCase()`, `isBlank()`               |
| **Regex**                    | Buchstabenvalidierung mit `^[a-zA-ZäöüÄÖÜß]+$`                   |
| **printf / format**          | Ausgerichtete Listenausgabe mit `%-15s`                           |
| **Override**                 | `toString()` in `t_Auto` für Listenansicht                        |

---

## 📊 Methodenkomplexität

| Methode             | Zeitkomplexität | Anmerkungen                                          |
|---------------------|-----------------|------------------------------------------------------|
| `add()`             | O(1)            | `ArrayList.add()` hängt ans Ende an                  |
| `delete()`          | O(n)            | `ArrayList.remove(index)` verschiebt Elemente        |
| `alleAnzeigen()`    | O(n)            | Vollständige Listendurchquerung                       |
| `startWaschen()`    | O(1)            | Nur Thread-Zustandsprüfung und Start                 |
| `stopWaschen()`     | O(1)            | `interrupt()` auf laufendem Thread                   |
| `validateInput()`   | O(n)            | Regex-Matching über Eingabelänge n                   |

---

## ✅ Verwendungs-Checkliste

- [ ] Java 8+ ist installiert
- [ ] Alle vier Dateien (`t_Auto.java`, `t_Warteschlange.java`, `InvalidInputException.java`, `Main.java`) sind vorhanden
- [ ] Kompilierung erfolgreich (`javac`)
- [ ] Programm startet ohne Fehler
- [ ] Auto kann mit gültiger Farbe, Typ und Kennzeichen hinzugefügt werden
- [ ] Ungültige Eingaben (Zahlen, Sonderzeichen) werden abgelehnt und erneut abgefragt
- [ ] Alle Autos werden korrekt mit Option 3 angezeigt
- [ ] Löschen funktioniert mit Bestätigung (j/n)
- [ ] Waschvorgang startet mit Option 4 als separater Thread
- [ ] Waschvorgang stoppt sauber mit Option 5
- [ ] Programm beendet sich sauber mit Option 6

---

## 🔧 Fehlerbehebung

### Kompilierfehler: `cannot find symbol`

```bash
# Stelle sicher, dass alle Dateien im gleichen Verzeichnis liegen
javac t_Auto.java t_Warteschlange.java InvalidInputException.java Main.java
java Main
```

### `IllegalThreadStateException` beim Starten

Tritt auf, wenn `start()` auf einem bereits laufenden oder beendeten Thread aufgerufen wird. `startWaschen()` prüft den Thread-Zustand und erstellt bei Bedarf automatisch einen neuen Thread.

### `ConcurrentModificationException`

Tritt auf, wenn Main-Thread und Wasch-Thread gleichzeitig auf die Liste zugreifen ohne Synchronisierung. Durch `Collections.synchronizedList()` wird dies verhindert.

### Waschvorgang stoppt nicht sofort

`interrupt()` signalisiert dem Thread nur, dass er stoppen soll. Der Thread beendet sich beim nächsten Schleifendurchlauf oder wenn `Thread.sleep()` unterbrochen wird – maximal nach 4 Sekunden.

---

## 📄 Projektstruktur

```
AutowaschanlageProjekt/
│
├── src/
│   ├── t_Auto.java               # Datenmodell – Felder, Getter/Setter, printAuto()
│   ├── t_Warteschlange.java      # Thread – Waschlogik alle 4 Sekunden
│   ├── InvalidInputException.java # Eigene Exception für Eingabevalidierung
│   └── Main.java                 # UI & Programmablauf – Menü, add, delete, waschen
│
└── README.md
```

---

## 📜 Lizenz

```
Schulprojekt – JAVA Anwendung
Nicht für kommerzielle Nutzung bestimmt
Frei für Bildungszwecke verfügbar
```

---

**Version:** 2.0 | **Status:** ✅ Produktionsreife | **BFI-Leoben 2026**