import MessageBubble from "./MessageBubble";

export default function ChatWindow({ messages }) {
  return (
    <div className="flex-1 overflow-y-auto p-4 bg-gray-100">
      {messages.map((m, idx) => (
        <MessageBubble key={idx} sender={m.sender} text={m.text} />
      ))}
    </div>
  );
}
