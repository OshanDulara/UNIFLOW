import { useEffect, useState } from "react";
import client from "../api/client";

export default function RegisteredCoursesPage() {
  const [courses, setCourses] = useState([]);

  useEffect(() => {
    client.get("/api/registrations/my-courses")
      .then(res => setCourses(res.data))
      .catch(err => console.error("Failed to fetch courses:", err));
  }, []);

  return (
    <div style={{ padding: 24 }}>
      <h2>📚 My Registered Courses & Grades</h2>

      {courses.length === 0 ? (
        <p>No courses found.</p>
      ) : (
        <table style={{
          width: "100%",
          borderCollapse: "collapse",
          marginTop: "20px"
        }}>
          <thead style={{ backgroundColor: "#f2f2f2" }}>
            <tr>
              <th style={thStyle}>Code</th>
              <th style={thStyle}>Title</th>
              <th style={thStyle}>Credits</th>
              <th style={thStyle}>Grade</th>
            </tr>
          </thead>
          <tbody>
            {courses.map((c, idx) => (
              <tr key={idx}>
                <td style={tdStyle}>{c.code}</td>
                <td style={tdStyle}>{c.title}</td>
                <td style={tdStyle}>{c.credits}</td>
                <td style={tdStyle}>{c.grade}</td>
              </tr>
            ))}
          </tbody>
        </table>
      )}
    </div>
  );
}

const thStyle = {
  padding: "12px",
  textAlign: "left",
  borderBottom: "2px solid #ccc"
};

const tdStyle = {
  padding: "10px",
  borderBottom: "1px solid #eee"
};
