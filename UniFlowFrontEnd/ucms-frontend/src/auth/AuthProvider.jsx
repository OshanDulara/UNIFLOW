import React, { createContext, useContext, useEffect, useState } from "react";
import { me, logout } from "../api/auth";

const AuthCtx = createContext(null);

export default function AuthProvider({ children }) {
  const [user, setUser] = useState(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
const token = localStorage.getItem("token");
    if (!token) { setLoading(false); return; }
    me()
      .then(setUser)
      .catch(() => logout())
      .finally(() => setLoading(false));
  }, []);

  return (
    <AuthCtx.Provider value={{ user, setUser, loading, signOut: () => { logout(); setUser(null); } }}>
      {children}
    </AuthCtx.Provider>
  );
}

export function useAuth() {
  const ctx = useContext(AuthCtx);
  if (!ctx) throw new Error("useAuth must be inside AuthProvider");
  return ctx;
}
