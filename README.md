# 🔗 URL Shortener Service

[![Java](https://img.shields.io/badge/Java-21-orange)](https://www.oracle.com/java/) [![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-brightgreen)](https://spring.io/projects/spring-boot) [![License](https://img.shields.io/badge/license-MIT-lightgrey)](#-license)

A lightweight service that converts long, unwieldy URLs into short, shareable links — and instantly redirects users back to the original URL when the short link is clicked. 🚀

---

## 📋 Table of Contents

- [✨ Features](#-features)
- [🏗️ Architecture](#️-architecture)
- [🛠️ Tech Stack](#️-tech-stack)
- [📡 API Reference](#-api-reference)
- [🚀 Getting Started](#-getting-started)
- [🧪 Testing](#-testing)
- [🔮 Future Improvements](#-future-improvements)
- [🤝 Contributing](#-contributing)
- [📄 License](#-license)

---

## ✨ Features

- 🔗 **Shorten any URL** — submit a long URL and receive a compact, unique short link
- ↪️ **Instant redirection** — visiting the short URL redirects seamlessly to the original long URL
- 🔑 **Unique short codes** — collision-free code generation for every submitted URL
- ⚡ **Fast lookups** — optimized retrieval so redirects happen with minimal latency
- 🌐 **Simple REST API** — easy to integrate with any frontend or client

---

## 🏗️ Architecture

```
                Client
                  │
                  │  POST /shorten (long URL)
                  ▼
          URL Controller
                  │
                  ▼
           URL Service ──► Short Code Generator
                  │
                  ▼
              Database
                  │
                  ▼
     GET /{shortCode} → 302 Redirect → Original URL
```

---

## 🛠️ Tech Stack

**Backend**
- ☕ Java 21
- 🍃 Spring Boot
- 🗄️ Database layer (JPA/Hibernate)

**Frontend / Client**
- 🟨 JavaScript

**Build Tool**
- 📦 Maven

> ℹ️ *Update this section with your exact DB (PostgreSQL/MySQL/H2), encoding strategy (Base62, hashing, etc.), and any other libraries actually used in `src/`.*

---

## 📡 API Reference

### 1️⃣ Shorten a URL

```
POST /api/shorten
Content-Type: application/json
```

**Request Body**
```json
{
  "longUrl": "https://example.com/some/very/long/path/that/needs/shortening"
}
```

**Response**
```json
{
  "shortUrl": "https://short.ly/abc123",
  "longUrl": "https://example.com/some/very/long/path/that/needs/shortening"
}
```

### 2️⃣ Redirect to Original URL

```
GET /{shortCode}
```

**Response:** `302 Found` → redirects to the original long URL 🔁

---

## 🚀 Getting Started

### ✅ Prerequisites

- ☕ Java 21+
- 📦 Maven (or use the included `mvnw` wrapper)
- 🗄️ A running database instance

### 1. Clone the repository

```bash
git clone https://github.com/deepakmp07/URL_Shorter-Service.git
cd URL_Shorter-Service
```

### 2. Configure the application

Update `src/main/resources/application.properties` with your database credentials.

### 3. Run the application

```bash
./mvnw spring-boot:run
```

The service will start on `http://localhost:8080` 🎉

---

## 🧪 Testing

Run the test suite with:

```bash
./mvnw test
```

---

## 🔮 Future Improvements

- [ ] 📊 Click analytics per short URL
- [ ] ⏳ Expirable / time-limited short links
- [ ] 🔐 Custom alias support (user-defined short codes)
- [ ] ⚡ Redis caching for high-traffic redirects
- [ ] 🐳 Docker support for easy deployment
- [ ] 🔑 API authentication & rate limiting

---

## 🤝 Contributing

Contributions are welcome! Please open an issue to discuss significant changes before submitting a pull request. 🙌

## 📄 License

This project is licensed under the MIT License.
