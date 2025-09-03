import { useEffect, useState } from "react";
import client from "../api/client";

export default function CourseRegisterPage() {
  const [courses, setCourses] = useState([]);
  const [selectedCourseId, setSelectedCourseId] = useState("");
  const [message, setMessage] = useState("");
  const [submitting, setSubmitting] = useState(false);

  const userEmail = localStorage.getItem("email");

  useEffect(() => {
    client.get("/api/courses")
      .then((res) => setCourses(res.data))
      .catch(() => setMessage("❌ Failed to load courses"));
  }, []);

  const register = async () => {
    if (!selectedCourseId) return;
    setSubmitting(true);
    setMessage("");

    try {
      await client.post("/api/register-course", {
        courseId: selectedCourseId,
        studentEmail: userEmail,
      });
      setMessage("✅ Registered successfully!");
    } catch {
      setMessage("❌ Registration failed.");
    } finally {
      setSubmitting(false);
    }
  };

  return (
    <div
      style={{
        padding: "40px",
        maxWidth: "500px",
        margin: "auto",
        fontFamily: "Arial, sans-serif",
        background: "#f8f9fa",
        borderRadius: "10px",
        boxShadow: "0 0 10px rgba(0,0,0,0.1)",
      }}
    >
      <h2 style={{ textAlign: "center", marginBottom: "24px" }}>
        📚 Register for a Course
      </h2>

      {message && (
        <div
          style={{
            marginBottom: "20px",
            padding: "12px 16px",
            borderRadius: "6px",
            backgroundColor: message.includes("✅") ? "#d4edda" : "#f8d7da",
            color: message.includes("✅") ? "#155724" : "#721c24",
            border: `1px solid ${
              message.includes("✅") ? "#c3e6cb" : "#f5c6cb"
            }`,
          }}
        >
          {message}
        </div>
      )}

      <label style={{ display: "block", marginBottom: "8px", fontWeight: "bold" }}>
        Select a course:
      </label>

      <select
        value={selectedCourseId}
        onChange={(e) => setSelectedCourseId(e.target.value)}
        style={{
          width: "100%",
          padding: "10px",
          fontSize: "16px",
          borderRadius: "6px",
          border: "1px solid #ccc",
          marginBottom: "20px",
        }}
      >
        <option value="">-- Select a course --</option>
        {courses.map((course) => (
          <option key={course.id} value={course.id}>
            {course.code} - {course.title}
          </option>
        ))}
      </select>

      <button
        onClick={register}
        disabled={!selectedCourseId || submitting}
        style={{
          width: "100%",
          padding: "12px",
          fontSize: "16px",
          backgroundColor: selectedCourseId ? "#007bff" : "#ccc",
          color: "#fff",
          border: "none",
          borderRadius: "6px",
          cursor: selectedCourseId ? "pointer" : "not-allowed",
        }}
      >
        {submitting ? "Registering..." : "Register"}
      </button>
    </div>
  );
}
