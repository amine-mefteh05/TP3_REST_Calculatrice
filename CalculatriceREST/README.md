# TP3 – Service REST Calculatrice (Jakarta EE / JAX-RS / Jersey)

**Étudiant :** Amine Mefteh – LSI3 – FSS 2025-2026

## Compilation
```bash
mvn clean package
```
Le fichier `target/CalculatriceREST.war` est généré.

## Déploiement (Tomcat 10.1.x, Java 17+)
Copier `CalculatriceREST.war` dans `TOMCAT_HOME/webapps/` puis lancer `bin/startup.bat` (Windows) ou `bin/startup.sh` (Linux).

## Endpoints (GET, réponse JSON)
| Opération | URL |
|---|---|
| Addition | `http://localhost:8080/CalculatriceREST/api/calcul/addition?a=5&b=3` |
| Soustraction | `http://localhost:8080/CalculatriceREST/api/calcul/soustraction?a=10&b=4` |
| Multiplication | `http://localhost:8080/CalculatriceREST/api/calcul/multiplication?a=6&b=7` |
| Division | `http://localhost:8080/CalculatriceREST/api/calcul/division?a=20&b=4` |

Exemple de réponse : `{"operation":"addition","a":5.0,"b":3.0,"resultat":8.0}`

Erreurs (HTTP 400) : division par zéro, paramètre `a` ou `b` manquant.

## Tests Postman
Importer `Calculatrice_REST.postman_collection.json` dans Postman.
