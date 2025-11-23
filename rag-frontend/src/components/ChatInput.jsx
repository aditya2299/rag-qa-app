import { useState } from "react";

export default function ChatInput({ onSend }) {
  const [text, setText] = useState("");

  const send = () => {
    if (!text.trim()) return;
    onSend(text);
    setText("");
  };

  return (
    <div className="p-4 bg-white border-t flex gap-2">
      <input
        className="flex-1 border rounded px-4 py-2"
        value={text}
        onChange={(e) => setText(e.target.value)}
        placeholder="Ask a question..."
        onKeyDown={(e) => e.key === "Enter" && send()}
      />
      <button
        className="bg-blue-600 text-white px-4 py-2 rounded"
        onClick={send}
      >
        Send
      </button>
    </div>
  );
}
