# MyCash

> 🇧🇷 [Versão em Português](README.pt-br.md)

A personal finance tracking Android app built to record and monitor income and expenses in a simple and intuitive way.

---

## Screenshots

> <p align="center">
  <img src="screenshots/1.jpeg" width="30%" alt="Tela Principal" />
  <img src="screenshots/2.jpeg" width="30%" alt="Segunda Tela" />
  <img src="screenshots/3.jpeg" width="30%" alt="Terceira Tela" />
</p>

---

## Features

- **Financial dashboard** — view current balance, total income and total expenses on the main screen
- **Transaction registration** — log income and expenses with description, amount, category and automatic date
- **Categories** — classify transactions by type (food, transport, salary, etc.)
- **Transaction list** — date-ordered history with visual indicators for income (green) and expenses (red)
- **Transaction detail** — dedicated screen showing all information for each entry
- **Delete transactions** — remove records directly from the detail screen
- **Local persistence** — all data is stored on the device, no internet required

---

## Tech Stack

| Technology | Version | Description |
|---|---|---|
| **Java** | 11 | Main development language |
| **Android SDK** | API 35 (Android 15) | Target compile SDK |
| **Min SDK** | API 24 (Android 7.0) | Minimum supported version |
| **SQLite** | Android Native | Local database for transaction persistence |
| **AndroidX AppCompat** | 1.7.0 | Component compatibility across Android versions |
| **Material Design** | 1.12.0 | Google's visual components and design system |
| **ConstraintLayout** | 2.2.1 | Flexible view positioning layout system |
| **RecyclerView** | AndroidX | Efficient transaction list rendering |
| **Gradle (Kotlin DSL)** | 8.8.0 (AGP) | Build system and dependency management |

---

## Architecture & Project Structure

```
MyCash/
└── app/src/main/
    ├── java/com/example/mycash/
    │   ├── MainActivity.java              # Main screen with dashboard and transaction list
    │   ├── AddTransactionActivity.java    # New transaction registration screen
    │   ├── TransactionDetailActivity.java # Detail and delete screen
    │   ├── Transaction.java               # Transaction entity model
    │   ├── TransactionAdapter.java        # RecyclerView adapter
    │   └── DatabaseHelper.java            # SQLite data access layer
    └── res/
        ├── layout/                        # UI XML layouts
        ├── drawable/                      # Icons and visual resources
        ├── mipmap-*/                      # App icons for multiple screen densities
        └── values/                        # Colors, strings and themes
```

The project follows a simple **Activity-based** structure with a data layer built on **SQLiteOpenHelper**, well suited for small Android applications.

---

## Database

The app uses Android's native **SQLite** with one main table:

**Table `transactions`**

| Column | Type | Description |
|---|---|---|
| `id` | INTEGER PK | Unique identifier (autoincrement) |
| `description` | TEXT | Transaction description |
| `amount` | REAL | Amount in BRL |
| `type` | TEXT | Type: `income` or `expense` |
| `date` | TEXT | Date in `dd/MM/yyyy` format |

---

## Getting Started

### Prerequisites

- Android Studio (Hedgehog or later)
- JDK 11+
- Device or emulator running Android 7.0+ (API 24)

### Steps

1. Clone or download the repository
2. Open the project in **Android Studio**
3. Wait for Gradle sync to complete
4. Connect a device or start an emulator
5. Click **Run ▶** or press `Shift + F10`

---

## Dependencies

```toml
# gradle/libs.versions.toml

[versions]
agp              = "8.8.0"
appcompat        = "1.7.0"
material         = "1.12.0"
activity         = "1.10.1"
constraintlayout = "2.2.1"
junit            = "4.13.2"
espressoCore     = "3.6.1"
```



## Author

Built as an Android portfolio project.

---

## License

This project is licensed under the MIT License.
