import { NavLink, Outlet } from 'react-router-dom'
import { useAuth } from '../context/AuthContext'

const PERSONAL = ['DOCTOR', 'RECEPTIONIST']
const MENU = [
    ['/agenda', 'Agenda y caja', PERSONAL],
    ['/pacientes', 'Pacientes', PERSONAL],
    ['/servicios', 'Servicios', ['DOCTOR']],
    ['/medicamentos', 'Medicamentos', ['DOCTOR']],
    ['/recepcionistas', 'Recepcionistas', ['DOCTOR']],
    ]

    export default function Layout() {
    const { sesion, logout } = useAuth()
    return (
        <>
        <header className="border-b border-slate-200 bg-white">
            <nav className="mx-auto flex max-w-5xl flex-wrap items-center gap-4 p-4">
            <strong className="text-teal-700">MediTurno</strong>
            {MENU.filter(([, , roles]) => roles.includes(sesion.rol)).map(([to, texto]) => (
                <NavLink key={to} to={to} className={({ isActive }) => (isActive ? 'font-semibold underline' : '')}>
                {texto}
                </NavLink>
            ))}
            <button className="link ml-auto" onClick={logout}>Salir ({sesion.nombreCompleto})</button>
            </nav>
        </header>
        <main className="mx-auto max-w-5xl space-y-4 p-4"><Outlet /></main>
        </>
    )
}