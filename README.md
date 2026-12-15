<p align="center">
  <img src="assets/icon.svg" width="84" height="84" alt="QuickPower logo" />
</p>

<h1 align="center">QuickPower</h1>

<p align="center">
  Native Android app (Kotlin + Jetpack Compose) that opens the system's native power menu without using the physical power button.<br />
  <em><a href="#français">Version française ci-dessous</a></em>
</p>

## Why

Created after my phone's physical power button came off, to keep a fast, lightweight way to shut down or restart the device without relying on third-party apps.

## Features

- **App icon**: opens the native system power menu (`GLOBAL_ACTION_POWER_DIALOG`).
- **1×1 widget**: direct home-screen shortcut without launching an activity.
- **Quick Settings tile**: accessible from the Quick Settings panel.
- **Privacy-first**: no internet permission, `canRetrieveWindowContent="false"`.

## Requirements

- **Android** 10 or higher (`minSdk = 29`, `targetSdk = 36`)
- **JDK 17**
- **Android SDK 36** (or **Android Studio**)
- **ADB** with USB debugging enabled on the device

## Build & Install

### Command line (recommended for Release build)

```powershell
# Windows (PowerShell)
.\gradlew.bat assembleRelease
adb install -r app\build\outputs\apk\release\app-release.apk
```

```bash
# macOS / Linux
./gradlew assembleRelease
adb install -r app/build/outputs/apk/release/app-release.apk
```

### Android Studio

1. Open the `QuickPower` folder in Android Studio.
2. Select the USB-connected device.
3. Click **Run** (or select the `release` variant in *Build Variants* for the R8-optimized build).

## First-Time Setup

1. Open **QuickPower** and tap **Activer l'accessibilité**.
2. Enable **QuickPower** in **Accessibility → Downloaded / Installed apps**.
3. Once enabled, tapping the app icon, the 1×1 widget, or the Quick Settings tile opens the native power menu directly.

## Troubleshooting

- **"Restricted setting" / "App was denied access" (Android 13+)**: if the Accessibility toggle is blocked, tap **QuickPower** once in Accessibility, then open **App info** → `⋮` (top right) → **Allow restricted settings**, and enable Accessibility again. On Samsung One UI, if `⋮` does not appear, check that **Auto Blocker** is off in *Security and privacy*.
- **Service stops working in the background**: some skins (such as Infinix XOS) aggressively stop background services. Set **QuickPower** battery usage to **Unrestricted / Not optimized** in App info.

## License

Licensed under the [MIT License](LICENSE).

---

## Français

Application Android native (Kotlin + Jetpack Compose) qui ouvre directement le menu d'alimentation natif du téléphone sans utiliser le bouton physique Power.

### Pourquoi cette application

Créée après le décrochage du bouton physique Power de mon téléphone, pour garder un moyen simple et rapide d'éteindre ou de redémarrer l'appareil sans passer par une application tierce.

### Fonctionnalités

- **Icône d'application** : ouvre le menu d'alimentation natif du système (`GLOBAL_ACTION_POWER_DIALOG`).
- **Widget 1×1** : raccourci direct sur l'écran d'accueil sans lancer d'activité.
- **Tuile rapide** : accès depuis le panneau des paramètres rapides.
- **Respect de la vie privée** : aucune permission Internet, `canRetrieveWindowContent="false"`.

### Prérequis

- **Android** 10 ou supérieur (`minSdk = 29`, `targetSdk = 36`)
- **JDK 17**
- **Android SDK 36** (ou **Android Studio**)
- **ADB** avec le débogage USB activé sur le téléphone

### Compilation et installation

#### Via terminal (recommandé pour le build Release)

```powershell
# Windows (PowerShell)
.\gradlew.bat assembleRelease
adb install -r app\build\outputs\apk\release\app-release.apk
```

```bash
# macOS / Linux
./gradlew assembleRelease
adb install -r app/build/outputs/apk/release/app-release.apk
```

#### Via Android Studio

1. Ouvrir le dossier `QuickPower` dans Android Studio.
2. Sélectionner le téléphone branché en USB.
3. Lancer **Run** (ou sélectionner la variante `release` dans *Build Variants* pour la version optimisée R8).

### Première configuration sur le téléphone

1. Ouvrir **QuickPower** et appuyer sur **Activer l'accessibilité**.
2. Activer **QuickPower** dans **Accessibilité → Applications téléchargées / installées**.
3. Une fois activé, chaque clic sur l'icône, le widget 1×1 ou la tuile rapide ouvre directement le menu d'alimentation natif.

### Problèmes courants

- **« Paramètre restreint » / « App was denied access » (Android 13+)** : si l'activation est bloquée, appuyer une première fois sur **QuickPower** dans *Accessibilité*, puis aller dans **Infos de l'application** → `⋮` (en haut à droite) → **Autoriser les paramètres restreints**, et retourner activer le service. Sur Samsung One UI, si `⋮` n'apparaît pas, vérifier que le **Bloqueur automatique** est désactivé dans *Sécurité et confidentialité*.
- **Le service se coupe en arrière-plan** : certaines surcouches (comme Infinix XOS) arrêtent les services en arrière-plan. Régler l'utilisation de la batterie de **QuickPower** sur **Non optimisée / Sans restriction** dans les infos de l'application.

### Licence

Distribué sous [licence MIT](LICENSE).
