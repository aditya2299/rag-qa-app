📘 RAG Backend (Spring Boot)

This is the backend API for the RAG-QA Application.
It handles:

File upload

Text extraction

Chunking

Generating embeddings (via Python service)

Storing vectors in Pinecone

Querying Pinecone for relevant chunks

Generating answers using a local LLM (Ollama)

Storing metadata in PostgreSQL

🚀 Tech Stack

Java 17

Spring Boot 3

Spring Data JPA

PostgreSQL

Pinecone Java SDK

REST API

Ollama (local LLM) via Python service

📂 Project Structure
src/
├── controller/
├── service/
├── repository/
├── entity/
└── util/

⚙️ Setup
1️⃣ Create application.properties

Create:

src/main/resources/application.properties


Add:

# PostgreSQL
spring.datasource.url=jdbc:postgresql://localhost:5432/ragdb
spring.datasource.username=postgres
spring.datasource.password=yourpassword
spring.jpa.hibernate.ddl-auto=update

# Pinecone
pinecone.api.key=YOUR_PINECONE_KEY
pinecone.index.name=YOUR_INDEX

# File Upload Path
file.upload-dir=uploads

# Python Embedding + LLM Service
python.embedding.url=http://localhost:5000/embed
python.llm.url=http://localhost:5000/generate

# CORS
spring.web.cors.allowed-origins=http://localhost:5173

▶️ Running the Backend
mvn spring-boot:run


Backend runs at:

http://localhost:8080

📡 API Endpoints
Upload Document
POST /api/documents/upload


Body: multipart/form-data

Ask a Question
POST /api/query


Body:

{
  "question": "What is the architecture?",
  "topK": 5
}

🧠 RAG Pipeline (Backend)
Upload

Extract text

Chunk text

Generate embeddings

Store embeddings in Pinecone

Store metadata in PostgreSQL

Query

Embed question

Search Pinecone for top-K chunks

Build prompt

Call Python LLM service

Return answer + matched chunks

📦 Build
mvn clean package


Produces:

target/rag-backend.jar


Run:

java -jar target/rag-backend.jar