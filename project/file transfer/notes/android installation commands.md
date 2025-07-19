```bash
# 1. Update and upgrade Termux packages
pkg update -y && pkg upgrade -y

# 2. Install Git and Python
pkg install git python -y

# 3. Upgrade pip
pip install --upgrade pip

# 4. Clone your private GitHub repo (redacted token)
git clone https://github.com/P7XCKD/lanvan.git

# 5. Enter project folder
cd lanvan

# 6. Install FastAPI dependencies
pip install fastapi uvicorn jinja2 aiofiles python-multipart

# 7. Install Werkzeug (used by Flask and still sometimes required)
pip install werkzeug

# 8. Install Rust (required for some packages like `pydantic-core`)
pkg install rust -y

```

> [!attention] Dont Install waitress
> current setup messed up waitress part for Android termux



Android App takes 522 MB Excluding termux


***
stable aes branch 
pip install cryptography 

pip install waitress 