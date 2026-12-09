import { Navigate, Route, Routes } from 'react-router-dom'
import Layout from './components/Layout'
import { useAuth } from './context/AuthContext'
import { Medicamentos, Recepcionistas, Servicios } from './pages/admin/Catalogos'
import Login from './pages/Login'
import Agenda from './pages/recepcion/Agenda'
import Pacientes from './pages/recepcion/Pacientes'
import RoleGuard from './routes/RoleGuard'

function Inicio() {
  const { sesion, logout } = useAuth()
  if (!sesion) return <Navigate to="/login" replace />
  if (sesion.rol !== 'PATIENT') return <Navigate to="/agenda" replace />
  return (
    <main className="p-4">
      <p>El portal del paciente estará disponible pronto.</p>
      <button className="link" onClick={logout}>Salir</button>
    </main>
  )
}

export default function App() {
  return (
    <Routes>
      <Route path="/login" element={<Login />} />
      <Route element={<RoleGuard roles={['DOCTOR', 'RECEPTIONIST']} />}>
        <Route element={<Layout />}>
          <Route path="/agenda" element={<Agenda />} />
          <Route path="/pacientes" element={<Pacientes />} />
          <Route element={<RoleGuard roles={['DOCTOR']} />}>
            <Route path="/servicios" element={<Servicios />} />
            <Route path="/medicamentos" element={<Medicamentos />} />
            <Route path="/recepcionistas" element={<Recepcionistas />} />
          </Route>
        </Route>
      </Route>
      <Route path="*" element={<Inicio />} />
    </Routes>
  )
}