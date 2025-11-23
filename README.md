📘 RAG-QA Application

A full-stack Retrieval-Augmented Generation (RAG) system that allows users to upload documents, generate embeddings, store and search using Pinecone, and query using a local LLM (LLaMA via Ollama).
Built with:

Backend: Spring Boot (Java)

Frontend: React + Bootstrap

Vector DB: Pinecone

Embeddings: Local Python Flask service (SentenceTransformers)

LLM: Ollama (Llama 3.2 1B)

Storage DB: PostgreSQL (for document metadata only)

🎯 Features
🔹 Upload Documents

Extract text from PDF, DOCX, TXT

Chunk text

Store chunk embeddings in Pinecone

Store document metadata in PostgreSQL

🔹 Ask Questions

Query embeddings using Pinecone

Build context-aware prompt

Use Ollama (local LLM) for generating answers

Return final answer + matched chunks

🔹 Frontend Web UI

Upload documents

Ask questions in chat format

Beautiful UI with Bootstrap

Loader while uploading/querying

📂 Project Structure
rag-qa-app/
│
├── backend/              # Spring Boot backend
│   ├── src/
│   ├── pom.xml
│   └── README.md
│
├── frontend/             # React (Vite) frontend
│   ├── src/
│   ├── package.json
│   └── README.md
│
├── python-service/       # Flask service for embeddings + LLM generation
│   ├── embedding_service.py
│   ├── venv/
│   └── requirements.txt
│
└── README.md             # This file

🚀 Quick Start
1️⃣ Backend Setup (Spring Boot)
Environment Variables

Create:

backend/src/main/resources/application.properties


Add:

spring.datasource.url=jdbc:postgresql://localhost:5432/ragdb
spring.datasource.username=postgres
spring.datasource.password=yourpassword

pinecone.api.key=YOUR_PINECONE_KEY
pinecone.index.name=YOUR_PINECONE_INDEX
file.upload-dir=uploads

Run backend
cd backend
mvn spring-boot:run


Backend runs at:

http://localhost:8080

2️⃣ Python Embedding + LLM Service
Install dependencies
cd python-service
pip install -r requirements.txt

Start the service
python embedding_service.py

Endpoints
Route	Method	Description
/embed	POST	Generate embeddings
/generate	POST	Generate answer via Ollama

Runs at:

http://localhost:5000

3️⃣ Start Ollama (LLM)
Install

https://ollama.com/download

Pull model (small, fast)
ollama pull llama3.2:1b

4️⃣ Frontend Setup
cd frontend
npm install
npm run dev


Frontend runs at:

http://localhost:5173

📡 API Flow
1. Upload File

Frontend → Backend:

POST /api/documents/upload


Backend flow:

Extract text

Chunk text

Fetch embeddings (Python service)

Store embeddings → Pinecone

Save metadata → PostgreSQL

2. Query

Frontend → Backend:

POST /api/query


Backend flow:

Generate embedding for question

Retrieve similar chunks from Pinecone

Build prompt

Call Python service → /generate

Return answer + chunks

🧪 Sample Prompts
What does the document say about database architecture?

Summarize the key points from the uploaded files.

🛠 Tech Stack
Backend

Java 17

Spring Boot

Spring JPA

PostgreSQL

Pinecone Java SDK

ML / Infra

SentenceTransformers

Pinecone vector database

Ollama (Llama3.2 1B)

Flask

Frontend

React (Vite)

Bootstrap

Axios