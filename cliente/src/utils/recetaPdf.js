import QRCode from 'qrcode'

export async function descargarReceta(receta) {
    const { jsPDF } = await import('jspdf')
    const pdf = new jsPDF()
    let y = 20
    const escribir = (texto, tamano = 11) => {
        pdf.setFontSize(tamano)
        for (const linea of pdf.splitTextToSize(texto, 170)) {
        if (y > 280) { pdf.addPage(); y = 20 }
        pdf.text(linea, 20, y)
        y += 7
        }
    }
    escribir('MediTurno · Receta médica', 18)
    escribir(`Fecha: ${new Date(receta.emitidaEn).toLocaleDateString('es-MX')}`)
    escribir(`Paciente: ${receta.paciente}`)
    escribir(`Médico: ${receta.doctor}`)
    y += 5
    receta.medicamentos.forEach((m, i) => escribir(`${i + 1}. ${m.nombre}, ${m.dosis}, ${m.frecuencia}, durante ${m.duracion}`))
    if (receta.indicaciones) escribir(`Indicaciones: ${receta.indicaciones}`)

    const url = `${window.location.origin}${import.meta.env.BASE_URL}#/verify/${receta.hashVerificacion}`
    if (y > 230) { pdf.addPage(); y = 20 }
    pdf.addImage(await QRCode.toDataURL(url), 'PNG', 20, y + 5, 40, 40)
    y += 52
    escribir('Escanea el código para verificar la autenticidad.', 9)
    pdf.save(`receta-${receta.id}.pdf`)
}