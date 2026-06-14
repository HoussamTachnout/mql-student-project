#!/bin/bash

# L'option -e permet d'arrêter immédiatement le script si une commande échoue (ex: erreur de compilation)
set -e

echo "========================================================="
echo "🚀 Démarrage du processus de build global..."
echo "========================================================="

# ---------------------------------------------------------
# Étape 1 : Construction et installation de la dépendance
# ---------------------------------------------------------
echo "📦 Étape 1 : Compilation et installation de 'parser-lib'..."
cd parser-lib

# clean install : nettoie, compile, et installe le .jar dans le dossier ~/.m2 local
mvn clean install 

# On revient au dossier racine
cd .. 
echo "✅ 'parser-lib' est installé avec succès dans le dépôt Maven local."
echo "---------------------------------------------------------"

# ---------------------------------------------------------
# Étape 2 : Construction du projet principal
# ---------------------------------------------------------
echo "🏗️ Étape 2 : Compilation et packaging de 'student-manager'..."
cd student-manager

# clean package : nettoie, compile, exécute les tests et génère le fichier .jar
mvn clean package

# On revient au dossier racine
cd ..
echo "✅ 'student-manager' a été compilé et packagé avec succès."
echo "========================================================="
echo "🎉 Build complet terminé !"
echo "Le fichier exécutable se trouve dans : student-manager/target/"
echo "========================================================="