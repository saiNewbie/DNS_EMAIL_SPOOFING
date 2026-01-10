import React, { useState } from "react";
import api from "../api";

export default function DnsCheck() {
  const [domain, setDomain] = useState("");
  const [result, setResult] = useState(null);

  const handleCheck = async () => {
    try {
      const res = await api.get(`/dns?domain=${domain}`);
      setResult(res.data);
    } catch (err) {
      alert("Error checking DNS!");
    }
  };

  return (
    <div className="card">
      <h2>🔍 DNS Spoofing Detection</h2>
      <input
        type="text"
        placeholder="Enter domain (e.g. gmail.com)"
        value={domain}
        onChange={(e) => setDomain(e.target.value)}
      />
      <button onClick={handleCheck}>Check DNS</button>

      {result && (
        <div className="result">
          <p><b>Domain:</b> {result.domain}</p>
          <p><b>Suspicious:</b> {result.suspicious ? "Yes" : "No"}</p>
          <p><b>Message:</b> {result.message}</p>
          <p><b>Source:</b> {result.source}</p>
          {result.ips && (
            <p><b>IPs:</b> {result.ips.join(", ")}</p>
          )}
        </div>
      )}
    </div>
  );
}
