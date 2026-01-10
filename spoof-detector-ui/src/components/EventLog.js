import React, { useEffect, useState } from "react";
import api from "../api";

export default function EventLog() {
  const [events, setEvents] = useState([]);

  const fetchEvents = async () => {
    try {
      const res = await api.get("/history");
      setEvents(res.data.reverse()); // show latest first
    } catch (err) {
      console.error("Failed to fetch event log:", err);
    }
  };

  useEffect(() => {
  fetchEvents();
  const interval = setInterval(fetchEvents, 5000); // refresh every 5 seconds
  return () => clearInterval(interval);
}, []);

  return (
    <div className="card">
      <h2>🧾 Event Log</h2>
      {events.length === 0 ? (
        <p>No detection history yet.</p>
      ) : (
        <table className="event-table">
          <thead>
            <tr>
              <th>Domain</th>
              <th>Suspicious</th>
              <th>Message</th>
              <th>Source</th>
              <th>Time</th>
            </tr>
          </thead>
          <tbody>
            {events.map((e, i) => (
              <tr key={i}>
                <td>{e.domain}</td>
                <td style={{ color: e.suspicious ? "red" : "green" }}>
                  {e.suspicious ? "Yes" : "No"}
                </td>
                <td>{e.message}</td>
                <td>{e.source}</td>
                <td>{e.timestamp || "—"}</td>
              </tr>
            ))}
          </tbody>
        </table>
      )}
    </div>
  );
}