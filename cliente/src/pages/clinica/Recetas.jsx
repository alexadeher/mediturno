import { useState } from 'react'
import { api, useDatos } from '../../api/Client'
import ListaRecetas from '../../components/ListaRecetas'

const VACIO = { nombre: '', dosis: '', frecuencia: '', duracion: '' }

export default function Recetas({ expedienteId }) {
    const recetas = useDatos(`/prescriptions?expedienteId=${expedienteId}`)
    const catalogo = useDatos('/catalog/medications')
    const [filas, setFilas] = useState([VACIO])
    const [indicaciones, setIndicaciones] = useState('')
    const [aviso, setAviso] = useState('')

    const emitir = async (e) => {
        e.preventDefault()
        try {
        await api.post('/prescriptions', { expedienteId, medicamentos: filas, indicaciones })
        setFilas([VACIO])
        setIndicaciones('')
        setAviso('')
        recetas.recargar()
        } catch (err) {
        setAviso(err.message)
        }
    }
    const cambiar = (i, campo, valor) => setFilas(filas.map((f, j) => (i === j ? { ...f, [campo]: valor } : f)))

    return (
        <>
        <h2 className="font-bold">Receta</h2>
        <form onSubmit={emitir} className="card space-y-3">
            <datalist id="medicamentos">
            {catalogo.datos.map((m) => <option key={m.id} value={`${m.nombreGenerico} ${m.presentacion}`} />)}
            </datalist>
            {filas.map((fila, i) => (
            <div key={i} className="grid gap-2 sm:grid-cols-4">
                {Object.keys(VACIO).map((campo) => (
                <input key={campo} className="input" required placeholder={campo === 'duracion' ? 'duración' : campo}
                    list={campo === 'nombre' ? 'medicamentos' : undefined} value={fila[campo]}
                    onChange={(e) => cambiar(i, campo, e.target.value)} />
                ))}
                {filas.length > 1 && (
                    <button type="button" className="link text-red-600" aria-label={`Eliminar medicamento ${i + 1}`}
                    onClick={() => setFilas(filas.filter((_, j) => j !== i))}>Eliminar</button>
                )}
            </div>
            ))}
            <button type="button" className="link" onClick={() => setFilas([...filas, VACIO])}>+ Otro medicamento</button>
            <textarea className="input" placeholder="Indicaciones generales" value={indicaciones}
            onChange={(e) => setIndicaciones(e.target.value)} />
            {aviso && <p role="alert" className="text-red-600">{aviso}</p>}
            <button className="btn">Emitir receta</button>
        </form>
        <ListaRecetas recetas={recetas.datos} />
        </>
    )
}