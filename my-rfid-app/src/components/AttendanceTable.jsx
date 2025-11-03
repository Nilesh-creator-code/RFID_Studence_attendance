export default function AttendanceTable({ records }) {
    return (
      <div className="bg-white p-5 rounded-lg shadow-md mt-6">
        <h3 className="text-xl font-semibold mb-3">Attendance Records</h3>
  
        <table className="w-full border-collapse border">
          <thead>
            <tr className="bg-gray-200 text-left">
              <th className="p-2 border">Date</th>
              <th className="p-2 border">First Entry</th>
              <th className="p-2 border">Last Exit</th>
              <th className="p-2 border">Total Hours</th>
              <th className="p-2 border">Status</th>
            </tr>
          </thead>
          <tbody>
            {records.map((r, index) => (
              <tr key={index} className="hover:bg-gray-50">
                <td className="p-2 border">{r.date}</td>
                <td className="p-2 border">{r.firstEntry}</td>
                <td className="p-2 border">{r.lastExit}</td>
                <td className="p-2 border">{r.totalHours}</td>
                <td className="p-2 border">{r.status}</td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    );
  }
  