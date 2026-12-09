import { useState } from 'react'
import FiltroBusqueda from './FiltroBusqueda'
import { descargarReceta } from '../utils/recetaPdf'

export default function ListaRecetas({ recetas }) {
    const [busqueda, setBusqueda] = useState('')
    const termino = busqueda.trim().toLocaleLowerCase()
    const recetasFiltradas = recetas.filter((r) =>
        [r.emitidaEn, r.indicaciones, ...r.medicamentos.flatMap((m) => [m.nombre, m.dosis, m.frecuencia, m.duracion])]
            .some((valor) => String(valor ?? '').toLocaleLowerCase().includes(termino))
    )

    return (
        <>
        <FiltroBusqueda etiqueta="Buscar en recetas" value={busqueda}
            placeholder="Medicamento o indicaciones" onChange={setBusqueda} />
        {recetasFiltradas.length === 0 && (
            <p className="text-sm text-slate-500">{recetas.length ? 'No se encontraron recetas.' : 'Sin recetas todavía.'}</p>
        )}
        {recetasFiltradas.map((r) => (
        <article key={r.id} className="card flex flex-wrap justify-between gap-2">
        <p className="text-sm">
            {new Date(r.emitidaEn).toLocaleDateString('es-MX')} · {r.medicamentos.map((m) => m.nombre).join(', ')}
        </p>
        <button className="link" onClick={() => descargarReceta(r)}>Descargar PDF</button>
        </article>
        ))}
        </>
    )
}