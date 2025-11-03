// src/pages/AdminDashboard.jsx
import { useEffect, useState } from "react";
import axios from "../api/axios";

export default function AdminDashboard() {
  const [students, setStudents] = useState([]);
  const [form, setForm] = useState({
    name: "",
    rollNumber: "",
    email: "",
    password: "",
    rfidNumber: "",
  });

  useEffect(() => {
    loadStudents();
  }, []);

  const loadStudents = () => {
    axios.get("/students/all").then((res) => setStudents(res.data));
  };

  const handleAdd = (e) => {
    e.preventDefault();
    axios
      .post("/students/add", form)
      .then(() => {
        alert("Student added!");
        loadStudents();
        setForm({ name: "", rollNumber: "", email: "", password: "", rfidNumber: "" });
      })
      .catch(() => alert("Error adding student"));
  };

  return (
    <div className="p-6">
      <h2 className="text-2xl font-bold mb-4">Admin Dashboard</h2>

      <form onSubmit={handleAdd} className="mb-6 space-y-2">
        {["name", "rollNumber", "email", "password", "rfidNumber"].map((key) => (
          <input
            key={key}
            type="text"
            placeholder={key}
            value={form[key]}
            onChange={(e) => setForm({ ...form, [key]: e.target.value })}
            className="border p-2 w-full"
          />
        ))}
        <button className="bg-green-600 text-white px-4 py-2 rounded">Add Student</button>
      </form>

      <h3 className="text-xl mb-2">All Students</h3>
      <table className="w-full border">
        <thead>
          <tr className="bg-gray-200">
            <th>Name</th>
            <th>Roll No</th>
            <th>Email</th>
            <th>RFID</th>
          </tr>
        </thead>
        <tbody>
          {students.map((s) => (
            <tr key={s.id}>
              <td>{s.name}</td>
              <td>{s.rollNumber}</td>
              <td>{s.email}</td>
              <td>{s.rfidNumber}</td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}
