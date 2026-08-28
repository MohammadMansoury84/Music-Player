<h1 align="center">🎵 Music Player Application</h1>

<h3 align="center">A JavaFX Desktop Music Player with Custom Playlist Management</h3>

<p align="center">
A desktop music application developed using Java and JavaFX, designed for managing songs, playlists, users, and local audio playback.
</p>

<p align="center">
<img src="screenshots/banner.png" width="850">
</p>

## 🎧 Overview

Music Player is a desktop-based music management application developed with Java and JavaFX.

The main goal of this project is to demonstrate object-oriented programming concepts, MVC architecture, GUI development, and custom data structure implementation by creating a functional music player system.

The application allows users to manage songs, create playlists, organize favorite tracks, and play local audio files through an interactive graphical interface.

## ✨ Features

### 🎶 Music Management
* Add and manage songs
* Store song information:
  * Artist name
  * Track name
  * Genre
  * Release date
  * Music details
* Manage favorite songs

### 📂 Playlist System
The application provides a complete playlist management system:
* Create playlists
* Add songs to playlists
* Remove songs
* Merge playlists
* Manage personal music collections

### ▶️ Audio Playback
Using JavaFX Media API:
* Play local audio files
* Pause and resume playback
* Control current track
* Manage music playback through GUI

### 👤 User Management
Each user can have:
* Personal playlists
* Favorite songs
* Music collections

## 🛠️ Languages and Tools

<p align="left">
  <!-- Programming Languages -->
  <a href="https://www.python.org" target="_blank"> 
    <img src="https://raw.githubusercontent.com/devicons/devicon/master/icons/python/python-original.svg" alt="python" width="40" height="40"/> 
  </a> 
  <a href="https://www.java.com" target="_blank"> 
    <img src="https://raw.githubusercontent.com/devicons/devicon/master/icons/java/java-original.svg" alt="java" width="40" height="40"/> 
  </a> 
  <a href="https://dotnet.microsoft.com/" target="_blank"> 
    <img src="https://raw.githubusercontent.com/devicons/devicon/master/icons/dotnetcore/dotnetcore-original.svg" alt=".NET" width="40" height="40"/> 
  </a> 
  <!-- Backend Frameworks -->
  <a href="https://spring.io/projects/spring-boot" target="_blank"> 
    <img src="https://raw.githubusercontent.com/devicons/devicon/master/icons/spring/spring-original.svg" alt="spring boot" width="40" height="40"/> 
  </a> 
  <a href="https://fastapi.tiangolo.com/" target="_blank"> 
    <img src="https://raw.githubusercontent.com/devicons/devicon/master/icons/fastapi/fastapi-original.svg" alt="fastapi" width="40" height="40"/> 
  </a> 
  <a href="https://www.djangoproject.com/" target="_blank"> 
    <img src="https://raw.githubusercontent.com/devicons/devicon/master/icons/django/django-plain.svg" alt="django" width="40" height="40"/> 
  </a> 
  <!-- Databases -->
  <a href="https://www.postgresql.org/" target="_blank"> 
    <img src="https://raw.githubusercontent.com/devicons/devicon/master/icons/postgresql/postgresql-original.svg" alt="postgresql" width="40" height="40"/> 
  </a> 
  <a href="https://www.mysql.com/" target="_blank"> 
    <img src="https://raw.githubusercontent.com/devicons/devicon/master/icons/mysql/mysql-original.svg" alt="mysql" width="40" height="40"/> 
  </a> 
  <a href="https://redis.io/" target="_blank"> 
    <img src="https://raw.githubusercontent.com/devicons/devicon/master/icons/redis/redis-original.svg" alt="redis" width="40" height="40"/> 
  </a> 
  <!-- DevOps -->
  <a href="https://www.docker.com/" target="_blank"> 
    <img src="https://raw.githubusercontent.com/devicons/devicon/master/icons/docker/docker-original.svg" alt="docker" width="40" height="40"/> 
  </a> 
  <a href="https://git-scm.com/" target="_blank"> 
    <img src="https://raw.githubusercontent.com/devicons/devicon/master/icons/git/git-original.svg" alt="git" width="40" height="40"/> 
  </a> 
  <a href="https://www.linux.org/" target="_blank"> 
    <img src="https://raw.githubusercontent.com/devicons/devicon/master/icons/linux/linux-original.svg" alt="linux" width="40" height="40"/> 
  </a>
</p>

## 🏗️ Architecture

The project follows the **MVC (Model-View-Controller)** design pattern.

### 📦 Model Layer
Responsible for managing application data.
Main classes:
* `Song` - Stores music information, handles song properties.
* `Playlist` - Manages collections of songs, provides add/remove operations, uses custom data structure implementation.
* `User` - Stores user information, manages personal playlists and favorites.

### 🎨 View Layer
The user interface is developed using JavaFX and FXML.
Responsibilities:
* Display application screens
* Handle user interactions
* Provide music player controls

### ⚙️ Controller Layer
The controller connects the interface with application logic.
Main controller: `PlayListController`
Responsibilities:
* Handle playlist operations
* Manage user actions
* Update application state

## 📂 Project Structure

```text
MusicPlayer
├── Controller
│   └── PlayListController.java
├── Model
│   ├── Song.java
│   ├── User.java
│   └── PlayList.java
├── View
│   ├── PlayListView.java
│   └── PlayListSiting.java
└── Resources
    ├── FXML Files
    └── Media Resources
```

## 🧠 Technical Highlights

* **Custom Data Structure:** The project demonstrates data structure concepts by implementing playlist management logic using custom structures (Nodes, Linked Lists, Dynamic data management) instead of relying only on built-in collections.
* **JavaFX Media Integration:** The application uses JavaFX Media API for audio playback and controlling local music files.
* **FXML Based Interface:** FXML separates UI design from application logic, improving code organization and maintainability.

## 🚀 How To Run

### Requirements
* Java JDK 17+
* JavaFX SDK
* IntelliJ IDEA

### Installation
1. Clone the repository:
   ```bash
   git clone https://github.com/MohammadMansoury84/Music-Player.git
   ```
2. Open the project in IntelliJ IDEA.
3. Run the main class: `HelloApplication.java`




## 👨‍💻 Developer

**Mohammad Mansouri**  
Backend Developer | Java | Spring Boot | .NET | Python  
GitHub: [MohammadMansoury84](https://github.com/MohammadMansoury84)

<h3 align="center">⭐ Feel free to explore the project!</h3>
