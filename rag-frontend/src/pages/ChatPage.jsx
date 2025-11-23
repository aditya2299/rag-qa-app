import React, { useState } from "react";

export default function ChatPage() {
  const [question, setQuestion] = useState("");
  const [answer, setAnswer] = useState("");
  const [loading, setLoading] = useState(false);

  const handleSubmit = async () => {
    if (!question) return;

    setLoading(true);
    try {
      const res = await fetch("http://localhost:8080/api/query", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ question, topK: 5 }),
      });
      const data = await res.json();
      setAnswer(data.answer);
    } catch (err) {
      console.error(err);
      setAnswer("Failed to get response.");
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="container mt-5">
      <h2>Ask a Question</h2>
      <div className="mb-3">
        <input
          type="text"
          className="form-control"
          value={question}
          onChange={(e) => setQuestion(e.target.value)}
          placeholder="Type your question..."
        />
      </div>
      <button className="btn btn-success" onClick={handleSubmit} disabled={loading}>
        {loading ? "Generating..." : "Ask"}
      </button>

      {answer && (
        <div className="card mt-3">
          <div className="card-body">{answer}</div>
        </div>
      )}
    </div>
  );
}
