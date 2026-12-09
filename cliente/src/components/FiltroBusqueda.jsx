import { useId } from 'react'

export default function FiltroBusqueda({ value, onChange, etiqueta = 'Buscar', placeholder = 'Escribe para buscar' }) {
    const id = useId()

    return (
        <section className="card space-y-3" aria-labelledby={id}>
            <h2 id={id} className="font-bold">Filtro de búsqueda</h2>
            <label className="block text-sm">{etiqueta}
                <input type="search" className="input" placeholder={placeholder} value={value}
                    onChange={(e) => onChange(e.target.value)} />
            </label>
        </section>
    )
}
