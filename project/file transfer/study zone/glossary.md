### 🔹 Term Name: `Flask`

---

#### 📘 Definition & Working:

**Flask** is a **Python-based micro web framework** used for building web apps and APIs. It's minimalist — giving just the essentials — and lets you plug in anything else you need.

**Core Concepts & Syntax:**
- `from flask import Flask, request, render_template, jsonify`
- `app = Flask(__name__)`
- `@app.route("/")` – Define URL routes
- `request.form`, `request.files`, `request.args` – Accessing client data
- `render_template("index.html")` – HTML rendering via Jinja2
- `jsonify(data)` – Return JSON responses
- `app.run(debug=True)` – Start dev server

---

#### 🧩 Why We Use It:

- 🧠 Very beginner-friendly and readable.
- 🧩 Ideal for **custom control** over project structure and flow.
- ⚡ Excellent for **quick prototyping** or **API-first development**.
- 📦 Perfect for lightweight use-cases or microservices.
- 🔌 Extensions available: `Flask-Login`, `Flask-Mail`, `Flask-SQLAlchemy`, etc.

---

#### 🔁 Comparison with Alternatives:

| Framework      | Pros                                                                 | Cons                                                                      |
|----------------|----------------------------------------------------------------------|---------------------------------------------------------------------------|
| **Flask**      | ✅ Lightweight and modular<br>✅ Full control<br>✅ Easy to learn      | ❌ No async support<br>❌ Manual setup for advanced features               |
| **FastAPI**    | ✅ Async/await built-in<br>✅ Auto-Docs with Swagger<br>✅ Type safety | ❌ More complex internals<br>❌ Slightly steeper learning curve            |
| **Django**     | ✅ Batteries-included<br>✅ Built-in admin and ORM                    | ❌ Heavyweight for small apps<br>❌ Opinionated structure                  |
| **Express.js** | ✅ Fast and JS-based<br>✅ Massive NPM ecosystem                      | ❌ JS may be harder to debug<br>❌ Less structured by default              |