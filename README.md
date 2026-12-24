# Short my Links!

*[Deutsch](README.de.md)*

An Android app that shortens links right from the **share menu**, without opening an app.

1. Share a link from any app (browser, YouTube, …).
2. Pick **Share short** in the share menu.
3. The link is shortened, and the share menu opens again with the short link, ready for your messenger, mail, …

**Share short …** first asks which service to use.
Chrome-based browsers (Chrome, Cromite, …) first show their own short share menu – tap **More** there to get the Android share menu.
If the shared text contains more than the link, only the link is replaced; the rest of the text stays.

## Services

No account and no API key needed:

| Service | Example |
|---|---|
| [is.gd](https://is.gd) (default) | `https://is.gd/abc123` |
| [v.gd](https://v.gd) | `https://v.gd/abc123` |
| [TinyURL](https://tinyurl.com) | `https://tinyurl.com/abc123` |
| [da.gd](https://da.gd) | `https://da.gd/abc` |

Open the app for a short guide and to choose the default service.

## Privacy

The app has no tracking, no ads and stores nothing but your default service.
To shorten a link, the original link is sent to the chosen service. Their privacy policy applies.
The only permission is **Internet**, which is needed to reach the service.

## Install

<!-- Uncomment once the app is listed there:
<a href="https://f-droid.org/packages/eu.jakobit.shortmylinks/"><img src=".github/badge_fdroid.png" alt="Get it on F-Droid" height="48"></a>
<a href="https://apt.izzysoft.de/fdroid/index/apk/eu.jakobit.shortmylinks"><img src=".github/badge_izzyondroid.png" alt="Get it on IzzyOnDroid" height="48"></a>
-->
<a href="https://apps.obtainium.imranr.dev/redirect?r=obtainium://app/%7B%22id%22%3A%22eu.jakobit.shortmylinks%22%2C%22url%22%3A%22https%3A%2F%2Fgithub.com%2Fjakobitoue%2Fshort-my-links%22%2C%22author%22%3A%22jakobitoue%22%2C%22name%22%3A%22Short%20my%20Links%21%22%7D"><img src=".github/badge_obtainium.png" alt="Get it on Obtainium" height="48"></a>

With [Obtainium](https://github.com/ImranR98/Obtainium) the app updates itself from the GitHub releases.
Or download the APK from [Releases](../../releases) and open it on your phone
(allow installing from this source when Android asks). Requires Android 8.0 or newer.

## Build

Android Studio, or on the command line:

```sh
./gradlew assembleFossDebug
```

The APK ends up in `app/build/outputs/apk/foss/debug/`. Gradle needs Java 17–23.
Two flavors: `foss` (GitHub/IzzyOnDroid, with Ko-fi button) and `play` (Google Play, no donation link) – otherwise identical.

## Support

If the app saves you some taps: ☕ [Buy me a coffee on Ko-fi](https://ko-fi.com/jakobit)
or use the **Sponsor** button on GitHub. Thank you!

## Privacy

See [PRIVACY.md](PRIVACY.md).

## License

[GPL-3.0](LICENSE) – © Jakob IT OÜ
