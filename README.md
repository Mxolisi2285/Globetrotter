# 🌍 Globetrotter

Globetrotter is a **Spring Boot + Thymeleaf web application** that allows users to explore countries from around the world.  
It fetches **live country data** (name, capital, region, population, languages, currencies, borders, and maps) using the [REST Countries API](https://restcountries.com/) and integrates **Google Maps** to help users easily view country locations.  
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
| **Google Maps**  | Map integration for country locations |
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

## 🌐 APIs Used

- [REST Countries API](https://restcountries.com/v3.1/all) - Provides live data about countries  
- [Google Maps](https://maps.google.com) - Provides map links to country locations

---

## 🧩 Future Improvements

- Add **dark mode**
- Add **favorite countries list**
- Implement **user authentication**
- Integrate **weather API** for each country

---

## 🤝 Contributing

1. Fork the project
2. Create a new branch:  
   ```bash
   git checkout -b feature/YourFeature
   ```
3. Commit your changes:  
   ```bash
   git commit -m "Added YourFeature"
   ```
4. Push to the branch:  
   ```bash
   git push origin feature/YourFeature
   ```
5. Create a Pull Request

---

## 🧑‍💻 Author

**Mxolisi Masina**  
📧 Email: andrewmasina2285@gmail.com  
💼 LinkedIn: [Your LinkedIn Profile](#)  
🐙 GitHub: [Mxolisi2285](https://github.com/Mxolisi2285)

---

## 📜 License

This project is licensed under the **MIT License**.  
You’re free to use, modify, and distribute this project.

