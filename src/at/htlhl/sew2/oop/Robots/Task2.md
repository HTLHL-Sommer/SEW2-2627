# Roboter-Upgrade (Teil 1)

**Themen:** Methoden-Überladung, Konstruktor-Überladung, Konstruktorverkettung (`this(...)`)

---

## Ausgangslage

Verwende deine bestehenden Klassen `Robot` & `RobotGame` aus dem Package `at.htlhl.sew2.oop.robots`.

---

## Aufgabenstellung

### Aufgabe 1: Methoden-Überladung (`charge()` & `move()`)

Erstelle neue Methoden für die Klasse `Robot`, und überlade sie, sodass sie mit unterschiedlichen Parametern aufgerufen
werden können:

1. **`charge()` überladen:**
    * `public void charge()`
      Lädt den Roboter komplett auf (`100` Energie).
    * `public void charge(int amount)`
      Erhöht die aktuelle Energie um `amount`. Nutze intern `setEnergy(...)`, damit der gültige Wertebereich (`0` bis
      `100`) eingehalten wird.
    * `public void charge(String batteryType)`
      Akzeptiert einen Batterietyp als Text (Groß-/Kleinschreibung egal, z. B. mit `.toLowerCase()`):
        * `"small"` → +20 Energie
        * `"medium"` → +50 Energie
        * `"large"` → +100 Energie
        * Bei unbekanntem Text passiert nichts (optional: Konsolenausgabe `"Unbekannter Batterietyp"`).
        * Rufe innerhalb dieser Methode `charge(int amount)` auf.

2. **`move()` überladen:**
    * `public void move()`  
      Bewegt den Roboter um **1 Schritt** nach vorne (ruft intern `move(1)` auf).
    * `public void move(int steps)`  
      Ein Schritt kostet **10 Energiepunkte** (`steps * 10`). Der Roboter bewegt sich nur, wenn `steps > 0`,
      `canWalk == true` und `energy >= steps * 10` ist.
        * *Erfolg:* Energie reduzieren und `"Roboter [Farbe] geht [steps] Schritt(e). Restenergie: [energy]"` ausgeben.
        * *Sonst:* `"Roboter [Farbe]: Bewegung nicht möglich!"` ausgeben.

---

### Aufgabe 2: Konstruktor-Überladung

Aktuell lässt sich ein `Robot`-Objekt nur mit allen drei Parametern erzeugen. Erweitere die Klasse `Robot` um zwei
weitere überladene Konstruktoren (schreibe die Attribut-Zuweisungen zunächst noch klassisch aus):

1. **Standard-Konstruktor (`public Robot()`):**
    * Setzt die Farbe auf `"grey"`, die Energie auf `100` (über `setEnergy(...)`) und `canWalk` auf `false`.
2. **Weiterer Konstruktor (`public Robot(String color, int energy)`):**
    * Setzt die übergebene Farbe und Energie (über `setEnergy(...)`) und setzt `canWalk` standardmäßig auf `true`.

---

### Aufgabe 3: Refactoring auf Konstruktorverkettung (`this(...)`)

In Aufgabe 2 ist dir vermutlich aufgefallen, dass sich die Initialisierungslogik (`this.color = ...`, `setEnergy(...)`)
in den drei Konstruktoren wiederholt.

1. Baue die beiden neuen Konstruktoren aus Aufgabe 2 so um, dass sie **keine eigenen Attribut-Zuweisungen** mehr
   enthalten, sondern stattdessen mittels **Konstruktorverkettung (Constructor Chaining)** (`this(...)`) den
   bestehenden Hauptkonstruktor `public Robot(String color, int energy, boolean canWalk)` aufrufen.
2. Achte darauf, dass `this(...)` immer die **allererste Anweisung** im Konstruktor sein muss.

---

### Aufgabe 4: Testen in `RobotGame`

Passe deine `main`-Methode in `RobotGame.java` an, und teste alle neuen Funktionen systematisch:

1. Erzeuge mindestens **drei Roboter** – jeweils einen mit jedem der drei Konstruktoren.
2. Teste `move()` und `move(int steps)` sowohl mit einem laufenden als auch mit einem stationären Roboter (
   `canWalk = false`), sowie bei zu niedriger Energie.
3. Lade einen entladenen Roboter schrittweise über `charge(15)`, `charge("medium")` und `charge()` wieder auf, und gib
   den jeweiligen Energiestand über `IO.println(...)` aus.
