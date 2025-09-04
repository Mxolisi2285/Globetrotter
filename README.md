# 🌍 Globetrotter

Globetrotter is a **Spring Boot + Thymeleaf web application** that allows users to explore countries from around the world.  
It fetches **live country data** (name, capital, region, population, languages, currencies, borders, and maps) using the [REST Countries API](https://restcountries.com/).  
The application includes **search, filtering, sorting, and pagination** for an easy user experience.

---

## 🚀 Features

- 🔍 **Search** for countries by name
- 🌎 **Filter** countries by region
- ↕️ **Sort** countries by name or population
- 📜 **Pagination** for large datasets
- 🏳️ **Country Details** page with:
  - Capital
  - Population
  - Languages
  - Currencies
  - Borders
  - Flag
  - Google Maps link
- 🎨 **Responsive UI** with clean modern design

---

## 🛠️ Tech Stack

| Technology       | Purpose                               |
|------------------|---------------------------------------|
| **Spring Boot**  | Backend framework                     |
| **Thymeleaf**    | Server-side template rendering        |
| **RESTTemplate** | API calls to REST Countries API       |
| **Java**         | Core programming language             |
| **HTML/CSS**     | Frontend styling and layout           |
| **Maven**        | Dependency management and build tool  |
| **Tomcat**       | Embedded web server                   |

---


## 📂 Project Structure

```
Globetrotter/
 ├── src/
 │   ├── main/
 │   │   ├── java/za/ac/mxolisi/WorldExplorerApplication/
 │   │   │   ├── controller/   # Controllers
 │   │   │   ├── model/        # Data models
 │   │   └── resources/
 │   │       ├── templates/    # Thymeleaf HTML templates
 │   │       ├── static/css/   # Stylesheets
 │   │       └── application.properties
 └── pom.xml
```

---

## ⚙️ Installation & Setup

1. **Clone the repository**  
   ```bash
   git clone https://github.com/yourusername/globetrotter.git
   cd globetrotter
   ```

2. **Build and run the app**  
   ```bash
   mvn spring-boot:run
   ```

3. **Access in your browser**  
   ```
   http://localhost:8080
   ```

---
