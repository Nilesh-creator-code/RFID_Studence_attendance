// src/pages/AdminDashboard.jsx
import { useEffect, useState } from "react";
import axios from "../api/axios";
import AddStudentForm from "../components/AddStudentForm";
import StudentList from "../components/StudentList";
import AttendanceTable from "../components/AttendanceTable";

export default function AdminDashboard() {
  const [students, setStudents] = useState([]);
  const [selectedStudent, setSelectedStudent] = useState("");
  const [attendance, setAttendance] = useState([]);

  const fetchStudents = () => {
    axios
      .get("/students/all")
      .then((res) => setStudents(res.data))
      .catch(() => alert("❌ Error loading students"));
  };

  const fetchAttendance = (studentId) => {
    if (!studentId) return;
    axios
      .get(`/attendance/student/${studentId}`)
      .then((res) => setAttendance(res.data))
      .catch(() => alert("❌ Error loading attendance"));
  };

  useEffect(() => {
    fetchStudents();
  }, []);

  return (
    <div className="p-6 bg-gray-100 min-h-screen">
      <h2 className="text-2xl font-bold mb-4">Admin Dashboard</h2>

      <AddStudentForm onStudentAdded={fetchStudents} />

      <StudentList students={students} />

      <div className="mt-6">
        <h3 className="text-xl font-semibold mb-2">View Attendance</h3>
        <select
          className="border p-2 rounded mb-3"
          value={selectedStudent}
          onChange={(e) => {
            const id = e.target.value;
            setSelectedStudent(id);
            fetchAttendance(id);
          }}
        >
          <option value="">Select a student</option>
          {students.map((s) => (
            <option key={s.id} value={s.id}>
              {s.name} ({s.rollNumber})
            </option>
          ))}
        </select>

        {attendance.length > 0 && <AttendanceTable records={attendance} />}
      </div>
    </div>
  );
}
