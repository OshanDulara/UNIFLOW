import React, { useEffect, useState } from "react";
import client from "../api/client";
import {
  BarChart, Bar, XAxis, YAxis, CartesianGrid, Tooltip, ResponsiveContainer
} from "recharts";

export default function MyCoursesPage() {
  const [courses, setCourses] = useState([]);

  useEffect(() => {
    client.get("/api/my-courses")
      .then(res => setCourses(res.data))
      .catch(err => console.error("Failed to fetch courses", err));
  }, []);

  // Dummy data for chart (can also be based on `courses`)
  const chartData = courses.map(course => ({
    name: course.code,
    credits: course.credits,
  }));

  return (
    <div style={{ padding: "24px" }}>
      <h2>📚 My Courses</h2>

      {/* Cards grid */}
      <div style={{
        display: "grid",
        gridTemplateColumns: "repeat(auto-fill, minmax(250px, 1fr))",
        gap: "16px",
        marginTop: "20px"
      }}>
        {courses.map(course => (
          <div key={course.id} style={{
            border: "1px solid #ccc",
            borderRadius: "8px",
            padding: "16px",
            boxShadow: "0 2px 5px rgba(0,0,0,0.1)"
          }}>
            <h3>{course.code}: {course.title}</h3>
            <p>Credits: {course.credits}</p>
            <p>Subject: {course.subject?.name}</p>
          </div>
        ))}
      </div>

      {/* Chart */}
      <div style={{ marginTop: "40px" }}>
        <h3>📊 Credit Distribution</h3>
        <ResponsiveContainer width="100%" height={300}>
          <BarChart data={chartData}>
            <CartesianGrid strokeDasharray="3 3" />
            <XAxis dataKey="name" />
            <YAxis />
            <Tooltip />
            <Bar dataKey="credits" fill="#8884d8" />
          </BarChart>
        </ResponsiveContainer>
      </div>
    </div>
  );
}
