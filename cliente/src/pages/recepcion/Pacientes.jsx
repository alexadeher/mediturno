import CrudPage from '../../components/CrudPage'

export default function Pacientes() {
    return (
        <CrudPage key="pacientes" titulo="Pacientes" url="/patients" buscar filasPorPagina={5} campos={[
        { name: 'nombreCompleto', label: 'Nombre', required: true },
        { name: 'curpOIdentificacion', label: 'CURP o ID', required: true },
        { name: 'fechaNacimiento', label: 'Nacimiento', type: 'date', required: true },
        { name: 'telefono', label: 'Teléfono' },
        { name: 'tipoSangre', label: 'Tipo de sangre', oculto: true },
        { name: 'alergias', label: 'Alergias', oculto: true },
        { name: 'contactoEmergencia', label: 'Contacto de emergencia', oculto: true },
        { name: 'email', label: 'Correo para el portal', type: 'email', oculto: true, soloCrear: true },
        { name: 'password', label: 'Contraseña del portal', type: 'password', oculto: true, soloCrear: true },
        ]} />
    )
}