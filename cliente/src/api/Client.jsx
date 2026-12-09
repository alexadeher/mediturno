import axios from 'axios'
import { useEffect, useState } from 'react'

export const api = axios.create({ baseURL: import.meta.env.VITE_API_URL || '/api' })

api.interceptors.request.use((config) => {
    const sesion = JSON.parse(sessionStorage.getItem('sesion'))
    if (sesion) config.headers.Authorization = `Bearer ${sesion.token}`
    return config
})

api.interceptors.response.use(
    (res) => res.data.data,
    (err) => {
        if (err.response?.status === 401 && err.config.url !== '/auth/login') {
        sessionStorage.removeItem('sesion')
        window.location.assign(`${import.meta.env.BASE_URL}#/login`)
        }
        return Promise.reject(new Error(err.response?.data?.message ?? 'No se pudo conectar con el servidor'))
    },
)

// Carga una lista y permite recargarla despues de un cambio
export function useDatos(url) {
    const [datos, setDatos] = useState([])
    const [error, setError] = useState('')
    const [version, setVersion] = useState(0)
    useEffect(() => {
        let vigente = true
        api.get(url)
        .then((d) => { if (vigente) { setDatos(d); setError('') } })
        .catch((e) => { if (vigente) setError(e.message) })
        return () => { vigente = false }
    }, [url, version])
    return { datos, error, recargar: () => setVersion((v) => v + 1) }
}