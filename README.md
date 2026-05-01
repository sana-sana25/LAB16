# 📱 ServiceChronometreJava

## 🎯 Objectif

Développer une application Android en Java qui implémente un **chronomètre** utilisant :

* Foreground Service (obligatoire Android 8+)
* Bound Service (communication avec l’Activity)
* Notification persistante avec mise à jour en temps réel
* Contrôle via interface utilisateur

---

##  Concepts utilisés

* Service Android
* Foreground Service (`startForeground`)
* Bound Service (`Binder`)
* Notification Channel (Android 8+)
* Gestion du cycle de vie (`onStartCommand`, `onDestroy`)
* Thread avec `ScheduledExecutorService`

---

## Fonctionnement

1. L’utilisateur clique sur **DÉMARRER SERVICE**
2. Le service démarre en **Foreground**
3. Le chronomètre s’incrémente chaque seconde
4. Une notification affiche le temps en direct
5. L’utilisateur peut quitter l’app → le service continue
6. En cliquant sur la notification → retour à l’app
7. **ARRÊTER SERVICE** → stop + suppression notification

---

##  Architecture

```plaintext
MainActivity  ⇄  ChronometreService
(UI)              (Background)
```

---

## 📁 Arborescence

```plaintext
ServiceChronometreJava/
├── MainActivity.java
├── ChronometreService.java
├── activity_main.xml
└── AndroidManifest.xml
```

---

## ⚠️ Permissions nécessaires

```xml
<uses-permission android:name="android.permission.POST_NOTIFICATIONS"/>
<uses-permission android:name="android.permission.FOREGROUND_SERVICE"/>
<uses-permission android:name="android.permission.FOREGROUND_SERVICE_DATA_SYNC"/>
```
<img width="591" height="751" alt="1" src="https://github.com/user-attachments/assets/68daac41-78a8-450a-a8df-7c5af89637f5" />

---

## 🎥 Démonstration vidéo
https://github.com/user-attachments/assets/3de368bd-f76a-4d24-9c21-c3de1354a5d0

---


##  Résultat

✔ Service fonctionne en arrière-plan
✔ Notification persistante
✔ Synchronisation UI ↔ Service
✔ Respect des règles Android modernes


---

## 👨‍💻 Auteur

ASSEKNOUR Sana
Cybersecurity - ENSA Marrakech
