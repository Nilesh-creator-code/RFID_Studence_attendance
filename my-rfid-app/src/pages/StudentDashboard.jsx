// src/pages/StudentDashboard.jsx
import { useEffect, useState } from "react";
import axios from "../api/axios";
import { useLocation } from "react-router-dom";

export default function StudentDashboard() {
  const { state } = useLocation();
  const [attendance, setAttendance] = useState([]);

  useEffect(() => {
    if (state?.user?.email) {
      axios
        .get(`/attendance/student/${state.user.email}`)
        .then((res) => setAttendance(res.data))
        .catch(() => alert("Error fetching attendance"));
    }
  }, [state]);

  return (
    <div className="p-6">
      <h2 className="text-2xl font-bold mb-4">Welcome, {state?.user?.name}</h2>
      <h3 className="text-xl mb-2">Your Attendance Records</h3>
      <table className="w-full border">
        <thead>
          <tr className="bg-gray-200">
            <th>Date</th>
            <th>First Entry</th>
            <th>Last Exit</th>
            <th>Total Hours</th>
            <th>Status</th>
          </tr>
        </thead>
        <tbody>
          {attendance.map((a, index) => (
            <tr key={index}>
              <td>{a.date}</td>
              <td>{a.firstEntry}</td>
              <td>{a.lastExit}</td>
              <td>{a.totalHours}</td>
              <td>{a.status}</td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}
