package com.example.veterios.modelos

data class Usuario(
    val id: Int,
    val nombre: String,
    val correo: String,
    val telefono: String
)

data class Mascota(
    val id: Int,
    val nombre: String,
    val especie: String,
    val raza: String,
    val fechaNacimiento: String,
    val sexo: String,
    val emoji: String // solo visual, no viene de Django
)

data class Cita(
    val id: Int,
    val mascotaNombre: String,
    val mascotaEspecie: String,
    val servicio: String,
    val fecha: String,
    val horario: String,
    val veterinario: String,
    val estado: String,
    val prioridad: String = "Baja",
    val observaciones: String = "",
    val esEmergencia: Boolean = false,
    val diagnostico: String = "",
    val tratamiento: String = "",
    val nombreVeterinario: String = ""
)

data class HistoriaClinica(
    val id: Int,
    val mascotaNombre: String,
    val fechaAtencion: String,
    val diagnostico: String,
    val tratamiento: String,
    val veterinarioNombre: String,
    val proximaCitaSugerida: String = ""
)

object DatosPrueba {

    // 🔴 CAMBIA "val" por "var" para poder modificar el usuario
    var usuario = Usuario(  // <--- ESTA ES LA ÚNICA LÍNEA QUE CAMBIA
        id = 1,
        nombre = "Ashley Kuniyoshi Z.",
        correo = "ashley@usil.pe",
        telefono = "+51 999999999"
    )

    val mascotas = mutableListOf(
        Mascota(1, "Hachi",     "Perro", "French Bulldog", "12/03/2022", "Macho",  "🐶"),
        Mascota(2, "Papas",     "Gato",  "Ruso azul",      "05/07/2023", "Hembra", "🐱"),
        Mascota(3, "Lalo",      "Perro", "Husky",          "20/01/2021", "Macho",  "🐶"),
        Mascota(4, "Rio",       "Ave",   "Cotorra",        "15/09/2024", "Macho",  "🐦"),
        Mascota(5, "Luna",      "Perro", "French Bulldog", "08/11/2022", "Hembra", "🐶"),
        Mascota(6, "Salchicha", "Perro", "Salchicha",      "30/04/2020", "Macho",  "🐶"),
        Mascota(7, "Mani",      "Cobaya","Americana",      "01/06/2023", "Hembra", "🐹")
    )

    val citas = mutableListOf(
        Cita(
            id = 1,
            mascotaNombre = "Hachi",
            mascotaEspecie = "Perro",
            servicio = "Consulta General",
            fecha = "21/05/2026",
            horario = "03:30 PM",
            veterinario = "Por asignar",
            estado = "Pendiente",
            observaciones = "Mi perro está con vómitos y es hiperactivo"
        ),
        Cita(
            id = 2,
            mascotaNombre = "Hachi",
            mascotaEspecie = "Perro",
            servicio = "Grooming / Baño",
            fecha = "20/05/2026",
            horario = "05:00 PM",
            veterinario = "Dr. Pepe Fernandez",
            estado = "Confirmada"
        )
    )

    val historial = mutableListOf(
        Cita(
            id = 3,
            mascotaNombre = "Hachi",
            mascotaEspecie = "Perro",
            servicio = "Grooming / Baño",
            fecha = "15/04/2026",
            horario = "04:00 PM",
            veterinario = "Dr. Pepe Fernandez",
            estado = "Completada",
            diagnostico = "Sin observaciones",
            tratamiento = "Baño completo realizado"
        ),
        Cita(
            id = 4,
            mascotaNombre = "Luna",
            mascotaEspecie = "Perro",
            servicio = "Vacunación",
            fecha = "02/04/2026",
            horario = "10:00 AM",
            veterinario = "Dra. Luna Torres",
            estado = "Completada",
            diagnostico = "Animal sano",
            tratamiento = "Vacuna antirrábica aplicada"
        ),
        Cita(
            id = 5,
            mascotaNombre = "Papas",
            mascotaEspecie = "Gato",
            servicio = "Consulta General",
            fecha = "20/03/2026",
            horario = "11:00 AM",
            veterinario = "Dr. Marco Ruiz",
            estado = "Cancelada"
        ),
        Cita(
            id = 6,
            mascotaNombre = "Lalo",
            mascotaEspecie = "Perro",
            servicio = "Análisis de sangre",
            fecha = "10/03/2026",
            horario = "09:00 AM",
            veterinario = "Dr. Pepe Fernandez",
            estado = "Completada",
            diagnostico = "Valores normales",
            tratamiento = "Sin tratamiento necesario"
        )
    )

    val servicios = listOf(
        "Consulta General", "Grooming / Baño", "Vacunación",
        "Análisis de sangre", "Cirugía", "Desparasitación"
    )

    val horarios = listOf(
        "09:00 AM", "09:30 AM", "10:00 AM", "10:30 AM", "11:00 AM", "11:30 AM",
        "03:00 PM", "03:30 PM", "04:00 PM", "04:30 PM", "05:00 PM", "05:30 PM"
    )
}