import React from "react";
import DnsCheck from "./components/DnsCheck";
import EmailCheck from "./components/EmailCheck";
import EventLog from "./components/EventLog";
import "./App.css";

function App() {
  return (
    <div className="App">
      <h1>🛡️ DNS & Email Spoofing Detector</h1>
      <DnsCheck />
      <EmailCheck />
      <EventLog />
    </div>
  );
}

export default App;
