import { useState } from 'react'
import { Link } from 'react-router-dom'
import { api, useDatos } from '../../api/Client'
import FiltroBusqueda from '../../components/FiltroBusqueda'
import { useAuth } from '../../context/AuthContext'

const ESTADOS = { PENDING: 'Pendiente', CONFIRMED: 'Confirmada', COMPLETED: 'Completada', CANCELLED: 'Cancelada' }

export default function Agenda() {
    const { sesion } = useAuth()
    const [filtro, setFiltro] = useState({ fecha: '', estado: '' })
    const [busqueda, setBusqueda] = useState('')
    const query = new URLSearchParams(Object.entries(filtro).filter(([, v]) => v)).toString()
    const citas = useDatos(`/appointments?${query}`)
    const pacientes = useDatos('/patients')
    const doctores = useDatos('/appointments/doctors')
    const servicios = useDatos('/catalog/services')
    const [aviso, setAviso] = useState('')
    const [nuevaFecha, setNuevaFecha] = useState({})
    const [citaCancelar, setCitaCancelar] = useState(null)
    const [cancelando, setCancelando] = useState(false)

    const ejecutar = async (accion) => {
        try {
        await accion()
        setAviso('')
        citas.recargar()
        return true
        } catch (e) {
        setAviso(e.message)
        return false
        }
    }
    const confirmarCancelacion = async () => {
        setCancelando(true)
        const cancelada = await ejecutar(() => api.patch(`/appointments/${citaCancelar.id}/cancel`))
        if (cancelada) setCitaCancelar(null)
        setCancelando(false)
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
    const termino = busqueda.trim().toLocaleLowerCase()
    const citasFiltradas = citas.datos.filter((c) =>
        [c.paciente, c.doctor, c.servicio, ESTADOS[c.estado], c.programadaEn]
            .some((valor) => String(valor ?? '').toLocaleLowerCase().includes(termino))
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
        <FiltroBusqueda etiqueta="Buscar paciente, doctor o servicio" value={busqueda}
            placeholder="Escribe un nombre o servicio" onChange={setBusqueda} />
        <div className="flex gap-3">
            <input type="date" aria-label="Fecha" className="input" value={filtro.fecha}
            onChange={(e) => setFiltro({ ...filtro, fecha: e.target.value })} />
            <select aria-label="Estado" className="input" value={filtro.estado}
            onChange={(e) => setFiltro({ ...filtro, estado: e.target.value })}>
            <option value="">Todos los estados</option>
            {Object.entries(ESTADOS).map(([v, t]) => <option key={v} value={v}>{t}</option>)}
            </select>
        </div>
        {citasFiltradas.map((c) => {
            const url = `/appointments/${c.id}`
            const abierta = c.estado === 'PENDING' || c.estado === 'CONFIRMED'
            const pagada = c.estadoPago === 'PAID'
            return (
            <article key={c.id} className="card space-y-2">
                <p className="font-semibold">{new Date(c.programadaEn).toLocaleString('es-MX')} · {c.paciente}</p>
                <p className="text-sm">{c.servicio} con {c.doctor} · {ESTADOS[c.estado]} · ${c.tarifa} {pagada ? 'pagado' : 'sin pagar'}</p>
                <div className="flex flex-wrap items-center gap-3">
                {sesion.rol === 'DOCTOR' && c.estado !== 'CANCELLED' && (
                    <Link className="link" to={`/consulta/${c.id}`}>{c.estado === 'COMPLETED' ? 'Ver consulta' : 'Atender'}</Link>
                )}
                {c.estado === 'PENDING' && <button className="link" onClick={() => ejecutar(() => api.patch(`${url}/confirm`))}>Confirmar</button>}
                {abierta && (
                    <>
                    <button className="link" onClick={() => setCitaCancelar(c)}>Cancelar cita</button>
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
        {citaCancelar && (
            <div className="fixed inset-0 z-50 flex items-center justify-center bg-black/50 p-4">
                <section role="dialog" aria-modal="true" aria-labelledby="titulo-cancelar-cita"
                    className="card w-full max-w-md space-y-4 shadow-xl">
                    <div>
                        <h2 id="titulo-cancelar-cita" className="text-lg font-bold">Cancelar cita</h2>
                        <p className="mt-2 text-sm">
                            ¿Seguro que deseas cancelar la cita de {citaCancelar.paciente}? Esta acción no se puede deshacer.
                        </p>
                    </div>
                    <div className="flex justify-end gap-3">
                        <button type="button" className="link" disabled={cancelando}
                            onClick={() => setCitaCancelar(null)}>Volver</button>
                        <button type="button" className="btn bg-red-700 hover:bg-red-800"
                            disabled={cancelando} onClick={confirmarCancelacion}>
                            {cancelando ? 'Cancelando…' : 'Sí, cancelar cita'}
                        </button>
                    </div>
                </section>
            </div>
        )}
        </>
    )
}