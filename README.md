# PAM5 — Navigasi Antar Layar
### Multi-Screen Navigation di Compose Multiplatform

**Nama:** Memory Simanjuntak  
**NIM:** 123140095  
**Program Studi:** Teknik Informatika
---

## Deskripsi

Tugas ini merupakan pengembangan dari PAM4 (MVVM) dengan menambahkan fitur navigasi multi-screen menggunakan Navigation Component di Compose Multiplatform. Aplikasi yang dikembangkan adalah **MyNotes** — fitur pencatatan yang terintegrasi ke dalam aplikasi profil yang sudah ada sebelumnya.

---

## Fitur

| Fitur | Keterangan |
|---|---|
| Bottom Navigation | 3 tabs: MyNotes, Favorites, Profile |
| Note List | Daftar catatan dengan opsi hapus |
| Note Detail | Detail catatan dengan passing `noteId` sebagai argument |
| Add Note | Tambah catatan baru via Floating Action Button |
| Edit Note | Edit catatan dengan passing `noteId` sebagai argument |
| Back Navigation | Navigasi kembali yang proper dari semua screen |
| Dark Mode | Toggle dark/light mode dari tab Profile |
| Edit Profile | Edit nama dan bio profil |

---

## Navigation Flow

```
Bottom Navigation Tabs
├── MyNotes (Tab 1)
│   ├── NoteListScreen
│   │   ├── → NoteDetailScreen (passing noteId)
│   │   │   └── → EditNoteScreen (passing noteId)
│   │   │       └── ← popBackStack()
│   │   └── FAB → AddNoteScreen
│   │               └── ← popBackStack()
├── Favorites (Tab 2)
│   └── FavoritesScreen
└── Profile (Tab 3)
    └── ProfileScreen
        └── → EditProfileScreen
            └── ← popBackStack()
```

---

## Struktur Folder

```
composeApp/src/commonMain/kotlin/com/memory/pam5_NavigasiAntarLayar/
├── navigation/
│   ├── AppNavigation.kt       # NavHost, NavController, BottomNav
│   └── Screen.kt              # Sealed class untuk semua routes
├── screens/
│   ├── notes/
│   │   ├── NoteListScreen.kt
│   │   ├── NoteDetailScreen.kt
│   │   ├── AddNoteScreen.kt
│   │   └── EditNoteScreen.kt
│   ├── favorites/
│   │   └── FavoritesScreen.kt
│   └── profile/
│       └── ProfilScreen.kt
└── viewmodel/
    ├── Note.kt
    ├── NoteViewModel.kt
    ├── ProfileViewModel.kt
    ├── ProfileUiState.kt
    └── ThemeViewModel.kt
```

---

## Teknologi

- **Kotlin Multiplatform (KMP)**
- **Compose Multiplatform 1.10.0**
- **Navigation Compose** `org.jetbrains.androidx.navigation:navigation-compose:2.8.0-alpha10`
- **ViewModel + StateFlow** (MVVM Pattern)
- **Material 3**

---

## Dependency Tambahan

```toml
# libs.versions.toml
androidx-navigation = "2.8.0-alpha10"

[libraries]
androidx-navigation-compose = { module = "org.jetbrains.androidx.navigation:navigation-compose", version.ref = "androidx-navigation" }
```

```kotlin
// build.gradle.kts
commonMain.dependencies {
    implementation(libs.androidx.navigation.compose)
}
```

---

## Screenshot

### MyNotes Screen
![MyNotesScreen](Image/MyNotesScreen.jpeg)

### Note Detail Screen
![NoteDetailScreen](Image/NoteDetailScreen.jpeg)

### Add Note Screen
![AddNoteScreen](Image/AddNoteScreen.jpeg)

### Edit Note Screen
![EditNoteScreen](Image/EditNoteScreen.jpeg)

### Favorites Screen
![FavoritesScreen](Image/FavoritesScreen.jpeg)

### Profile Screen
![ProfileScreen](Image/ProfileScreen.jpeg)

### Dark Mode
![DarkMode](Image/DarkModeScreen.jpeg)

## Video Demo
https://youtube.com/shorts/xqEgh2z68Vg?feature=share

---

## Cara Menjalankan

1. Clone repository
```bash
git clone https://github.com/13-095-memory/PAM5_NavigasiAntarLayar.git
```

2. Buka di Android Studio
3. Sync Gradle
4. Run di emulator atau device Android

---

## Referensi

- [Navigation in Compose — developer.android.com](https://developer.android.com/jetpack/compose/navigation)
- [Navigate with arguments — developer.android.com](https://developer.android.com/guide/navigation/navigation-pass-data)
- Materi Pertemuan 5 — Navigasi Antar Layar, IF25-22017 ITERA
