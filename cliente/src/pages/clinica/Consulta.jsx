import { useState } from 'react'
import { useParams } from 'react-router-dom'
import { api, useDatos } from '../../api/Client'
import FiltroBusqueda from '../../components/FiltroBusqueda'
import Recetas from './Recetas'

const SIGNOS = { presion: 'Presión', temperatura: 'Temperatura', pulso: 'Pulso', peso: 'Peso' }
const TEXTOS = { sintomas: 'Síntomas', diagnostico: 'Diagnóstico', notasPrivadas: 'Notas privadas' }

export default function Consulta() {
    const citaId = Number(useParams().citaId)
    const cita = useDatos('/appointments').datos.find((c) => c.id === citaId)
    if (!cita) return <p>Cargando consulta…</p>
    return <Atencion key={citaId} cita={cita} />
    }

    function Atencion({ cita }) {
    const paciente = useDatos(`/patients/${cita.pacienteId}`).datos
    const historial = useDatos(`/medical-records?pacienteId=${cita.pacienteId}`)
    const actual = historial.datos.find((e) => e.citaId === cita.id)
    const [aviso, setAviso] = useState('')
    const [busqueda, setBusqueda] = useState('')

    const guardar = async (e) => {
        e.preventDefault()
        const form = new FormData(e.target)
        const cuerpo = {
        citaId: cita.id,
        signosVitales: Object.fromEntries(Object.keys(SIGNOS).map((k) => [k, form.get(k)])),
        ...Object.fromEntries(Object.keys(TEXTOS).map((k) => [k, form.get(k)])),
        }
        try {
        await (actual ? api.put(`/medical-records/${actual.id}`, cuerpo) : api.post('/medical-records', cuerpo))
        setAviso('Expediente guardado')
        historial.recargar()
        } catch (err) {
        setAviso(err.message)
        }
    }
    const termino = busqueda.trim().toLocaleLowerCase()
    const consultasAnteriores = historial.datos.filter((e) => e.citaId !== cita.id)
        .filter((e) => [e.diagnostico, e.sintomas, e.creadoEn]
            .some((valor) => String(valor ?? '').toLocaleLowerCase().includes(termino)))

    return (
        <>
        <h1 className="text-xl font-bold">Consulta de {cita.paciente}</h1>
        <p className="text-sm">Alergias: {paciente.alergias || 'sin registro'} · Sangre: {paciente.tipoSangre || 'sin registro'}</p>
        <form key={actual?.id ?? 'nuevo'} onSubmit={guardar} className="card space-y-3">
            <div className="grid gap-2 sm:grid-cols-4">
            {Object.entries(SIGNOS).map(([k, t]) => (
                <label key={k} className="text-sm">{t}
                    <input name={k} className="input" required defaultValue={actual?.signosVitales?.[k] ?? ''} />
                </label>
            ))}
            </div>
            {Object.entries(TEXTOS).map(([k, t]) => (
            <label key={k} className="block text-sm">{t}
                <textarea name={k} className="input" required={k !== 'notasPrivadas'} defaultValue={actual?.[k] ?? ''} />
            </label>
            ))}
            {(aviso || historial.error) && <p role="status">{aviso || historial.error}</p>}
            <button className="btn">Guardar expediente</button>
        </form>
        {actual && <Recetas expedienteId={actual.id} />}
        <h2 className="font-bold">Consultas anteriores</h2>
        {historial.datos.filter((e) => e.citaId !== cita.id).map((e) => (
            <p key={e.id} className="card text-sm">{new Date(e.creadoEn).toLocaleDateString('es-MX')}: {e.diagnostico}</p>
        ))}
        </>
    )
}