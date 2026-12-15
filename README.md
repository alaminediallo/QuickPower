# QuickPower

Application Android native (Kotlin + Jetpack Compose) qui ouvre directement le menu d'alimentation natif du téléphone sans utiliser le bouton physique Power.

## Fonctionnalités

- **Icône d'application** : ouvre le menu d'alimentation natif du système (`GLOBAL_ACTION_POWER_DIALOG`).
- **Widget 1×1** : raccourci direct sur l'écran d'accueil sans lancer d'activité.
- **Tuile rapide** : accès depuis le panneau des paramètres rapides.
- **Respect de la vie privée** : aucune permission Internet, `canRetrieveWindowContent="false"`.

## Prérequis

- **Android** 10 ou supérieur (`minSdk = 29`, `targetSdk = 36`)
- **JDK 17**
- **Android SDK 36** (ou **Android Studio**)
- **ADB** avec le débogage USB activé sur le téléphone

## Compilation et installation

### Via terminal (recommandé pour le build Release)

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

### Via Android Studio

1. Ouvrir le dossier `QuickPower` dans Android Studio.
2. Sélectionner le téléphone branché en USB.
3. Lancer **Run** (ou sélectionner la variante `release` dans *Build Variants* pour la version optimisée R8).

## Première configuration sur le téléphone

1. Ouvrir **QuickPower** et appuyer sur **Activer l'accessibilité**.
2. Activer **QuickPower** dans *Accessibilité → Applications téléchargées*.
   - Sur Android 13+, si le bouton est bloqué (*Paramètre restreint*), ouvrir **Infos de l'application** → `⋮` → **Autoriser les paramètres restreints**, puis revenir activer le service.
3. Une fois activé, chaque clic sur l'icône, le widget 1×1 ou la tuile rapide ouvre directement le menu d'alimentation natif.
