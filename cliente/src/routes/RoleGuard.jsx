import { Navigate, Outlet } from 'react-router-dom'
import { useAuth } from '../context/AuthContext'

export default function RoleGuard({ roles }) {
    const { sesion } = useAuth()
    if (!sesion) return <Navigate to="/login" replace />
    return roles.includes(sesion.rol) ? <Outlet /> : <Navigate to="/" replace />
}