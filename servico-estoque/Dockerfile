FROM python:3.11-slim

WORKDIR /app

# Usuário não-root (Segurança)
RUN useradd -m appuser
USER appuser

# Instalação das dependências
COPY requirements.txt .
RUN pip install --no-cache-dir -r requirements.txt

COPY app.py .

EXPOSE 8000
CMD ["python", "-m", "uvicorn", "app:app", "--host", "0.0.0.0", "--port", "8000"]