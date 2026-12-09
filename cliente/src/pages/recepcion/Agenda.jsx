import { useState } from 'react'
import { api, useDatos } from '../../api/Client'

const ESTADOS = { PENDING: 'Pendiente', CONFIRMED: 'Confirmada', COMPLETED: 'Completada', CANCELLED: 'Cancelada' }

export default function Agenda() {
    const [filtro, setFiltro] = useState({ fecha: '', estado: '' })
    const query = new URLSearchParams(Object.entries(filtro).filter(([, v]) => v)).toString()
    const citas = useDatos(`/appointments?${query}`)
    const pacientes = useDatos('/patients')
    const doctores = useDatos('/appointments/doctors')
    const servicios = useDatos('/catalog/services')
    const [aviso, setAviso] = useState('')
    const [nuevaFecha, setNuevaFecha] = useState({})

    const ejecutar = async (accion) => {
        try {
        await accion()
        setAviso('')
        citas.recargar()
        } catch (e) {
        setAviso(e.message)
        }
    }
    const crear = (e) => {
        e.preventDefault()
        const form = e.target
        ejecutar(async () => {
        await api.post('/appointments', Object.fromEntries(new FormData(form)))
        form.reset()
        })
    }
    const select = (name, texto, opciones, etiqueta) => (
        <select name={name} className="input" required defaultValue="">
        <option value="" disabled>{texto}</option>
        {opciones.map((o) => <option key={o.id} value={o.id}>{o[etiqueta]}</option>)}
        </select>
    )

    return (
        <>
        <h1 className="text-xl font-bold">Agenda y caja</h1>
        {(aviso || citas.error) && <p role="alert" className="text-red-600">{aviso || citas.error}</p>}
        <form onSubmit={crear} className="card grid gap-3 sm:grid-cols-5">
            {select('pacienteId', 'Paciente', pacientes.datos, 'nombreCompleto')}
            {select('doctorId', 'Doctor', doctores.datos, 'nombreCompleto')}
            {select('servicioId', 'Servicio', servicios.datos.filter((s) => s.activo), 'nombre')}
            <input name="programadaEn" type="datetime-local" className="input" required />
            <button className="btn">Agendar</button>
        </form>
        <div className="flex gap-3">
            <input type="date" aria-label="Fecha" className="input" value={filtro.fecha}
            onChange={(e) => setFiltro({ ...filtro, fecha: e.target.value })} />
            <select aria-label="Estado" className="input" value={filtro.estado}
            onChange={(e) => setFiltro({ ...filtro, estado: e.target.value })}>
            <option value="">Todos los estados</option>
            {Object.entries(ESTADOS).map(([v, t]) => <option key={v} value={v}>{t}</option>)}
            </select>
        </div>
        {citas.datos.map((c) => {
            const url = `/appointments/${c.id}`
            const abierta = c.estado === 'PENDING' || c.estado === 'CONFIRMED'
            const pagada = c.estadoPago === 'PAID'
            return (
            <article key={c.id} className="card space-y-2">
                <p className="font-semibold">{new Date(c.programadaEn).toLocaleString('es-MX')} · {c.paciente}</p>
                <p className="text-sm">{c.servicio} con {c.doctor} · {ESTADOS[c.estado]} · ${c.tarifa} {pagada ? 'pagado' : 'sin pagar'}</p>
                <div className="flex flex-wrap items-center gap-3">
                {c.estado === 'PENDING' && <button className="link" onClick={() => ejecutar(() => api.patch(`${url}/confirm`))}>Confirmar</button>}
                {abierta && (
                    <>
                    <button className="link" onClick={() => window.confirm('¿Cancelar la cita?') && ejecutar(() => api.patch(`${url}/cancel`))}>Cancelar cita</button>
                    <input type="datetime-local" aria-label="Nueva fecha" className="input !w-auto"
                        onChange={(e) => setNuevaFecha({ ...nuevaFecha, [c.id]: e.target.value })} />
                    <button className="link" disabled={!nuevaFecha[c.id]}
                        onClick={() => ejecutar(() => api.patch(`${url}/reschedule`, { programadaEn: nuevaFecha[c.id] }))}>Reagendar</button>
                    </>
                )}
                {c.estado !== 'CANCELLED' && (
                    <button className="link" onClick={() => ejecutar(() => api.patch(`${url}/payment`, { estadoPago: pagada ? 'UNPAID' : 'PAID' }))}>
                    {pagada ? 'Anular pago' : 'Registrar pago'}
                    </button>
                )}
                </div>
            </article>
            )
        })}
        </>
    )
}