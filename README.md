# Tournoi Sportif — mode local autonome

Par défaut, H2 embarqué et persistant : aucun serveur MySQL, aucun mot de passe MySQL, tables créées par Hibernate. Les anciennes variables SF_DB_URL ne sont pas utilisées sauf si SF_DB_MODE=mysql. Base dans ~/.tournoi-sportif. Compte initial de démonstration : admin@tournoi.local / TournoiDemo2026! (local uniquement, ne pas exposer sur Internet).

## Eclipse
Java 17, Tomcat 10.1. Arrêter le serveur, retirer l'ancien projet du serveur, importer ce dossier comme Existing Maven Projects (dans un nouveau workspace si nécessaire), Maven > Update Project, puis Add and Remove, Clean, Start. Ouvrir http://localhost:8080/tournoi-sportif/. Internet nécessaire au premier téléchargement Maven.

## CMD
Arrêter Eclipse/Tomcat puis double-cliquer LANCER-LOCAL.cmd. Maven, Java 17 et Tomcat 10.1 doivent être installés. Saisir le chemin du dossier Tomcat si demandé. Le port 8080 doit être libre.

## MySQL facultatif
Définir SF_DB_MODE=mysql en plus des trois variables SF_DB_* ci-dessous. Docker utilise ce mode. Aucun compte administrateur automatique en MySQL.

Application académique Jakarta EE, Java 17, MySQL 8, Tomcat 10.1.

## Installation
1. Exécuter `sql/01_database.sql` dans MySQL.
2. Configurer SF_DB_MODE=mysql, SF_DB_USER, SF_DB_PASSWORD et SF_DB_URL (défaut jdbc:mysql://localhost:3306/sportflow?serverTimezone=UTC) dans l’environnement de Tomcat.
3. `mvn clean package`, déployer `target/tournoi-sportif.war` dans Tomcat.
4. Ouvrir http://localhost:8080/tournoi-sportif/ ; inscrire un compte puis le promouvoir ADMIN avec le SQL indiqué. Se reconnecter.
5. Créer organisateur, coach, arbitre et joueur ; créer et approuver un tournoi, inscrire et approuver les équipes, générer les matchs, affecter les arbitres, saisir et valider les scores.

## API et notifications
GET `/api/results` : résultats publics JSON. Exports PDF et XLSX depuis les tournois. SMTP facultatif : SMTP_HOST, SMTP_PORT, SMTP_USER, SMTP_PASSWORD ; notification de bienvenue à l'inscription.

## Limites et vérification
Sources non compilées ici : Maven et MySQL indisponibles. Le workflow GitHub Actions compile le projet à chaque push. Vérifier manuellement tous les rôles et scénarios avant le rendu. Traduction arabe partielle, CSS sans Bootstrap, statistiques et administration limitées, notifications de bienvenue uniquement, pas de CDI/EJB, relations JPA par identifiants, pas de tests d'intégration. Élimination directe : puissance de deux, scores non nuls au sens absence d'égalité ; groupes : deux groupes, les premiers jouent la finale. Pas de gestion des conflits de planning. Ne pas utiliser en production.

## GitHub
Créer un dépôt vide, puis dans ce dossier :
```sh
git init
git add .
git commit -m "Initialisation Tournoi Sportif"
git branch -M main
git remote add origin URL_DU_DEPOT
git push -u origin main
```

## Démarrage alternatif sans Eclipse (Windows)
Installer et démarrer Docker Desktop. Double-cliquer sur `LANCER.cmd`, modifier les deux mots de passe dans `.env`, enregistrer puis relancer. Le build télécharge les dépendances et démarre MySQL et Tomcat 10.1. Ouvrir http://localhost:8081/tournoi-sportif/ après déploiement. Diagnostic : `docker compose logs web`. Arrêt : `docker compose down` (conserve la base). Pour promouvoir le premier administrateur : inscrire le compte, puis `docker compose exec db mysql -u root -p sportflow` et exécuter le SQL indiqué dans le script. Ne jamais publier `.env`.

Cette variante Docker et les modifications de code ont été relues mais non exécutées dans l'environnement de création. Elles ne constituent pas une certification de fonctionnement.

## Interface PRO
Navigation par vues : tableau de bord, tournois, équipes, matchs, classements, statistiques, compte et utilisateurs. Sur une base locale neuve, des données fictives sont créées avec les comptes organizer@tournoi.local, coach@tournoi.local, referee@tournoi.local, player@tournoi.local et admin@tournoi.local (mot de passe commun TournoiDemo2026!). Ne pas exposer ces comptes sur Internet. Une base existante n'est pas écrasée. La traduction arabe reste partielle. SMTP nécessite une configuration. Les vues utilisent un contrôleur et un JSP partagé. Compilation et exécution non vérifiées dans l'environnement de préparation.
