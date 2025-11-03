// src/components/AddStudentForm.jsx
import { useState } from "react";
import axios from "../api/axios";

export default function AddStudentForm({ onStudentAdded }) {
  const [form, setForm] = useState({
    name: "",
    rollNumber: "",
    email: "",
    password: "",
    rfidNumber: "",
  });

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      await axios.post("/students/add", form);
      alert("✅ Student added successfully!");
      setForm({ name: "", rollNumber: "", email: "", password: "", rfidNumber: "" });
      onStudentAdded(); // reload student list in parent
    } catch (error) {
      alert("❌ Error adding student.");
    }
  };

  return (
    <form
      onSubmit={handleSubmit}
      className="bg-white p-5 rounded-lg shadow-md mb-6 space-y-3 max-w-md"
    >
      <h3 className="text-xl font-semibold mb-2">Add New Student</h3>

      {["name", "rollNumber", "email", "password", "rfidNumber"].map((field) => (
        <input
          key={field}
          type={field === "password" ? "password" : "text"}
          placeholder={field}
          value={form[field]}
          onChange={(e) => setForm({ ...form, [field]: e.target.value })}
          className="border w-full p-2 rounded"
          required
        />
      ))}

      <button
        type="submit"
        className="bg-green-600 text-white px-4 py-2 rounded hover:bg-green-700 w-full"
      >
        Add Student
      </button>
    </form>
  );
}
