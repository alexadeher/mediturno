import { useState } from 'react'
import { Navigate } from 'react-router-dom'
import { useAuth } from '../context/AuthContext'

export default function Login() {
    const { sesion, login } = useAuth()
    const [error, setError] = useState('')
    const [mostrarPassword, setMostrarPassword] = useState(false)
    if (sesion) return <Navigate to="/" replace />

    const enviar = (e) => {
        e.preventDefault()
        login(Object.fromEntries(new FormData(e.target))).catch((err) => setError(err.message))
    }
    return (
        <main className="relative grid min-h-screen place-items-center overflow-hidden bg-gradient-to-br from-teal-50 via-white to-cyan-100 px-4 py-10">
        <div aria-hidden="true" className="absolute -left-24 -top-24 h-72 w-72 rounded-full bg-teal-200/40 blur-3xl" />
        <div aria-hidden="true" className="absolute -bottom-28 -right-20 h-80 w-80 rounded-full bg-cyan-200/50 blur-3xl" />
        <form onSubmit={enviar} className="card relative w-full max-w-md space-y-6 rounded-2xl border-white/80 p-8 shadow-xl shadow-teal-900/10 sm:p-10">
            <header className="space-y-5 text-center">
                <img src={`${import.meta.env.BASE_URL}favicon.svg`} alt="Logo de MediTurno" className="mx-auto h-16 w-16 drop-shadow-sm" />
                <div className="space-y-2">
                    <h1 className="text-3xl font-bold tracking-tight text-slate-900">Bienvenido a <span className="text-teal-700">MediTurno</span></h1>
                    <p className="text-sm text-slate-500">Ingresa a tu cuenta para continuar</p>
                </div>
            </header>
            <div className="space-y-4">
                <label className="block space-y-1.5 text-sm font-medium text-slate-700">
                    Correo electrónico
                    <input name="email" type="email" autoComplete="username" placeholder="tu@correo.com"
                        className="input border-slate-300 py-3 focus:border-teal-600 focus:outline-none focus:ring-2 focus:ring-teal-600/20"
                        required />
                </label>
                <div className="space-y-1.5">
                    <label htmlFor="login-password" className="block text-sm font-medium text-slate-700">Contraseña</label>
                    <div className="relative">
                        <input id="login-password" name="password" type={mostrarPassword ? 'text' : 'password'}
                            autoComplete="current-password" placeholder="Escribe tu contraseña"
                            className="input border-slate-300 py-3 pr-12 focus:border-teal-600 focus:outline-none focus:ring-2 focus:ring-teal-600/20"
                            required />
                        <button type="button" className="absolute inset-y-0 right-0 flex items-center px-3 text-slate-500 hover:text-teal-700"
                            aria-label={mostrarPassword ? 'Ocultar contraseña' : 'Mostrar contraseña'}
                            aria-controls="login-password" aria-pressed={mostrarPassword}
                            onClick={() => setMostrarPassword(!mostrarPassword)}>
                            {mostrarPassword ? (
                                <svg aria-hidden="true" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="1.8" className="h-5 w-5">
                                    <path strokeLinecap="round" strokeLinejoin="round" d="M3 3l18 18M10.6 10.6a2 2 0 002.8 2.8" />
                                    <path strokeLinecap="round" strokeLinejoin="round" d="M9.9 5.2A10.8 10.8 0 0112 5c5.2 0 8.5 5 9 6-.2.5-1.3 2.2-3.2 3.6M6.2 6.2C3.9 7.6 2.4 10 2 11c.5 1 3.8 6 10 6 1 0 2-.2 2.9-.5" />
                                </svg>
                            ) : (
                                <svg aria-hidden="true" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="1.8" className="h-5 w-5">
                                    <path strokeLinecap="round" strokeLinejoin="round" d="M2 12s3.6-7 10-7 10 7 10 7-3.6 7-10 7-10-7-10-7z" />
                                    <circle cx="12" cy="12" r="3" />
                                </svg>
                            )}
                        </button>
                    </div>
                </div>
            </div>
            {error && <p role="alert" className="rounded-lg bg-red-50 px-3 py-2 text-sm text-red-700">{error}</p>}
            <button className="btn w-full py-3 text-base shadow-sm shadow-teal-900/15 transition hover:-translate-y-0.5">Entrar</button>
            <p className="text-center text-xs text-slate-400">Tu atención médica, más cerca y organizada.</p>
        </form>
        </main>
    )
}