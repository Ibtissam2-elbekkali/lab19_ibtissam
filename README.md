README — Room MVVM Notes App (Ibtissam Edition)
Présentation

Cette application Android est une petite application de gestion de notes développée en Java avec l’architecture MVVM et Room Database.

Le projet permet :

d’ajouter des notes
d’afficher les notes dans une liste moderne
de supprimer une note avec un clic long
de supprimer toutes les notes
de conserver les données localement avec Room (SQLite)


Architecture utilisée

Le projet suit l’architecture MVVM :

View (MainActivity) → gère l’interface utilisateur
ViewModel → conserve les données et la logique UI
Repository → intermédiaire entre ViewModel et Room
Room Database → stockage local SQLite
LiveData → mise à jour automatique de l’interface
RecyclerView → affichage performant des notes

Technologies utilisées
Java
Android Studio
Room Database
LiveData
ViewModel
RecyclerView
CardView
SQLite

Fonctionnalités

 Ajout de notes
 Suppression par clic long
 Suppression globale
 Persistance locale avec Room
 Mise à jour automatique via LiveData
 Interface moderne avec CardView
 Architecture MVVM propre et maintenable


Aperçu de l’application
Écran principal
Champ titre
Champ description
Bouton d’ajout
Bouton suppression globale
Liste dynamique des notes



https://github.com/user-attachments/assets/937bf6b2-c386-4f14-aa3b-0f106f3d0a50

Réalisé par

Ibtissam EL BEKKALI

