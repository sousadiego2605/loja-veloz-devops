from fastapi import FastAPI

app = FastAPI()

@app.get("/estoque")
def read_estoque():
    return {"status": "Serviço de Estoque rodando (Python/FastAPI)!"}

@app.get("/health")
def health_check():
    return {"status": "ok"}