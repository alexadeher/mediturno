import { Navigate, Route, Routes } from 'react-router-dom'
import Layout from './components/Layout'
import { useAuth } from './context/AuthContext'
import { Medicamentos, Recepcionistas, Servicios } from './pages/admin/Catalogos'
import Consulta from './pages/clinica/Consulta'
import Login from './pages/Login'
import MiSalud from './pages/paciente/MiSalud'
import Verificar from './pages/publico/Verificar'
import Agenda from './pages/recepcion/Agenda'
import Pacientes from './pages/recepcion/Pacientes'
import RoleGuard from './routes/RoleGuard'

function Inicio() {
  const { sesion } = useAuth()
  if (!sesion) return <Navigate to="/login" replace />
  return <Navigate to={sesion.rol === 'PATIENT' ? '/mi-salud' : '/agenda'} replace />
}

export default function App() {
  return (
    <Routes>
      <Route path="/login" element={<Login />} />
      <Route path="/verify/:hash" element={<Verificar />} />
      <Route element={<RoleGuard roles={['PATIENT']} />}>
        <Route path="/mi-salud" element={<MiSalud />} />
      </Route>
      <Route element={<RoleGuard roles={['DOCTOR', 'RECEPTIONIST']} />}>
        <Route element={<Layout />}>
          <Route path="/agenda" element={<Agenda />} />
          <Route path="/pacientes" element={<Pacientes />} />
          <Route element={<RoleGuard roles={['DOCTOR']} />}>
            <Route path="/consulta/:citaId" element={<Consulta />} />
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