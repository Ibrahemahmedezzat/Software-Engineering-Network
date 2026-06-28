# BudgetWise — Personal Budget Management App

## CS251 — Software Engineering | Cairo University, FCAI

---

## 🏗️ Architecture

This project follows strict **MVC (Model-View-Controller)** architecture:

| Layer | Package | Responsibility |
|-------|---------|---------------|
| **Model** | `app.models` | Pure data entities (User, Transaction, Budget, Goal, Notification) |
| **View** | `app.ui.screens`, `app.ui.components`, `app.ui.layouts` | JavaFX UI, no business logic |
| **Controller** | `app.controllers` | Bridges View ↔ Service |
| **Service** | `app.services` | All business logic |
| **Data** | `app.data` | JSON file persistence (Gson) |
| **Utils** | `app.utils` | SceneManager, ThemeManager, AlertUtil, Validation |

---

## ✅ SOLID Principles Applied

| Principle | Where Applied |
|-----------|--------------|
| **SRP** | Every class has one reason to change (e.g., `BudgetService` only handles budget logic) |
| **OCP** | `JsonManager` is open for extension (new types) without modification |
| **DIP** | Controllers depend on Service abstractions, not concrete file I/O |

---

## 🎨 Design Patterns Applied

| Pattern | Where Used |
|---------|-----------|
| **Singleton** | All Services and Controllers (one shared instance per JVM) |
| **Observer** | `BudgetService` notifies `NotificationService` when thresholds are crossed |
| **Factory Method** | `MainLayout.showScreen()` creates screen instances from string keys |

---

## 🚀 Running the Project

```bash
mvn javafx:run
```

**Requirements:** Java 17+, Maven 3.8+

---

## 📁 Data Persistence

All data is stored as JSON in `data/` directory:
- `data/users.json`
- `data/transactions.json`
- `data/budgets.json`
- `data/goals.json`
- `data/notifications.json`

Data is loaded automatically on startup and persists between sessions.

---

## 📦 Icons

Place 32px PNG icons from Flaticon in: