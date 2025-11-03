export default function StudentList({ students }) {
    return (
      <div className="bg-white p-5 rounded-lg shadow-md">
        <h3 className="text-xl font-semibold mb-3">All Students</h3>
  
        <table className="w-full border-collapse border">
          <thead>
            <tr className="bg-gray-200 text-left">
              <th className="p-2 border">Name</th>
              <th className="p-2 border">Roll No</th>
              <th className="p-2 border">Email</th>
              <th className="p-2 border">RFID</th>
            </tr>
          </thead>
          <tbody>
            {students.map((s, index) => (
              <tr key={index} className="hover:bg-gray-50">
                <td className="p-2 border">{s.name}</td>
                <td className="p-2 border">{s.rollNumber}</td>
                <td className="p-2 border">{s.email}</td>
                <td className="p-2 border">{s.rfidNumber}</td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    );
  }
  