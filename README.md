# 🎵 Foreground Bound Music Player

A simple **music player app** built with **Kotlin** to demonstrate Android **Services**:

- **Foreground Service** → Keeps music playing in the background with a persistent notification.  
- **Bound Service** → Lets the Activity directly interact with the Service (play, pause, stop).  
- **Service Connection** → Manages communication between `MainActivity` and `MusicPlayerService`.  

---

## 📱 Demo


https://github.com/user-attachments/assets/bd742914-8582-4755-a459-1ba61af193c8



---

## 🚀 Features
- Play, pause, and stop music.  
- Runs in the background with **persistent notification**.  
- Activity ↔ Service communication using **Bound Service**.  

---

## 🛠️ Tech Stack
- **Kotlin**
- **Android Services (Foreground + Bound)**
- **MediaPlayer API**

---

## 📂 Project Structure
- MainActivity.kt # UI layer, binds to service.
- MusicPlayerService.kt # Foreground + Bound Service.
- ServiceConnection.kt # Handles Activity ↔ Service communication.



