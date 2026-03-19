# 🛍️ ShopEase — Android E-Commerce App

![Platform](https://img.shields.io/badge/Platform-Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Language](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Architecture](https://img.shields.io/badge/Architecture-MVVM-blue?style=for-the-badge)
![Status](https://img.shields.io/badge/Status-In%20Development-yellow?style=for-the-badge)

A modern Android e-commerce application built with **Java** and **MVVM Clean Architecture**.

---

## ✨ Features

- 🔐 Firebase Authentication (Login / Register)
- 🛍️ Product listing from REST API (DummyJSON)
- 🔍 Product detail page with image slider
- 🛒 Cart functionality with Room Database
- 📡 Retrofit2 for network calls
- 🖼️ Picasso for efficient image loading
- 💾 Offline support with local caching
- 🌙 Dark / Light mode support
- 🚀 SplashScreen API (AndroidX)

---

## 🏗️ Architecture

```
app/
├── Model/          → Data classes (Parcelable)
├── View/           → Activities & Fragments
├── ViewModel/      → LiveData + business logic
├── Repository/     → Single source of truth
├── Adapter/        → RecyclerView adapters
└── Network/        → Retrofit + API interface
```

**Pattern:** MVVM + Repository  
**Data flow:** `View → ViewModel → Repository → API / Room`

---

## 🛠️ Tech Stack

| Layer | Technology |
|---|---|
| Language | Java |
| Architecture | MVVM + Repository Pattern |
| Networking | Retrofit2 + Gson |
| Image Loading | Picasso |
| Local DB | Room Database |
| Auth | Firebase Authentication |
| Navigation | Fragment + BottomNavigationView |
| UI | Material Design 3 |

---

## 🚀 Getting Started

```bash
# Clone the repository
git clone https://github.com/naimul1086/ShopEase.git

# Open in Android Studio
# Sync Gradle → Run on emulator or device
```

**Requirements:**
- Android Studio Hedgehog or newer
- Min SDK: 24
- Target SDK: 34

---

## 📡 API

This app uses [DummyJSON](https://dummyjson.com/) for product data.

```
Base URL: https://dummyjson.com/
Products: GET /products
Detail:   GET /products/{id}
```

---

## 📬 Contact

**Naimul Islam**  

[![LinkedIn](https://img.shields.io/badge/LinkedIn-0077B5?style=for-the-badge&logo=linkedin&logoColor=white)](https://linkedin.com/in/naimul1086)
[![Gmail](https://img.shields.io/badge/Gmail-D14836?style=for-the-badge&logo=gmail&logoColor=white)](mailto:naimulislam1086@gmail.com)
[![GitHub](https://img.shields.io/badge/GitHub-100000?style=for-the-badge&logo=github&logoColor=white)](https://github.com/naimul1086)


---

<p align="center">Made with ❤️ By Naimul Islam From Northern University Bangladesh</p>
