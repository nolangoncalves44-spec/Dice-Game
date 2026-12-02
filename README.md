# LINA 10 000

Jeu de dés du 10 000 en 3D (contre des amis ou l'IA), installable sur téléphone et PC (PWA), hors ligne, sans store.

## Mise en ligne (une seule fois)
1. Settings > Pages > Source : "Deploy from a branch", branche `main`, dossier `/ (root)` > Save.
2. Attendre 1 à 2 min, puis ouvrir https://nolangoncalves44-spec.github.io/Dice-Game/ (respecter les majuscules).
3. Sur le téléphone (Chrome) : menu > "Installer l'application" ou "Ajouter à l'écran d'accueil".

## Mise à jour
1. Modifier `index.html` (et `APP_VERSION` dedans).
2. Changer `VERSION` dans `sw.js` (ex. 1.1.0 vers 1.1.1). Obligatoire, sinon le téléphone garde l'ancienne version.
3. Déposer les fichiers modifiés sur GitHub.
4. À la prochaine ouverture, le jeu affiche "Nouvelle version disponible". Un toucher recharge le jeu.

Les réglages restent sur le téléphone (stockage du site) et ne sont pas touchés par les mises à jour.
