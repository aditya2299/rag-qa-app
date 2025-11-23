import React from "react";
import { BrowserRouter as Router, Routes, Route, Link } from "react-router-dom";
import UploadPage from "./pages/UploadPage";
import ChatPage from "./pages/ChatPage";

function App() {
  return (
    <Router>
      <nav className="navbar navbar-expand-lg navbar-light bg-light">
        <div className="container">
          <Link className="navbar-brand" to="/">RAG QA</Link>
          <div>
            <Link className="btn btn-outline-primary me-2" to="/upload">Upload</Link>
            <Link className="btn btn-outline-success" to="/chat">Chat</Link>
          </div>
        </div>
      </nav>

      <Routes>
        <Route path="/upload" element={<UploadPage />} />
        <Route path="/chat" element={<ChatPage />} />
        <Route path="/" element={<UploadPage />} />
      </Routes>
    </Router>
  );
}

export default App;
