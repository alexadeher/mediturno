import { useState } from 'react'
import { useDatos } from '../../api/Client'
import FiltroBusqueda from '../../components/FiltroBusqueda'
import ListaRecetas from '../../components/ListaRecetas'
import { useAuth } from '../../context/AuthContext'

export default function MiSalud() {
    const { sesion, logout } = useAuth()
    const citas = useDatos('/me/appointments')
    const recetas = useDatos('/me/prescriptions')
    const [busqueda, setBusqueda] = useState('')
    const error = citas.error || recetas.error
    const termino = busqueda.trim().toLocaleLowerCase()
    const citasFiltradas = citas.datos.filter((c) =>
        [c.programadaEn, c.servicio, c.doctor]
            .some((valor) => String(valor ?? '').toLocaleLowerCase().includes(termino))
    )
    return (
        <main className="mx-auto max-w-3xl space-y-3 p-4">
        <div className="flex justify-between">
            <h1 className="text-xl font-bold">Mi salud</h1>
            <button className="link" onClick={logout}>Salir ({sesion.nombreCompleto})</button>
        </div>
        {error && <p role="alert" className="text-red-600">{error}</p>}
        <h2 className="font-bold">Mis citas</h2>
        <FiltroBusqueda etiqueta="Buscar en mis citas" value={busqueda}
            placeholder="Servicio o doctor" onChange={setBusqueda} />
        {citasFiltradas.length === 0 && <p className="text-sm text-slate-500">No se encontraron citas.</p>}
        {citasFiltradas.map((c) => (
            <p key={c.id} className="card text-sm">{new Date(c.programadaEn).toLocaleString('es-MX')} · {c.servicio} con {c.doctor}</p>
        ))}
        <h2 className="font-bold">Mis recetas</h2>
        <ListaRecetas recetas={recetas.datos} />
        </main>
    )
}