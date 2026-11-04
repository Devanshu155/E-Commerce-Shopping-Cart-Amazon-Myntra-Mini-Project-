# Modular E-Commerce Shopping Cart & Discount Engine 🛒🏷️

A Java enterprise mini-project demonstrating clean architecture and the **Strategy Design Pattern** for dynamic discount calculation and payment dispatch.

---

## 📌 Design Patterns & Architecture

```
[ShoppingCartSystem]
       ├── [Product Catalog & Cart Management]
       ├── [Discount Strategy Interface]
       │       ├── FestiveDiscount (10% flat off)
       │       ├── BulkDiscount (20% off for volume orders)
       │       └── NoDiscount (Identity fallback)
       └── [Payment Strategy Interface]
               └── Extensible payment gateways
```

### Key Highlights:
* **Separation of Concerns:** Pricing and discount rules are completely decoupled from cart state.
* **Open/Closed Principle:** New promotional campaigns can be introduced without modifying existing checkout pipelines.

---

## 🛠 Tech Stack
* **Java 17+ (SE)**
* **Design Patterns:** Strategy Pattern, Dependency Injection principles

---

## 🚀 Getting Started

### 1. Compilation
```bash
javac ShoppingCartSystem.java
```

### 2. Execution
```bash
java ShoppingCartSystem
```

---

## 👤 Author
**Devanshu Mishra** ([@Devanshu155](https://github.com/Devanshu155))
