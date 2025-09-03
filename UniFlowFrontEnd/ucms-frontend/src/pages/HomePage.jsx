// src/pages/HomePage.jsx
import { useNavigate } from "react-router-dom";
import { useAuth } from "../auth/AuthProvider";

export default function HomePage() {
  const navigate = useNavigate();
  const { user, signOut } = useAuth(); // get user info and logout function

  return (
    <div style={{
      display: "flex",
      justifyContent: "center",
      alignItems: "center",
      height: "100vh",
      backgroundColor: "#f4f6f8",
    }}>
      <div style={{
        background: "#fff",
        padding: "40px",
        borderRadius: "12px",
        boxShadow: "0 4px 12px rgba(0, 0, 0, 0.1)",
        width: "400px",
        textAlign: "center"
      }}>
        <h2 style={{ marginBottom: "16px" }}>
          Welcome{user?.firstName ? `, ${user.firstName}` : ""} to <span style={{ color: "#1976d2" }}>UNI FLOW 🎓</span>
        </h2>
        <p style={{ marginBottom: "24px", color: "#555" }}>
          Select an option below to get started:
        </p>

        {/* Buttons */}
        <div style={{ display: "flex", flexDirection: "column", gap: "12px" }}>
          <button
            onClick={() => navigate("/register-course")}
            style={buttonStyle}
          >
            Register for Courses
          </button>

          <button
            onClick={() => navigate("/my-courses")}
            style={buttonStyle}
          >
             Course  Grades
          </button>

          <button
            onClick={() => navigate("/my-course-list")}
            style={buttonStyle}
          >
            My Courses
          </button>
              <button onClick={() => navigate("/my-lecturers")}             style={buttonStyle}
>
  View Lecturers
</button>
        </div>
    

        {/* Logout */}
        <div style={{ marginTop: "24px" }}>
          <button
            onClick={signOut}
            style={{
              padding: "8px 16px",
              backgroundColor: "#e53935",
              color: "white",
              border: "none",
              borderRadius: "6px",
              cursor: "pointer",
              fontSize: "14px"
            }}
          >
            Logout
          </button>
        </div>
      </div>
    </div>
  );
}

const buttonStyle = {
  padding: "10px 20px",
  backgroundColor: "#1976d2",
  color: "white",
  border: "none",
  borderRadius: "6px",
  cursor: "pointer",
  fontSize: "16px",
};
