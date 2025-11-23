import { useState } from "react";
import axios from "axios";

export default function FileUpload() {
  const [file, setFile] = useState(null);
  const [status, setStatus] = useState("");

  const upload = async () => {
    if (!file) return;

    let formData = new FormData();
    formData.append("file", file);

    try {
      setStatus("Uploading…");
      const res = await axios.post("http://localhost:8080/api/documents/upload", formData);
      setStatus("Success: " + res.data);

    } catch {
      setStatus("Error uploading file");
    }
  };

  return (
    <div className="border p-6 rounded bg-white shadow max-w-lg">
      <input
        type="file"
        onChange={(e) => setFile(e.target.files[0])}
        className="mb-4"
      />

      <button
        onClick={upload}
        className="bg-blue-600 text-white px-4 py-2 rounded"
      >
        Upload
      </button>

      <p className="mt-4 text-gray-700">{status}</p>
    </div>
  );
}
