import { useState } from 'react'
import { api, useDatos } from '../api/Client'

export default function CrudPage({ titulo, url, campos, borrar }) {
    const { datos, error, recargar } = useDatos(url)
    const [form, setForm] = useState(null)
    const [aviso, setAviso] = useState('')
    const columnas = campos.filter((c) => !c.oculto)

    const ejecutar = async (accion) => {
        try {
        await accion()
        setForm(null)
        setAviso('')
        recargar()
        } catch (e) {
        setAviso(e.message)
        }
    }
    const guardar = (e) => {
        e.preventDefault()
        const cuerpo = Object.fromEntries(Object.entries(form).map(([k, v]) => [k, v === '' ? null : v]))
        ejecutar(() => (form.id ? api.put(`${url}/${form.id}`, cuerpo) : api.post(url, cuerpo)))
    }

    return (
        <>
        <div className="flex items-center justify-between">
            <h1 className="text-xl font-bold">{titulo}</h1>
            <button className="btn" onClick={() => setForm({})}>Nuevo</button>
        </div>
        {(aviso || error) && <p role="alert" className="text-red-600">{aviso || error}</p>}
        {form && (
            <form onSubmit={guardar} className="card grid gap-3 sm:grid-cols-2">
            {campos.filter((c) => !(c.soloCrear && form.id)).map((c) => (
                <label key={c.name} className="text-sm">
                {c.label}
                {c.type === 'checkbox' ? (
                    <input type="checkbox" className="ml-2" checked={form[c.name] ?? true}
                    onChange={(e) => setForm({ ...form, [c.name]: e.target.checked })} />
                ) : (
                    <input className="input" type={c.type ?? 'text'} required={c.required} value={form[c.name] ?? ''}
                    onChange={(e) => setForm({ ...form, [c.name]: e.target.value })} />
                )}
                </label>
            ))}
            <div className="flex gap-3 sm:col-span-2">
                <button className="btn">Guardar</button>
                <button type="button" className="link" onClick={() => setForm(null)}>Cancelar</button>
            </div>
            </form>
        )}
        <div className="card overflow-x-auto">
            <table className="w-full text-left text-sm">
            <thead><tr>{columnas.map((c) => <th key={c.name} className="p-2">{c.label}</th>)}<th /></tr></thead>
            <tbody>
                {datos.map((fila) => (
                <tr key={fila.id} className="border-t border-slate-100">
                    {columnas.map((c) => (
                    <td key={c.name} className="p-2">
                        {c.type === 'checkbox' ? (fila[c.name] ? 'Sí' : 'No') : fila[c.name]}
                    </td>
                    ))}
                    <td className="space-x-3 p-2 whitespace-nowrap">
                    <button className="link" onClick={() => setForm(fila)}>Editar</button>
                    {borrar && (
                        <button className="link" onClick={() => window.confirm(`¿${borrar} este registro?`)
                        && ejecutar(() => api.delete(`${url}/${fila.id}`))}>{borrar}</button>
                    )}
                    </td>
                </tr>
                ))}
            </tbody>
            </table>
        </div>
        </>
    )
}