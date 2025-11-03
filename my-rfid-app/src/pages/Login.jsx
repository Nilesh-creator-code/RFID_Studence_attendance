// src/pages/Login.jsx
import { useState } from "react";
import axios from "../api/axios";
import { useNavigate } from "react-router-dom";

export default function Login() {
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const [role, setRole] = useState("student");
  const navigate = useNavigate();

  const handleLogin = async (e) => {
    e.preventDefault();
    try {
      const endpoint = role === "admin" ? "/admin/login" : `/students/${email}`;
      const response = await axios.get(endpoint);
      const user = response.data;

      if (user.password === password) {
        role === "admin"
          ? navigate("/admin")
          : navigate(`/student/${user.email}`, { state: { user } });
      } else {
        alert("Invalid credentials");
      }
    } catch (error) {
      alert("User not found or server error");
    }
  };

  return (
    <div className="flex flex-col items-center justify-center min-h-screen bg-gray-100">
      <h2 className="text-3xl font-bold mb-6">RFIDAttend Login</h2>
      <form
        onSubmit={handleLogin}
        className="bg-white p-6 rounded-lg shadow-md w-80"
      >
        <label>Email</label>
        <input
          className="w-full p-2 border mb-3"
          type="email"
          value={email}
          onChange={(e) => setEmail(e.target.value)}
        />
        <label>Password</label>
        <input
          className="w-full p-2 border mb-3"
          type="password"
          value={password}
          onChange={(e) => setPassword(e.target.value)}
        />
        <label>Login as:</label>
        <select
          className="w-full p-2 border mb-4"
          onChange={(e) => setRole(e.target.value)}
        >
          <option value="student">Student</option>
          <option value="admin">Admin</option>
        </select>

        <button
          type="submit"
          className="bg-blue-600 text-white px-4 py-2 rounded hover:bg-blue-700 w-full"
        >
          Login
        </button>
      </form>
    </div>
  );
}
