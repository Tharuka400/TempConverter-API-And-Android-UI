# TempConverter API & Android UI

This repository contains the complete source code, installable Android APK, and execution screenshots for both the **Android Mobile Application (Java/XML)** and the **C# ASP.NET Core Web API (.NET 9)**.

---

## 📂 Repository Contents

### 1. `MyApplication1/` — Android Mobile Application (Java & XML)
Built in **Android Studio**, demonstrating core UI controls (`TextView`, `EditText`, `Button`) and view binding using `findViewById()`.
- **Installable APK:** [`apk/MyApplication1.apk`](apk/MyApplication1.apk)

### 2. `TempConverterApi/` — C# ASP.NET Core Web API (.NET 9)
A RESTful Web API that converts temperature values from Celsius to Fahrenheit (`F = (C × 9/5) + 32`).
- **Endpoint:** `GET /api/temperature/ConvertCelsiusToFahrenheit/{celsius}`
- **Example:** `http://localhost:5272/api/temperature/ConvertCelsiusToFahrenheit/25` → Returns `77`

---

## 📸 Application Screenshots

### 1. Android Studio Code & Emulator Execution
![Android App Execution](images/01-android-app-execution.jpg)

### 2. Android Manifest Configuration
![Android Manifest Config](images/02-android-manifest-config.png)

### 3. C# Web API Code & Server Startup (VS Code)
![C# API Server Run](images/03-csharp-api-vscode-run.png)

### 4. C# Web API Browser Response (`25°C` → `77°F`)
![C# API Browser Output](images/04-csharp-api-browser-output.png)

### 5. Installed APK on Physical Android Device
![Installed Mobile App Icon](images/05-mobile-app-installed.jpg)
