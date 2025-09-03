// api/auth.js
import api from "./client";

export async function login(body) {
  const { data } = await api.post("/api/auth/login", body);
  localStorage.setItem("access_token", data.token);
  return data;
}

export async function me() {
  const { data } = await api.get("/api/auth/me");
  return data;
}

export function logout() {
  localStorage.removeItem("access_token");
}

export function register(data) {
  return api.post("/api/auth/register", data).then(res => res.data); // ✅ fixed
}
