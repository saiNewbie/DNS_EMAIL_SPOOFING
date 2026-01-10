import React, { useState } from "react";
import api from "../api";

export default function EmailCheck() {
  const [from, setFrom] = useState("");
  const [subject, setSubject] = useState("");
  const [body, setBody] = useState("");
  const [result, setResult] = useState(null);

  const handleCheck = async () => {
    try {
      const res = await api.post("/email", { from, subject, body });
      setResult(res.data);
    } catch (err) {
      alert("Error checking email!");
    }
  };

  return (
    <div className="card">
      <h2>📨 Email Spoofing Detection</h2>
      <input
        type="text"
        placeholder="From: sender@example.com"
        value={from}
        onChange={(e) => setFrom(e.target.value)}
      />
      <input
        type="text"
        placeholder="Subject"
        value={subject}
        onChange={(e) => setSubject(e.target.value)}
      />
      <textarea
        placeholder="Email body..."
        value={body}
        onChange={(e) => setBody(e.target.value)}
      />
      <button onClick={handleCheck}>Check Email</button>

      {result && (
        <div className="result">
          <p><b>Domain:</b> {result.domain}</p>
          <p><b>Suspicious:</b> {result.suspicious ? "Yes" : "No"}</p>
          <p><b>Message:</b> {result.message}</p>
          <p><b>Source:</b> {result.source}</p>
        </div>
      )}
    </div>
  );
}
