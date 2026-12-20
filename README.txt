Server Blocker 1.2.0 – lokale Listenvariante

Diese Variante speichert eine persönliche Serverliste. Sie verhindert keine
Verbindungen und enthält keine Netzwerk-Abfangfunktion.

Minecraft 1.21.4, Fabric Loader, Fabric API und Java 21 werden benötigt.

Bauen mit installiertem Gradle 8.12 und Java 21:
  gradle build
Die Haupt-JAR liegt danach unter build/libs/serverblocker-1.2.0.jar.
Die Datei mit -sources ist keine installierbare Mod.

Alternativ buildme.bat unter Windows oder bash buildme.sh unter Linux/macOS
starten. Die Skripte laden Gradle bei Bedarf aus dem Internet herunter.

GitHub Actions kann den Build über den Workflow build ausführen.
Das Artefakt serverblocker-mod herunterladen und entpacken.

Die Haupt-JAR zusammen mit Fabric API in den mods-Ordner der Instanz legen.
Im Hauptmenü öffnet „Server blockieren“ die lokale Liste. Adressen können
hinzugefügt und wieder entfernt werden. Gespeichert wird in
config/serverblocker-local.json. Die Liste dient als Erinnerung.
