// src/pages/MyLecturersPage.jsx
import { useEffect, useState } from "react";
import client from "../api/client";

export default function MyLecturersPage() {
  const [lecturers, setLecturers] = useState([]);

  useEffect(() => {
    client.get("/api/my-lecturers")
      .then((res) => setLecturers(res.data))
      .catch((err) => console.error("Failed to fetch lecturers:", err));
  }, []);

  return (
    <div style={{ padding: "24px" }}>
      <h2>👨‍🏫 My Lecturers</h2>
      <div style={{
        display: "grid",
        gridTemplateColumns: "repeat(auto-fill, minmax(250px, 1fr))",
        gap: "20px",
        marginTop: "20px"
      }}>
        {lecturers.map((lec, index) => (
          <div key={index} style={{
            border: "1px solid #ccc",
            borderRadius: "10px",
            padding: "16px",
            boxShadow: "0 2px 6px rgba(0,0,0,0.1)"
          }}>
            <h3>{lec.name}</h3>
            <p><strong>Email:</strong> {lec.email}</p>
            <p><strong>Subject:</strong> {lec.subject}</p>
          </div>
        ))}
      </div>
    </div>
  );
}
