🖥️ RAG Frontend (React + Vite)

This is the web-based UI for the RAG-QA Application.

Users can:

Upload documents

Ask questions

View answers from the LLM

See referenced chunks retrieved from Pinecone

View loading indicators

🚀 Tech Stack

React (Vite)

Bootstrap 5

Axios

JavaScript (JSX)

📦 Install Dependencies
npm install

▶️ Run Development Server
npm run dev


Runs at:

http://localhost:5173

⚙️ Configuration

The backend API URL is defined in:

src/api/api.js


Example:

export const API_BASE_URL = "http://localhost:8080/api";

📂 Project Structure
src/
├── pages/
│   ├── UploadPage.jsx
│   └── ChatPage.jsx
│
├── components/
│   ├── Loader.jsx
│   └── Navbar.jsx
│
├── api/
│   └── api.js
│
└── App.jsx

📄 Available Pages
📁 Upload Page

Upload PDF / DOCX / TXT

Shows loader while processing

Sends file to backend

💬 Chat Page

Ask questions

Shows loading indicator

Displays LLM answer

Shows Pinecone-matched chunks