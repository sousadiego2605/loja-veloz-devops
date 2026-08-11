from fastapi import FastAPI

app = FastAPI()

@app.get("/pagamentos")
def read_pagamentos():
    return {"status": "Serviço de Pagamentos rodando (Python/FastAPI)!"}

@app.get("/health")
def health_check():
    return {"status": "ok"}