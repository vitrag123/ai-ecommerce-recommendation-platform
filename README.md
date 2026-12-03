# AI-Powered E-Commerce Platform with Personalized Recommendation Engine

A full-stack e-commerce demo built with **Java 17, Spring Boot, React, and a personalized recommendation engine**.

The application displays products, records user interactions, and recommends products using a transparent content-based scoring approach. It is an educational MVP that can be extended with machine-learning models, payments, inventory, and production authentication.

## Features

- Product catalog with category, description, tags, price, and popularity
- Product search by name, description, or category
- Record `VIEW`, `CLICK`, and `PURCHASE` interactions
- Personalized recommendations based on a user's interaction history
- Recommendation explanations and scores
- Responsive React interface
- H2 database for quick local setup
- Sample product data loaded automatically

## Technology stack

| Layer | Technology |
|---|---|
| Backend | Java 17, Spring Boot 3.4 |
| API | Spring Web |
| Persistence | Spring Data JPA |
| Database | H2 (local development) |
| Frontend | React, Vite |
| Recommendation logic | Content-based scoring |
| Build | Maven, npm |

## Architecture

```text
React UI
  |  HTTP / JSON
  v
Spring Boot REST API
  |--------------------|
  v                    v
Product Service   Interaction Service
  |                    |
  |                    v
  |              User interaction history
  |                    |
  v                    v
Product Repository -> Recommendation Engine
                           |
                           v
                  Ranked product recommendations
```

## Project structure

```text
ai-ecommerce-recommendation-platform/
├── backend/
│   ├── src/main/java/com/example/ecommerce/
│   │   ├── controller/
│   │   ├── dto/
│   │   ├── model/
│   │   ├── repository/
│   │   ├── service/
│   │   └── EcommerceApplication.java
│   ├── src/main/resources/application.yml
│   └── pom.xml
├── frontend/
│   ├── src/App.jsx
│   ├── src/main.jsx
│   ├── src/styles.css
│   ├── index.html
│   └── package.json
├── .gitignore
└── README.md
```

## Prerequisites

- Java 17+
- Maven 3.8+
- Node.js 18+
- npm
- Git

## Run locally

### 1. Start the backend

Open a terminal:

```bash
cd backend
mvn spring-boot:run
```

Backend URL: `http://localhost:8080`

H2 console: `http://localhost:8080/h2-console`

Use JDBC URL `jdbc:h2:mem:ecommerce`, username `sa`, and an empty password.

### 2. Start the frontend

Open a second terminal:

```bash
cd frontend
npm install
npm run dev
```

Open the URL printed by Vite, usually `http://localhost:5173`.

## REST API

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/products` | List products |
| GET | `/api/products?search=phone` | Search products |
| GET | `/api/recommendations/{userId}` | Get personalized recommendations |
| POST | `/api/interactions` | Record a user interaction |

Example interaction request:

```json
{
  "userId": "demo-user",
  "productId": 1,
  "type": "PURCHASE"
}
```

## How the recommendation engine works

This MVP uses a simple content-based scoring model:

1. It reads a user's recorded product interactions.
2. It builds category and tag preferences from those interactions.
3. It gives more weight to purchases than clicks, and clicks more than views.
4. It scores unseen products using category match, tag overlap, and product popularity.
5. It returns the highest-ranked products with a short explanation.

This is a rule-based recommendation baseline, **not a trained machine-learning model**. It is intentionally easy to understand and modify. A future version could use collaborative filtering, embeddings, or a learning-to-rank model.

## Tests

Run backend tests:

```bash
cd backend
mvn test
```

## Important limitations

This is a portfolio/learning MVP, not a production commerce system. It does not include real payment processing, order fulfilment, inventory reservation, production authentication, or a trained recommendation model. The demo uses a sample user ID in the frontend. Add proper authentication and authorization before using real user data.

## GitHub upload

From the project root:

```bash
git init
git add .
git status
git commit -m "Initial commit: AI e-commerce recommendation platform"
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/ai-ecommerce-recommendation-platform.git
git push -u origin main
```

Replace `YOUR-USERNAME` with your GitHub username. Check that no secrets or private data are staged before committing.

## Author

**Your Name**  
Java Full-Stack Developer | AI Enthusiast
