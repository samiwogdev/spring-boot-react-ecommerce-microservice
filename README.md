# 🛍️ Spring Boot + React Microservices — eCommerce (Personal Project)

A production-style, portfolio eCommerce app built as a **microservices** system with **Spring Boot** (Java) and **React**.  
It demonstrates secure auth (OAuth2 + username/password), resilient inter-service comms, caching, CI/CD, and containerized local development.

> 🔗 **Live Demo:** `https://your-demo-url.example`  
> 📦 **GitHub Repo:** `https://github.com/your-username/spring-boot-react-ecommerce-app`  
> 🖼️ **Architecture Diagram:** `docs/architecture.png`

---

## ✨ Highlights (What I built & why it matters)

- **Auth two ways:** Google OAuth 2.0 + classic username/password, with secure cookie storage.
- **Search UX that converts:** Prefix search suggestions + filters, sort, and pagination.
- **Performance:** API responses cached in **Redis** to reduce DB load and improve TTFB.
- **Payments end-to-end:** **Stripe** checkout flow with test cards and webhooks (optional local mode).
- **Media at scale:** Product images stored via **Cloudinary** (CDN).
- **Dev experience:** One-command **Docker Compose** spin-up, env-driven config, seed data.
- **Testing:** Integration tests with Spring Boot Test & RestAssured; frontend unit tests with React Testing Library.
- **CI-ready:** Containerized build; can deploy to **Heroku (container stack)**, **Render**, or **Fly.io**.

---

## 🧩 Services & Frontend

### `react-ui` — Customer Web App
- **Stack:** React, Material-UI (+ a few Semantic UI widgets), Axios, React Router
- **Features:** Login (Google or email), product search/sort/filter, cart, checkout, responsive UI
- **State:** Cookies for auth + cart; local storage for minor preferences

### `common-data-service` — Products, Categories, Orders
- **Stack:** Spring Boot, Spring Data JPA, **MySQL**
- **Features:** Products CRUD, categories, order placement, pagination & sorting
- **Perf:** **Redis** cache for hot endpoints (products list, categories)

### `auth-service` — User Accounts & Auth
- **Stack:** Spring Boot, Spring Security, Spring Data JPA, **MySQL**
- **Features:** Registration, password login, token issuance & cookie handling
- **OAuth2:** Google Login (optional—falls back to username/password)

### `payment-service` — Stripe Integration
- **Stack:** Spring Boot
- **Features:** Create payment intents, confirm payments; optional Stripe webhook handler

### `search-suggestion-service` — Typeahead
- **Stack:** Spring Boot
- **Features:** Generates in-memory prefix map from DB data and serves suggestions with millisecond latency

> Inter-service communication is REST over HTTP; services are decoupled and containerized for independent deployability.

---

## 🗃️ Tech Stack

**Frontend:** React, Material-UI, Semantic UI, Axios  
**Backend:** Spring Boot 2.x, Spring Web, Spring Security, Spring Data JPA  
**Data:** MySQL, Redis  
**Cloud/3rd-party:** Stripe (payments), Cloudinary (images), Google OAuth 2.0  
**Infra/Dev:** Docker, Docker Compose, Shell scripts, (optional) Heroku container stack / Render / Fly.io  
**Testing:** JUnit 5, Spring Boot Test, RestAssured, React Testing Library, Jest

---

## 🧪 Test Cards (Stripe)

- **Card:** `4242 4242 4242 4242`  
  **Expiry:** any future date · **CVC:** any 3 digits

---

## 🚀 Quick Start (Local, Docker)

1. **Clone**
   ```bash
   git clone https://github.com/your-username/spring-boot-react-ecommerce-app.git
   cd spring-boot-react-ecommerce-app
   ```

2. **Configure environment**
   - Copy `.env-sample` → `.env` and fill values:
     ```
     # Frontend
     REACT_APP_API_BASE_URL=http://localhost:8080
     REACT_APP_STRIPE_PUBLISH_KEY=pk_test_xxx
     REACT_APP_GOOGLE_AUTH_CLIENT_ID=your_google_client_id.apps.googleusercontent.com

     # Common variables (override per service if you like)
     MYSQL_HOST=db
     MYSQL_PORT=3306
     MYSQL_USER=ecom
     MYSQL_PASSWORD=ecom_pass
     MYSQL_DB=ecom_db

     REDIS_HOST=redis
     REDIS_PORT=6379

     CLOUDINARY_CLOUD_NAME=your_cloud
     CLOUDINARY_API_KEY=your_key
     CLOUDINARY_API_SECRET=your_secret

     # Backend secrets
     JWT_SECRET=change-me
     STRIPE_SECRET_KEY=sk_test_xxx
     ```

3. **Run everything**
   ```bash
   ./start-all.sh
   # or:
   docker compose up --build
   ```

4. **Open the app**
   - Frontend: http://localhost:3000  
   - APIs (examples):  
     - Common Data: http://localhost:8081  
     - Auth: http://localhost:8082  
     - Payment: http://localhost:8083  
     - Search: http://localhost:8084  
     (Ports configurable in `docker-compose.yml`)

5. **Stop & clean**
   ```bash
   ./stop-all.sh
   # or:
   docker compose down -v
   ```

---

## 🔐 OAuth & Payments (Optional but Recommended)

- **Google OAuth 2.0**
  - Create a “Web application” client in Google Cloud Console.
  - Add authorized origins: `http://localhost:3000`
  - Put the **Client ID** into `.env` → `REACT_APP_GOOGLE_AUTH_CLIENT_ID`

- **Stripe**
  - Create a Stripe account, get **Publishable** and **Secret** keys.
  - Add to `.env` → `REACT_APP_STRIPE_PUBLISH_KEY`, `STRIPE_SECRET_KEY`
  - (Optional) Expose a webhook endpoint in `payment-service` and register it in Stripe CLI.

> App still runs without these; related features are disabled gracefully.

---

## 🧱 Database & Seed Data

- On first run, the services auto-create schemas (DDL) and seed sample products/categories.  
- You can customize seed data under `*/src/main/resources/data.sql`.

---

## 🧰 Developer Scripts

```bash
# Build all services (backend)
./mvnw clean package -DskipTests

# Run a single service locally (example)
cd services/common-data-service && ./mvnw spring-boot:run

# Frontend (dev mode)
cd react-ui && npm install && npm start
```

---

## ✅ Testing

- **Backend:** JUnit 5 + Spring Boot Test + RestAssured for API tests  
- **Frontend:** Jest + React Testing Library  
- **How to run:**
  ```bash
  ./mvnw test
  cd react-ui && npm test
  ```

---

## ☁️ Deployment

### Heroku (Container Stack)
```bash
heroku stack:set container -a <app-name>
heroku container:login
heroku container:push web -a <app-name>
heroku container:release web -a <app-name>
```
- Add a managed MySQL (or ClearDB), set `DATABASE_URL`/env vars.
- Add Redis add-on (or point to external Redis).
- Set all config vars from `.env`.

### Render / Fly.io
- Build from Dockerfiles per service or use a multi-service setup via Docker Compose equivalents.
- Provision MySQL + Redis, copy env vars.

---

## 🔍 Architecture Notes

- **Security:** HTTP-only cookies for tokens, CSRF protection where applicable, strict CORS in non-dev.
- **Caching:** Redis for product lists, categories, and suggestions.
- **Resilience:** Timeouts/retries on cross-service calls (via `RestTemplate/WebClient` configs).
- **Observability (optional):** Actuator health, request logging, basic metrics.

---

## 🧭 Roadmap

- [ ] Add API Gateway (Spring Cloud Gateway) and central auth delegation  
- [ ] Add rate limiting on public endpoints  
- [ ] Replace in-memory suggestions with Elasticsearch for search + analytics  
- [ ] Add Testcontainers for ephemeral MySQL/Redis in CI  
- [ ] Add GitHub Actions CI (build, test, docker publish)

---

## 🙋 About This Project

This is a **solo portfolio project** I built to showcase:
- Designing microservices around clear domain boundaries
- Implementing secure auth flows and payment integration
- Performance-minded caching & pagination
- Containerized dev & straightforward deploys

If you’d like a quick walkthrough, I’m happy to jump on a call and demo the flows (login, browse, cart, checkout, and admin CRUD).

---

## 📫 Contact

**Samuel Ogunbodede**  
- Email: `you@example.com`  
- LinkedIn: `https://www.linkedin.com/in/your-profile`  
- Portfolio: `https://your-portfolio.example`

---

### License
MIT
