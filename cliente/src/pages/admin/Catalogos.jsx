import CrudPage from '../../components/CrudPage'

export const Servicios = () => (
    <CrudPage key="servicios" titulo="Servicios" url="/catalog/services" borrar="Desactivar" campos={[
        { name: 'nombre', label: 'Nombre', required: true },
        { name: 'descripcion', label: 'Descripción' },
        { name: 'tarifaBase', label: 'Tarifa', type: 'number', required: true },
        { name: 'duracionMinutos', label: 'Minutos', type: 'number', required: true },
    ]} />
)

export const Medicamentos = () => (
    <CrudPage key="medicamentos" titulo="Medicamentos" url="/catalog/medications" borrar="Eliminar" campos={[
        { name: 'nombreGenerico', label: 'Nombre genérico', required: true },
        { name: 'nombreComercial', label: 'Nombre comercial' },
        { name: 'presentacion', label: 'Presentación', required: true },
        { name: 'indicacionesBase', label: 'Indicaciones' },
    ]} />
)

export const Recepcionistas = () => (
    <CrudPage key="recepcionistas" titulo="Recepcionistas" url="/users/receptionists" borrar="Desactivar" campos={[
        { name: 'nombreCompleto', label: 'Nombre', required: true },
        { name: 'email', label: 'Correo', type: 'email', required: true },
        { name: 'telefono', label: 'Teléfono' },
        { name: 'password', label: 'Contraseña (mín. 8)', type: 'password', oculto: true },
        { name: 'activo', label: 'Activo', type: 'checkbox' },
    ]} />
)