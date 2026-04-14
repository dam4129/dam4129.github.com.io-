# Sky Dasher (Android)

Mini jeu Android en **Kotlin + Jetpack Compose** avec une boucle de gameplay rapide (esquive d'obstacles), un scoring infini et une monétisation pub pensée pour rester non invasive.

## Concept de jeu
- Tu contrôles un vaisseau en glissant le doigt horizontalement.
- Des astéroïdes tombent en continu.
- Le score augmente automatiquement avec le temps de survie.
- Partie courte, rythme rapide, rejouabilité élevée (objectif: battre ton record).

## Boucle addictive (sans manipulation toxique)
- Sessions courtes (20s à 2min)
- Montée de tension progressive
- Feedback immédiat (score, vies, message)
- Seconde chance via pub récompensée uniquement pour les bonnes parties

## Publicités non invasives
- **Bannière discrète** en bas de l'écran.
- **Interstitial optionnelle** via bouton explicite “soutenir le jeu”.
- **Rewarded ad** seulement quand le joueur a fait une bonne partie et veut continuer.
- Aucun affichage pub forcé en plein milieu de l'action.

## IDs pub
Le projet utilise par défaut les IDs de test Google AdMob.
Avant publication, remplace:
- `admobAppId`
- `ADMOB_BANNER_ID`
- `ADMOB_INTERSTITIAL_ID`
- `ADMOB_REWARDED_ID`

Dans `app/build.gradle.kts`.

## Lancer le projet
1. Ouvre le dossier dans Android Studio.
2. Laisse Gradle synchroniser.
3. Lance sur un émulateur Android API 24+.

## Idées d'évolution
- Pouvoirs temporaires (slow motion, shield)
- Missions quotidiennes
- Classement local / online
- Skins du vaisseau
- Économie soft (pièces gagnées en jeu)
