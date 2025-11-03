import { StrictMode } from 'react'
import { createRoot } from 'react-dom/client'
import './index.css'
import App from './App.jsx'
import StudentDashboard from './pages/StudentDashboard.jsx'
import { BrowserRouter } from 'react-router-dom'


createRoot(document.getElementById('root')).render(
  <BrowserRouter>
  <StrictMode>
    <App />
    {/* <StudentDashboard /> */}
  </StrictMode>
  </BrowserRouter>,
)
