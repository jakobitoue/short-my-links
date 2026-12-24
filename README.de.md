# Short my Links!

*[English](README.md)*

Android-App, die Links direkt aus dem **Teilen-Menü** kürzt, ohne eine App zu öffnen.

1. In einer beliebigen App (Browser, YouTube, …) einen Link teilen.
2. Im Teilen-Menü **Kurz teilen** wählen.
3. Der Link wird gekürzt und das Teilen-Menü geht mit dem kurzen Link wieder auf, bereit für Messenger, Mail, …

**Kurz teilen …** fragt vorher, welcher Dienst genommen wird.
Chrome-basierte Browser (Chrome, Cromite, …) zeigen zuerst ein eigenes, kurzes Teilen-Menü – dort auf **Mehr** tippen, dann kommt das Android-Teilen-Menü.
Steht neben dem Link noch Text, wird nur der Link ersetzt; der übrige Text bleibt.

## Dienste

Ohne Konto und ohne API-Key:

| Dienst | Beispiel |
|---|---|
| [is.gd](https://is.gd) (Standard) | `https://is.gd/abc123` |
| [v.gd](https://v.gd) | `https://v.gd/abc123` |
| [TinyURL](https://tinyurl.com) | `https://tinyurl.com/abc123` |
| [da.gd](https://da.gd) | `https://da.gd/abc` |

Beim Öffnen der App gibt es eine kurze Anleitung und die Wahl des Standard-Dienstes.

## Datenschutz

Die App enthält kein Tracking und keine Werbung und speichert nur den gewählten Standard-Dienst.
Zum Kürzen geht der Original-Link an den gewählten Dienst; dort gilt dessen Datenschutzerklärung.
Einzige Berechtigung ist **Internet**, um den Dienst zu erreichen.

## Installieren

<!-- Uncomment once the app is listed there:
<a href="https://f-droid.org/packages/eu.jakobit.shortmylinks/"><img src=".github/badge_fdroid.png" alt="Get it on F-Droid" height="48"></a>
<a href="https://apt.izzysoft.de/fdroid/index/apk/eu.jakobit.shortmylinks"><img src=".github/badge_izzyondroid.png" alt="Get it on IzzyOnDroid" height="48"></a>
-->
<a href="https://apps.obtainium.imranr.dev/redirect?r=obtainium://app/%7B%22id%22%3A%22eu.jakobit.shortmylinks%22%2C%22url%22%3A%22https%3A%2F%2Fgithub.com%2Fjakobitoue%2Fshort-my-links%22%2C%22author%22%3A%22jakobitoue%22%2C%22name%22%3A%22Short%20my%20Links%21%22%7D"><img src=".github/badge_obtainium.png" alt="Über Obtainium installieren" height="48"></a>

Mit [Obtainium](https://github.com/ImranR98/Obtainium) aktualisiert sich die App automatisch aus den GitHub-Releases.
Oder die APK unter [Releases](../../releases) herunterladen und auf dem Handy öffnen
(Android fragt, ob aus dieser Quelle installiert werden darf). Ab Android 8.0.

## Bauen

Mit Android Studio oder auf der Kommandozeile:

```sh
./gradlew assembleFossDebug
```

Die APK liegt danach in `app/build/outputs/apk/foss/debug/`. Gradle braucht Java 17–23.
Zwei Varianten: `foss` (GitHub/IzzyOnDroid, mit Ko-fi-Knopf) und `play` (Google Play, ohne Spendenlink) – sonst identisch.

## Unterstützen

Wenn dir die App ein paar Klicks spart: ☕ [Spendier mir einen Kaffee auf Ko-fi](https://ko-fi.com/jakobit)
oder über den **Sponsor**-Knopf auf GitHub. Danke!

## Datenschutzerklärung

Siehe [PRIVACY.md](PRIVACY.md#datenschutzerklärung--short-my-links).

## Lizenz

[GPL-3.0](LICENSE) – © Jakob IT OÜ
