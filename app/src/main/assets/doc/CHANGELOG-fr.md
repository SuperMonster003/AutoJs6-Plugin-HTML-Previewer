******

### Historique des versions

******

# v1.1.9

###### 2026/12/01

* `Correctif` Lorsque l'apparence du plugin diffère de celle du système (par exemple un système clair et le plugin qui suit un AutoJs6 sombre), l'écran de démarrage d'un démarrage à froid s'affichait d'abord dans le mode du système, puis basculait vers l'apparence du plugin. Le plugin indique désormais son apparence au système, si bien que sur Android 12 et versions ultérieures, à partir du deuxième lancement après l'installation, l'écran de démarrage l'utilise d'emblée (sur Android 11 et versions antérieures, l'écran de démarrage suit toujours le système)

# v1.1.8

###### 2026/11/20

* `Amélioration` L'historique des versions est désormais une page à part au lieu d'une boîte de dialogue affichant le texte brut, et se développe ou se réduit par version: une version réduite affiche sa date et le nombre d'entrées par catégorie, une version développée ne nomme chaque catégorie qu'une fois; toutes les versions peuvent être développées ou réduites d'un coup, la plus récente s'ouvre développée et le sous-titre affiche le nom du plugin
* `Amélioration` Réécriture des instructions affichées dans le Centre des plugins en quatre parties: prise en main, fonctionnalités principales, prérequis et questions fréquentes
* `Dépendance` Ajout de Jetpack Compose BOM 2026.09.00 (page Historique des versions)
* `Dépendance` Mise à niveau des plugins de compilation partagés version 1.9.0 -> 1.9.1

# v1.1.7

###### 2026/11/18

* `Amélioration` Icône du plugin redessinée en un motif monochrome sur fond transparent, bien lisible avec les thèmes clair et sombre

# v1.1.6

###### 2026/11/08

* `Amélioration` Dans l'interface en anglais, l'action du menu de fichier s'appelle désormais "Preview HTML" au lieu de reprendre le nom du menu de premier niveau "HTML Previewer"

# v1.1.5

###### 2026/11/07

* `Amélioration` Dans le menu de fichier d'AutoJs6 6.8.1 et versions ultérieures, "Prévisualiser HTML" se trouve dans le menu de premier niveau "HTML Previewer" (inchangé dans les versions antérieures d'AutoJs6)

# v1.1.4

###### 2026/11/04

* `Amélioration` Les icônes des informations d'application Android utilisent les illustrations et les fonds clairs et sombres d'Icon Studio, en conservant les images transparentes du centre de plugins et les choix du lanceur

# v1.1.3

###### 2026/09/19

* `Correctif` Les couleurs des barres de statut et de navigation suivent le fond de la page dès son affichage, sans attendre la fin du chargement de JavaScript
* `Correctif` Avertissements de lecture SDK XML v4 avec AGP 9.1 et contrôles d'alignement natif des APK déclenchés par erreur lors de l'assemblage des tests unitaires JVM, avec les plugins de compilation partagés 1.8.3

# v1.1.2

###### 2026/09/16

* `Amélioration` Après compileSdk, targetSdk passe à 37 (Android 17) ; le comportement du plugin ne dépend pas de la nouvelle cible

# v1.1.1

###### 2026/09/15

* `Amélioration` compileSdk passe à 37 (Android 17) ; targetSdk reste à 36 jusqu'à la vérification du comportement dépendant de la cible

# v1.1.0

###### 2026/09/13

* `Fonctionnalité` Historique local accessible depuis l'interface, avec traductions et repli en anglais
* `Correctif` L’aperçu statique et le client HTTPS contrôlé valident les adresses DNS publiques, les fixent pour la connexion et revérifient chaque redirection. Le réglage des ressources contrôle ce client, limité à GET et HEAD.
* `Correctif` Activez uniquement pour le document actuel de confiance. WebRTC et certaines API peuvent communiquer hors du réglage des ressources. Chaque nouvel aperçu désactive les scripts.
* `Correctif` Conserver HTTP 206 et les autres codes de succès lors du chargement des ressources distantes
* `Amélioration` Vérification de la signature complète, des APK attendus et de la reproductibilité de la documentation
* `Dépendance` Ajout de OkHttp 4.12.0 pour le chargement contrôlé des ressources HTTPS

# v1.0.1

###### 2026/09/11

* `Fonctionnalité` Les scripts sont désactivés par défaut. Pour un fichier HTML ordinaire complet et fiable, activez le mode interactif dans les paramètres pour JavaScript, les boutons, WebGL et le stockage local. MHTML, HTML tronqué, code source et export PDF gardent les scripts désactivés.
* `Correctif` Échec possible de l'activation du plugin dans le centre de plugins
* `Correctif` Correction du rejet du protocole du bouton principal et des plantages des paramètres; apparence AutoJs6, couleurs des barres et contrôles monochromes synchronisés
* `Amélioration` Nom et description du plugin allégés, documentation utilisateur plus lisible
* `Amélioration` La vérification de compilation rejette les dépendances natives involontaires et produit un rapport JSON

# v1.0.0

###### 2026/08/06

* `Fonctionnalité` Première version: une action de menu `Prévisualiser HTML` pour les fichiers HTML dans le gestionnaire de fichiers d'AutoJs6 (ID de plugin `html-previewer`)
* `Fonctionnalité` Visionneuse sécurisée: scripts, cadres, objets intégrés et envois de formulaires supprimés avant l'affichage, entièrement en lecture seule et sans jamais exécuter JavaScript
* `Fonctionnalité` Chargement des ressources: prend en charge les styles de la page, les ressources locales voisines du fichier et les images web HTTPS selon des règles contrôlées, toutes les autres requêtes étant bloquées
* `Fonctionnalité` Confort de lecture: thème clair/sombre automatique, zoom par pincement, actualisation, mode plein écran et réglage `Démarrer en mode plein écran`
* `Fonctionnalité` Limites de sécurité: seule l'autorisation temporaire de lecture accordée par l'hôte est acceptée, chaque fichier est plafonné à 8 MB, et les noms de fichiers comme les chemins de ressources sont strictement validés
* `Fonctionnalité` Multilingue: interface, instructions, README et changelog en 10 langues
