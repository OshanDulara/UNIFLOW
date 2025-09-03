import React from "react";
import ReactDOM from "react-dom/client";
import { createBrowserRouter, RouterProvider } from "react-router-dom";
import AuthProvider from "./auth/AuthProvider";
import ProtectedRoute from "./auth/ProtectedRoute";
import LoginPage from "./auth/LoginPage";
import RegisterPage from "./auth/RegisterPage";
import HomePage from "./pages/HomePage";
import CourseRegisterPage from "./pages/CourseRegisterPage";
import RegisteredCoursesPage from "./pages/RegisteredCoursesPage";
import MyCoursesPage from "./pages/MyCoursesPage";
import MyLecturersPage from "./pages/MyLecturersPage";

// ✅ Define your router
const router = createBrowserRouter([
  { path: "/login", element: <LoginPage /> },
  { path: "/register", element: <RegisterPage /> },
  {
    element: <ProtectedRoute />,
    children: [
      { path: "/", element: <HomePage /> },
      { path: "/register-course", element: <CourseRegisterPage /> },
      {
  path: "/my-courses",
  element: <RegisteredCoursesPage />
},
 { path: "/my-course-list", element: <MyCoursesPage /> } 
 ,
{
  path: "/my-lecturers",
  element: <MyLecturersPage />
}
// {
//   path: "/course-grades",
//   element: <CourseGradesPage />
// }
    ],
  },
]);

// ✅ Mount the app into the root element
ReactDOM.createRoot(document.getElementById("root")).render(
  <React.StrictMode>
    <AuthProvider>
      <RouterProvider router={router} />
    </AuthProvider>
  </React.StrictMode>
);
