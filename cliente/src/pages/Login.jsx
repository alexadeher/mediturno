import { useState } from 'react'
import { Navigate } from 'react-router-dom'
import { useAuth } from '../context/AuthContext'

export default function Login() {
    const { sesion, login } = useAuth()
    const [error, setError] = useState('')
    if (sesion) return <Navigate to="/" replace />

    const enviar = (e) => {
        e.preventDefault()
        login(Object.fromEntries(new FormData(e.target))).catch((err) => setError(err.message))
    }
    return (
        <main className="grid min-h-screen place-items-center p-4">
        <form onSubmit={enviar} className="card w-full max-w-sm space-y-3">
            <h1 className="text-xl font-bold text-teal-700">MediTurno</h1>
            <label className="block text-sm">Correo<input name="email" type="email" className="input" required /></label>
            <label className="block text-sm">Contraseña<input name="password" type="password" className="input" required /></label>
            {error && <p role="alert" className="text-sm text-red-600">{error}</p>}
            <button className="btn w-full">Entrar</button>
        </form>
        </main>
    )
}