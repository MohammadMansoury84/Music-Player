<h1 align="center">

🎵 Music Player Application

</h1>

<h3 align="center">

A JavaFX Desktop Music Player with Custom Playlist Management

</h3>

<p align="center">

A desktop music application developed using Java and JavaFX, designed
for managing songs, playlists, users, and local audio playback.

</p>

<p align="center">

<img src="screenshots/banner.png" width="850">{=html}

</p>

🎧 Overview

Music Player is a desktop-based music management application developed
with Java and JavaFX.

The main goal of this project is to demonstrate object-oriented
programming concepts, MVC architecture, GUI development, and custom data
structure implementation by creating a functional music player system.

The application allows users to manage songs, create playlists, organize
favorite tracks, and play local audio files through an interactive
graphical interface.

✨ Features

🎶 Music Management

Add and manage songs

Store song information:

Artist name

Track name

Genre

Release date

Music details

Manage favorite songs

📂 Playlist System

The application provides a complete playlist management system:

Create playlists

Add songs to playlists

Remove songs

Merge playlists

Manage personal music collections

▶️ Audio Playback

Using JavaFX Media API:

Play local audio files

Pause and resume playback

Control current track

Manage music playback through GUI

👤 User Management

Each user can have:

Personal playlists

Favorite songs

Music collections

🛠️ Languages and Tools

<p align="left">

<a href="https://www.java.com" target="_blank">{=html}
<img src="https://raw.githubusercontent.com/devicons/devicon/master/icons/java/java-original.svg" alt="java" width="40" height="40"/>{=html}
</a>{=html}

<a href="https://openjfx.io/" target="_blank">{=html}
<img src="https://raw.githubusercontent.com/devicons/devicon/master/icons/java/java-original.svg" alt="javafx" width="40" height="40"/>{=html}
</a>{=html}

<a href="https://maven.apache.org/" target="_blank">{=html}
<img src="https://raw.githubusercontent.com/devicons/devicon/master/icons/maven/maven-original.svg" alt="maven" width="40" height="40"/>{=html}
</a>{=html}

<a href="https://git-scm.com/" target="_blank">{=html}
<img src="https://raw.githubusercontent.com/devicons/devicon/master/icons/git/git-original.svg" alt="git" width="40" height="40"/>{=html}
</a>{=html}

<a href="https://www.jetbrains.com/idea/" target="_blank">{=html}
<img src="https://raw.githubusercontent.com/devicons/devicon/master/icons/intellij/intellij-original.svg" alt="intellij" width="40" height="40"/>{=html}
</a>{=html}

</p>

🏗️ Architecture

The project follows the MVC (Model-View-Controller) design pattern.

📦 Model Layer

Responsible for managing application data.

Main classes:

Song - Stores music information - Handles song properties

Playlist - Manages collections of songs - Provides add/remove
operations - Uses custom data structure implementation

User - Stores user information - Manages personal playlists and
favorites

🎨 View Layer

The user interface is developed using JavaFX and FXML.

Responsibilities:

Display application screens

Handle user interactions

Provide music player controls

⚙️ Controller Layer

The controller connects the interface with application logic.

Main controller:

PlayListController

Responsibilities:

Handle playlist operations

Manage user actions

Update application state

📂 Project Structure

MusicPlayer

├── Controller
│   └── PlayListController.java
│
├── Model
│   ├── Song.java
│   ├── User.java
│   └── PlayList.java
│
├── View
│   ├── PlayListView.java
│   └── PlayListSiting.java
│
└── Resources
    ├── FXML Files
    └── Media Resources

🧠 Technical Highlights

Custom Data Structure

The project demonstrates data structure concepts by implementing
playlist management logic using custom structures instead of relying
only on built-in collections.

Concepts covered:

Nodes

Linked Lists

Dynamic data management

JavaFX Media Integration

The application uses JavaFX Media API for audio playback and controlling
local music files.

FXML Based Interface

FXML separates UI design from application logic, improving code
organization and maintainability.

🚀 How To Run

Requirements

Java JDK 17+

JavaFX SDK

IntelliJ IDEA

Installation

git clone https://github.com/MohammadMansoury84/Music-Player.git

Open the project in IntelliJ IDEA.

Run:

HelloApplication.java

📸 Screenshots

Place screenshots in:

screenshots/

├── banner.png
├── homepage.png
├── playlist.png
└── player.png

🔮 Future Improvements

Database integration

User authentication

Online music streaming

Search and filtering system

Recommendation system

Cloud playlist synchronization

Audio visualization

👨‍💻 Developer

Mohammad Mansouri

Backend Developer | Java | Spring Boot | .NET | Python

GitHub: https://github.com/MohammadMansoury84

<h3 align="center">

⭐ Feel free to explore the project!

</h3>
