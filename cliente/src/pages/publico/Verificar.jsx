import { useState } from 'react'
import { useParams } from 'react-router-dom'
import { useDatos } from '../../api/Client'
import FiltroBusqueda from '../../components/FiltroBusqueda'

export default function Verificar() {
    const { hash } = useParams()
    const { datos: r, error } = useDatos(`/prescriptions/verify/${encodeURIComponent(hash)}`)
    const [busqueda, setBusqueda] = useState('')
    const termino = busqueda.trim().toLocaleLowerCase()
    const medicamentosFiltrados = (r.medicamentos ?? []).filter((m) =>
        [m.nombre, m.dosis, m.frecuencia, m.duracion]
            .some((valor) => String(valor ?? '').toLocaleLowerCase().includes(termino))
    )
    return (
        <main className="mx-auto max-w-lg p-4">
        <div className="card space-y-2">
            <h1 className="text-xl font-bold">Verificación de receta</h1>
            {error && <p role="alert" className="text-red-600">No se pudo verificar: {error}</p>}
            {!error && !r.hashVerificacion && <p>Verificando…</p>}
            {r.hashVerificacion && (
            <>
                <p className="font-semibold text-teal-700">✔ Receta auténtica</p>
                <p>Paciente: {r.paciente}<br />Médico: {r.doctor}<br />Emitida: {new Date(r.emitidaEn).toLocaleString('es-MX')}</p>
                <FiltroBusqueda etiqueta="Buscar medicamento" value={busqueda}
                    placeholder="Nombre, dosis o frecuencia" onChange={setBusqueda} />
                <ul className="list-disc pl-5">
                {medicamentosFiltrados.map((m, i) => <li key={i}>{m.nombre}, {m.dosis}, {m.frecuencia}, {m.duracion}</li>)}
                </ul>
                {medicamentosFiltrados.length === 0 && <p className="text-sm text-slate-500">No se encontraron medicamentos.</p>}
                {r.indicaciones && <p>{r.indicaciones}</p>}
            </>
            )}
        </div>
        </main>
    )
}