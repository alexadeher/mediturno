/* eslint-disable react-refresh/only-export-components */
import { createContext, useContext, useState } from 'react'
import { api } from '../api/Client'

const AuthContext = createContext(null)
export const useAuth = () => useContext(AuthContext)

export function AuthProvider({ children }) {
    const [sesion, setSesion] = useState(() => JSON.parse(sessionStorage.getItem('sesion')))

    const login = async (credenciales) => {
        const datos = await api.post('/auth/login', credenciales)
        sessionStorage.setItem('sesion', JSON.stringify(datos))
        setSesion(datos)
    }
    const logout = () => {
        sessionStorage.removeItem('sesion')
        setSesion(null)
    }
    return <AuthContext.Provider value={{ sesion, login, logout }}>{children}</AuthContext.Provider>
}
