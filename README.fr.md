# TKey

[🇻🇳 Tiếng Việt](README.vi.md) · [🇬🇧 English](README.md) · [🇨🇳 中文](README.zh.md) · [🇷🇺 Русский](README.ru.md) · 🇫🇷 **Français** · [🇩🇪 Deutsch](README.de.md) · [🇺🇦 Українська](README.uk.md) · [🇨🇿 Čeština](README.cs.md) · [🇯🇵 日本語](README.ja.md) · [🇰🇷 한국어](README.ko.md) · [🇰🇭 ខ្មែរ](README.km.md) · [🇱🇦 ລາວ](README.lo.md) · [🇮🇳 हिन्दी](README.hi.md) · [🇮🇳 தமிழ்](README.ta.md) · [🇧🇾 Беларуская](README.be.md)

> 🪟 Sous Windows, les drapeaux peuvent s’afficher sous forme de lettres (VN, GB). Corrigez cela avec [Flag Emoji for Windows Pro](https://github.com/tuannvbg/flag-emoji-for-windows-pro).

**TKey** est un clavier vietnamien pour Android, une branche indépendante de Tuấn Nguyễn ([@tuannvbg](https://github.com/tuannvbg)) fondée sur [Vikey](https://vikey.app) de Tony Dinh, lui-même basé sur OpenKey de Tuyen Mai.

La base vient de l'équipe Vikey et OpenKey : moteur de frappe, suggestions de mots, modèles de langue, clavier emoji, dispositions adaptées au champ de saisie et coin VI/EN. En décembre 2026, cette équipe a terminé la mise à niveau vers iOS : modèles de suggestion, géométrie et couleurs du clavier, grille d'emoji et vérification orthographique du vietnamien.

TKey commence le 20 décembre 2026. Son premier correctif de comportement empêche le passage au vietnamien lorsque l'interrupteur est désactivé ; depuis, il ajoute notes, raccourcis, apprentissage des mots, thèmes de couleurs, VNI en plus de Telex, leçons de frappe, effets de fêtes et une interface en 15 langues, tout en gardant le moteur rapide et léger de Vikey.

<p align="center"><img src="docs/images/02-strip-emoji.jpg" width="300" alt="TKey"></p>

<p align="center">
  <img src="readme_images/style-1-en-telex.jpg" width="180" alt="English Telex">
  <img src="readme_images/style-2-menu.jpg" width="180" alt="Menu">
  <img src="readme_images/style-3-vni-switches-to-vi.jpg" width="180" alt="VNI switches to Vietnamese">
  <img src="readme_images/style-4-typing-vietnamese.jpg" width="180" alt="Typing Vietnamese">
</p>


✨ Ce que TKey ajoute

- Telex, VNI et Telex + VNI, avec accent automatique en option
- Suggestions de mots, de phrases et d'expressions ; apprentissage de vos mots
- 10 thèmes de couleurs, rangée de chiffres, mode une main, 5 tailles de clavier
- Notes, historique du presse-papiers et raccourcis avec {date} {time} {clip}
- Clavier emoji, visualisation de frappe et effets de fêtes du calendrier lunaire
- Leçons de frappe vietnamienne et interface en 15 langues

## 🤝 TKey et Vikey

- **Vikey** est conçu et développé par Tony Dinh, à partir du projet open source **OpenKey** de Tuyen Mai.
- **TKey** est une branche indépendante de Tuấn Nguyễn construite sur Vikey : le développement Android est assuré par Tuấn Nguyễn, et les nouvelles fonctions sont créées en vibe-coding avec Perplexity AI.
- TKey n’est pas affilié aux auteurs de Vikey et ne remplace pas Vikey. Les deux applications s’installent côte à côte (TKey a son propre identifiant d’application, `io.github.tuannvbg.tkey`).
- Si vous voulez l’application d’origine, utilisez Vikey sur [vikey.app](https://vikey.app).

<!-- who-did-what -->

### Qui a fait quoi

Vous pouvez le vérifier dans l’historique git : le dernier commit de Vikey avant le début de TKey est `ccfce22` ; tout ce qui suit est TKey.

**Hérité de Vikey**

- Moteur de saisie avec Telex et Simple Telex
- Bascule automatique anglais/vietnamien et « anglais pour le web et l’e-mail »
- Vérification orthographique, restitution de la touche si le mot est invalide, placement moderne des tons (hoà/hòa)
- Suggestions de mots, correction automatique, majuscules automatiques
- Retour haptique et point par double espace
- Gestion du teencode, du code et de l’argot ; panneau d’emojis avec recherche bilingue

**Ajouté par TKey**

- Notes, historique du presse-papiers, raccourcis de texte
- Emojis dans la barre de suggestions, suggestions d’expressions, mots appris, calculatrice, outil majuscules/minuscules et diacritiques
- Modes de saisie VNI et mixte, leçons de saisie, salle d’essai, accent circonflexe automatique (expérimental)
- Thèmes, rangée de chiffres, rangée développeur, taille des touches, mode une main
- Touche à côté de la barre d’espace (Vikey n’avait que « changer de clavier » ; TKey ajoute le point, les réglages de TKey, les notes), sons des touches et ressenti de frappe
- Effets de frappe, effets saisonniers, fêtes et feux d’artifice
- Applications où TKey est désactivé, langue par application, export et import JSON
- 15 langues d’interface, aucune permission Internet

## 💡 Pourquoi TKey

J’utilise Vikey tous les jours et je voulais quelques fonctions de plus directement sur le clavier : des notes rapides, un retour sur ce que je viens de copier, des raccourcis pour les phrases que j’emploie souvent, et des suggestions d’emoji. TKey a été créé pour répondre à ces besoins.

## 🤖 Créé par vibe-coding

TKey est créé en vibe-coding : un ancien programmeur professionnel, nouveau en Kotlin, a décrit les idées et la logique, testé sur un vrai appareil et corrigé les bugs, tandis que [Perplexity AI](https://www.perplexity.ai) a écrit le code, sur la base de Vikey de Tony Dinh. J’encourage chacun à essayer le vibe-coding, car il montre à quel point l’IA progresse, mais la personne qui construit doit tester et assumer le résultat.

<!-- tested-on-real-phone -->

Chaque fonction de TKey est testée sur un vrai téléphone et déboguée par Tuấn Nguyễn avant la publication ; Perplexity AI aide à écrire le code et la documentation.

## ✨ Fonctions ajoutées

| Fonction | Description |
|---|---|
| 😀 Emoji | Emoji suggérés dans la barre en tapant un mot ("mưa" donne 🌧, "xe hơi" donne 🚗), un panneau d’emoji complet avec recherche et catégories, et « Mes emoji » pour vos propres associations mot-emoji. Au choix : la grille d’origine de Vikey ou de grands emoji. |
| 💬 Suggestions d’expressions | Juste après un mot, la barre le propose avec le mot qui le suit souvent ("bão" donne "bão táp") ; touchez pour ajouter les deux. TKey apprend les mots que vous utilisez le plus, uniquement sur votre téléphone, et ignore les champs de mot de passe, web et e-mail. Vous pouvez ajouter vos propres expressions. |
| 📝 Notes | Enregistrer, épingler, rechercher, trier, saisir plusieurs notes d’affilée, avertissement si vous quittez sans enregistrer. |
| 📋 Historique du presse-papiers | Historique de ce que vous avez copié pour le recoller ; le contenu sensible (mots de passe) est ignoré. |
| ⚡ Raccourcis | Tapez une abréviation puis espace pour la remplacer par la phrase complète (par exemple `vn` devient "Việt Nam") ; avec épinglage, recherche, tri et suppression avec confirmation. |
| 🎨 Thèmes et rangée de chiffres | Dix thèmes de couleur plus Automatique (selon le mode clair ou sombre), une rangée de chiffres facultative au-dessus des lettres et un engrenage facultatif sur la barre pour ouvrir les réglages de TKey en un geste. |
| 🚫 Applications sans TKey | Dans les applications que vous choisissez, le clavier saisit exactement les touches pressées : pas de Telex, pas de suggestions, pas de correction automatique. Idéal pour Termux ou les jeux. |
| 💾 Export et import | Sauvegardez notes, raccourcis, mots appris, vos emoji et vos expressions dans un fichier JSON ; l’import fusionne et ignore les doublons. |
| 🌐 15 langues d’interface | Les réglages, les panneaux du clavier et les notes de version suivent la langue choisie pour TKey. |
| 🔒 Aucune permission Internet | TKey ne demande pas à Android l’autorisation d’accéder à Internet : rien de ce que vous tapez ne peut quitter votre appareil. Notes, raccourcis et mots appris restent sur le téléphone. Vous pouvez le vérifier dans Paramètres Android › Applications › TKey › Autorisations. |

<p align="center"><img src="docs/images/no-permissions.jpg" width="260" alt="Écran « Autorisations de l’application » d’Android pour TKey : aucune autorisation accordée, aucune refusée."><br><sub>Écran « Autorisations de l’application » d’Android pour TKey : aucune autorisation accordée, aucune refusée.</sub></p>

<!-- tkey-news-1.0.42 -->
## Nouveautés de la version 1.0.42

Choisissez Telex, VNI ou le style mixte **Telex + VNI** (les deux à la fois). Une ligne sur le clavier indique la méthode active. Choisir une méthode dans les paramètres passe en vietnamien, ou vous gardez le mode EN/VI actuel.

L’option expérimentale **fermeture automatique** ferme iê, ươ et uô toute seule (tieng1 donne tiếng). Essayez-la dans la salle d’essai même désactivée, puis activez-la si elle vous plaît. Si vous ne connaissez pas encore Telex ou VNI, commencez par les leçons.

## 🆕 Nouveautés de la version 1.0.42

🎬 **Vidéo de démonstration** : [Regarder la présentation complète de TKey 1.0.42 (MP4, 04:43)](https://github.com/tuannvbg/TKey/releases/download/v1.0.42/G1REC_2026_1227_015903.mp4)

- **Sélecteur de style et statut adaptatif** : Menu rapide pour Telex, Simple Telex 1 & 2, VNI, et Telex + VNI ; ligne d'état adaptative au-dessus du clavier.
- **Apprendre la frappe vietnamienne** : 19 lignes de pratique interactive avec guide des touches, activation automatique du clavier et restauration du style à la sortie.
- **Salle d'essai des accents automatiques** : Saisissez des diphtongues complexes (`tiếng`, `người`, `rượu`) sans touches d'accent manuel ; basculement instantané Telex/VNI.
- **Fêtes et feux d'artifice** : 18 fêtes vietnamiennes et internationales avec feux d'artifice spectaculaires, texte doré scintillant et vœux en 15 langues.
- **Affichage du style par fête** : Activez ou désactivez la ligne de style indépendamment pour chaque fête et saison.

<p align="center"><img src="docs/images/16-festive-fireworks-2027.jpg" width="260" alt="Feu d'artifice du Nouvel An 2027 dans TKey"><br><sub>Feux d'artifice spectaculaires et vœux festifs sur TKey.</sub></p>

<table>
<tr>
  <td align="center" width="25%"><img src="docs/images/17-learn-typing.jpg" width="180" alt="Apprendre la frappe"><br><sub>Apprendre la frappe</sub></td>
  <td align="center" width="25%"><img src="docs/images/18-room-trial-telex.jpg" width="180" alt="Salle d'essai (Telex)"><br><sub>Salle d'essai (Telex)</sub></td>
  <td align="center" width="25%"><img src="docs/images/19-room-trial-vni.jpg" width="180" alt="Salle d'essai (VNI)"><br><sub>Salle d'essai (VNI)</sub></td>
  <td align="center" width="25%"><img src="docs/images/20-typing-status-vni.jpg" width="180" alt="Indicateur de style & VNI"><br><sub>Indicateur de style & VNI</sub></td>
</tr>
</table>

## 🆕 Nouveautés de la 1.0.41

- Calculatrice rapide sur la barre de suggestions, avec des messages d’erreur clairs.
- Outils de casse et d’accents pour le texte sélectionné.
- Une langue par application.
- Le texte long de la barre défile sur le côté, les longues expressions glissent, et une cellule NOTE s’ajoute.
- Un curseur « Sensation de frappe » et une rangée de touches pour développeurs.
- Le style de saisie VNI.

<p align="center"><img src="docs/images/15-vni-typing-style.jpg" width="260" alt="Choisissez VNI dans « Typing style », à côté de Telex et Simple Telex."><br><sub>Choisissez VNI dans « Typing style », à côté de Telex et Simple Telex.</sub></p>

## 📸 Captures d’écran

<table>
<tr><td align="center" width="33%"><img src="docs/images/01-telex.jpg" width="200" alt="Saisie Telex"><br><sub>Saisie Telex</sub></td><td align="center" width="33%"><img src="docs/images/02-strip-emoji.jpg" width="200" alt="Emoji dans la barre"><br><sub>Emoji dans la barre</sub></td><td align="center" width="33%"><img src="docs/images/03-emoji-panel.jpg" width="200" alt="Panneau d’emoji"><br><sub>Panneau d’emoji</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/03b-emoji-large.jpg" width="200" alt="Grands emoji"><br><sub>Grands emoji</sub></td><td align="center" width="33%"><img src="docs/images/04-my-emoji.jpg" width="200" alt="Mes emoji"><br><sub>Mes emoji</sub></td><td align="center" width="33%"><img src="docs/images/05-notes.jpg" width="200" alt="Notes"><br><sub>Notes</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/06-clipboard.jpg" width="200" alt="Presse-papiers"><br><sub>Presse-papiers</sub></td><td align="center" width="33%"><img src="docs/images/07-shortcuts.jpg" width="200" alt="Raccourcis"><br><sub>Raccourcis</sub></td><td align="center" width="33%"><img src="docs/images/08-themes.jpg" width="200" alt="Thèmes"><br><sub>Thèmes</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/09-apps-off.jpg" width="200" alt="Applications sans TKey"><br><sub>Applications sans TKey</sub></td><td align="center" width="33%"><img src="docs/images/10-phrases.jpg" width="200" alt="Suggestions d’expressions"><br><sub>Suggestions d’expressions</sub></td><td align="center" width="33%"><img src="docs/images/11-about-credits.jpg" width="200" alt="À propos et crédits"><br><sub>À propos et crédits</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/12-one-handed-left.jpg" width="200" alt="Mode une main: Gauche"><br><sub>Mode une main: Gauche</sub></td><td align="center" width="33%"><img src="docs/images/13-one-handed-right.jpg" width="200" alt="Mode une main: Droite"><br><sub>Mode une main: Droite</sub></td><td align="center" width="33%"><img src="docs/images/14-settings-keyboard.jpg" width="200" alt="Son des touches · Taille du clavier · Mode une main"><br><sub>Son des touches · Taille du clavier · Mode une main</sub></td></tr>
</table>

## 🌐 15 langues d’interface

Choisissez la langue de TKey dans ses réglages.

<table>
<tr><td align="center" width="33%"><a href="README.vi.md"><img src="docs/images/lang-vi.jpg" width="200" alt="Tiếng Việt"></a><br><sub>🇻🇳 <a href="README.vi.md">Tiếng Việt</a></sub></td><td align="center" width="33%"><a href="README.md"><img src="docs/images/lang-en.jpg" width="200" alt="English"></a><br><sub>🇬🇧 <a href="README.md">English</a></sub></td><td align="center" width="33%"><a href="README.zh.md"><img src="docs/images/lang-zh.jpg" width="200" alt="中文"></a><br><sub>🇨🇳 <a href="README.zh.md">中文</a></sub></td></tr>
<tr><td align="center" width="33%"><a href="README.ru.md"><img src="docs/images/lang-ru.jpg" width="200" alt="Русский"></a><br><sub>🇷🇺 <a href="README.ru.md">Русский</a></sub></td><td align="center" width="33%"><a href="README.fr.md"><img src="docs/images/lang-fr.jpg" width="200" alt="Français"></a><br><sub>🇫🇷 <a href="README.fr.md">Français</a></sub></td><td align="center" width="33%"><a href="README.de.md"><img src="docs/images/lang-de.jpg" width="200" alt="Deutsch"></a><br><sub>🇩🇪 <a href="README.de.md">Deutsch</a></sub></td></tr>
<tr><td align="center" width="33%"><a href="README.uk.md"><img src="docs/images/lang-uk.jpg" width="200" alt="Українська"></a><br><sub>🇺🇦 <a href="README.uk.md">Українська</a></sub></td><td align="center" width="33%"><a href="README.cs.md"><img src="docs/images/lang-cs.jpg" width="200" alt="Čeština"></a><br><sub>🇨🇿 <a href="README.cs.md">Čeština</a></sub></td><td align="center" width="33%"><a href="README.ja.md"><img src="docs/images/lang-ja.jpg" width="200" alt="日本語"></a><br><sub>🇯🇵 <a href="README.ja.md">日本語</a></sub></td></tr>
<tr><td align="center" width="33%"><a href="README.ko.md"><img src="docs/images/lang-ko.jpg" width="200" alt="한국어"></a><br><sub>🇰🇷 <a href="README.ko.md">한국어</a></sub></td><td align="center" width="33%"><a href="README.km.md"><img src="docs/images/lang-km.jpg" width="200" alt="ខ្មែរ"></a><br><sub>🇰🇭 <a href="README.km.md">ខ្មែរ</a></sub></td><td align="center" width="33%"><a href="README.lo.md"><img src="docs/images/lang-lo.jpg" width="200" alt="ລາວ"></a><br><sub>🇱🇦 <a href="README.lo.md">ລາວ</a></sub></td></tr>
<tr><td align="center" width="33%"><a href="README.hi.md"><img src="docs/images/lang-hi.jpg" width="200" alt="हिन्दी"></a><br><sub>🇮🇳 <a href="README.hi.md">हिन्दी</a></sub></td><td align="center" width="33%"><a href="README.ta.md"><img src="docs/images/lang-ta.jpg" width="200" alt="தமிழ்"></a><br><sub>🇮🇳 <a href="README.ta.md">தமிழ்</a></sub></td><td align="center" width="33%"><a href="README.be.md"><img src="docs/images/lang-be.jpg" width="200" alt="Беларуская"></a><br><sub>🇧🇾 <a href="README.be.md">Беларуская</a></sub></td></tr>
</table>

## 🔄 Changement automatique anglais/vietnamien

Le commutateur **Changement automatique** dans les réglages contrôle tout changement de langue automatique pendant la saisie :

- **Activé :** le clavier passe à l’anglais quand vous tapez un mot anglais (par exemple `ww` puis espace) et revient au besoin. **Pause de 5 secondes** suspend cela après un changement de langue manuel.
- **Désactivé :** le clavier ne change **jamais** de langue tout seul. L’option Pause est grisée car elle ne sert plus. En Telex standard, `ww` donne alors un seul "w" (tapez `www` pour obtenir "ww").
- **Anglais pour le web et l’e-mail** est un réglage distinct : activé, les champs d’adresse web et d’e-mail utilisent toujours l’anglais, quel que soit le commutateur automatique.

## 📱 Plateformes

- **Android :** en développement et testé en usage réel.
- **iOS et macOS :** les dossiers correspondants du dépôt sont du code hérité de Vikey, **ni modifié ni testé par TKey**. Je n’ai ni Mac ni Linux, donc j’essaierai sur les iPhone d’amis dès que possible. Toute personne ayant un appareil et souhaitant aider est la bienvenue.

## 📥 Téléchargement et installation

Téléchargez l’APK dans les Assets de la dernière version sur [Releases](../../releases). Après l’installation, ouvrez les Réglages du téléphone, activez le clavier TKey et choisissez-le comme clavier actif.

## 🛡️ Avertissements de Play Protect

TKey n’est pas encore sur Google Play : à la première installation, Google Play Protect peut afficher les écrans ci-dessous. C’est normal pour une nouvelle application que Play Protect ne connaît pas encore :

1. **Analyser l’application** (« App scan recommended » sur la capture) : Play Protect propose d’envoyer l’APK à Google pour une analyse de sécurité. Touchez **Analyser l’application**.
2. **Cette application semble sûre** (« This app looks safe » sur la capture) : après l’analyse, touchez **Installer**.

<p>
<img src="docs/images/play-protect-scan.jpg" width="260" alt="Play Protect propose d’analyser TKey">
<img src="docs/images/play-protect-safe.jpg" width="260" alt="Play Protect : cette application semble sûre">
</p>

Vous pouvez aussi vérifier vous-même : le code source est public dans ce dépôt, les APK de Releases sont construits à partir de celui-ci par GitHub Actions et chacun est signé avec la clé dont le SHA-256 figure ci-dessous.

## 🐞 Retours et signalement de bugs

Ouvrez une [Issue](../../issues/new) sur GitHub (un compte GitHub est nécessaire). Indiquez la version (affichée en bas de l’écran des réglages de TKey) et les étapes pour reproduire.

## 🙏 Crédits et licence

- Vikey, conçu et développé par Tony Dinh.
- OpenKey, par Tuyen Mai.
- TKey, branche indépendante de Tuấn Nguyễn (@tuannvbg) : développement Android, nouvelles fonctions créées en vibe-coding avec Perplexity AI.
- Le code source est sous licence **GPL-3.0** ; TKey est aussi publié sous GPL-3.0. Voir le fichier `LICENSE`.
- L’hindi, le tamoul et le biélorusse ont été ajoutés en hommage aux fondateurs de Perplexity AI (Aravind Srinivas, Denis Yarats, Johnny Ho et Andy Konwinski), dont les racines sont liées à l’Inde et à la Biélorussie.

## 🔐 Signature officielle

Tous les APK TKey publiés sur GitHub Releases sont signés avec la même clé.

SHA-256: `60:EF:A6:9B:33:24:9F:DD:69:11:46:2B:F9:50:E9:AD:5B:92:EE:46:5E:91:65:A6:0B:6F:58:33:92:78:7E:A2`
