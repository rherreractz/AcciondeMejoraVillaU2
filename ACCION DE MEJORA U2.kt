package com.example.variables93

/**
 * Project: Variables93
 * From: com.example.variables93
 * Created by: rherrera
 * On: 07/07/2026
 * All rights reserved: 2026
 */

val titulos = mutableListOf<String>()
val autores = mutableListOf<String>()
val ejemplares = mutableListOf<Int>()

fun main() {

    while (true) {
        println("""
            ========= BIBLIOTECA ESCOLAR =======
            1.- REGISTRAR LIBRO
            2.- REGISTRAR PRESTAMO
            3.- CONSULTAR LIBRO
            4.- MOSTRAR ESTADISTICAS
            5.- SALIR
        """.trimIndent())
        println("SELECCIONE UNA OPCION:")

        val opcion = readln().trim()

        when (opcion) {

            "1" -> {
                while (true) {

                    println("INGRESE EL TITULO DEL LIBRO")
                    val titulo = readln().trim()

                    if (titulo.isEmpty()) {
                        println("EL TITULO NO PUEDE ESTAR VACIO, INTENTE DE NUEVO")
                    } else if (buscarIndice(titulo) != -1) {
                        println("EL LIBRO '$titulo' YA ESTA REGISTRADO")
                    } else {
                        println("INGRESE EL AUTOR DEL LIBRO")
                        val autor = readln().trim()

                        if (autor.isEmpty()) {
                            println("EL AUTOR NO PUEDE ESTAR VACIO, INTENTE DE NUEVO")
                        } else {
                            println("INGRESE LA CANTIDAD DE EJEMPLARES DISPONIBLES")
                            val cantidad = readln().trim().toIntOrNull()

                            if (cantidad == null || cantidad <= 0) {
                                println("CANTIDAD INVALIDA, DEBE SER MAYOR QUE CERO")
                            } else {
                                titulos.add(titulo)
                                autores.add(autor)
                                ejemplares.add(cantidad)
                                println("LIBRO REGISTRADO EXITOSAMENTE: $titulo")
                            }
                        }
                    }

                    println("DESEA REGISTRAR OTRO LIBRO: Y/N")
                    val otro = readln().trim().uppercase()
                    if (otro == "N") break
                }
            }

            "2" -> {
                while (true) {

                    println("INGRESE EL TITULO DEL LIBRO A PRESAR")
                    val titulo = readln().trim()
                    val indice = buscarIndice(titulo)

                    if (indice == -1) {
                        println("EL LIBRO '$titulo' NO EXISTE. REGISTRELO PRIMERO")
                    } else {
                        println("INGRESE LA CANTIDAD DE EJEMPLARES SOLICITADOS")
                        val solicitados = readln().trim().toIntOrNull()

                        if (solicitados == null || solicitados <= 0) {
                            println("CANTIDAD INVALIDA, INTENTE DE NUEVO")
                        } else if (solicitados > ejemplares[indice]) {
                            println("NO HAY SUFICIENTES EJEMPLARES DISPONIBLES")
                            println("EJEMPLARES DISPONIBLES: ${ejemplares[indice]}")
                        } else {
                            ejemplares[indice] -= solicitados
                            println("PRESTAMO REGISTRADO PARA: ${titulos[indice]}")
                            println("EJEMPLARES RESTANTES: ${ejemplares[indice]}")
                        }
                    }

                    println("DESEA REGISTRAR OTRO PRESTAMO: Y/N")
                    val otro = readln().trim().uppercase()
                    if (otro == "N") break
                }
            }

            "3" -> {
                if (titulos.isEmpty()) {
                    println("NO HAY LIBROS REGISTRADOS")
                } else {
                    while (true) {

                        println("INGRESE EL TITULO DEL LIBRO A CONSULTAR")
                        val titulo = readln().trim()
                        val indice = buscarIndice(titulo)

                        if (indice == -1) {
                            println("EL LIBRO '$titulo' NO EXISTE")
                        } else {
                            println("TITULO: ${titulos[indice]}")
                            println("AUTOR: ${autores[indice]}")
                            println("EJEMPLARES DISPONIBLES: ${ejemplares[indice]}")
                            println("ESTADO: ${obtenerEstado(ejemplares[indice])}")
                        }

                        println("DESEA CONSULTAR OTRO LIBRO: Y/N")
                        val otro = readln().trim().uppercase()
                        if (otro == "N") break
                    }
                }
            }

            "4" -> {
                mostrarEstadisticas()
            }

            "5" -> {
                println("ESTA CERRANDO EL PROGRAMA, ESTA SEGURO QUE DESEA CONTINUAR? Y/N")
                val confirmacion = readln().trim().uppercase()

                if (confirmacion == "Y") {
                    println("SALIENDO")
                    return
                }
            }

            else -> println("OPCION INVALIDA, INTENTE DE NUEVO")
        }
    }
}

fun buscarIndice(titulo: String): Int {
    for (i in titulos.indices) {
        if (titulos[i].equals(titulo, ignoreCase = true)) {
            return i
        }
    }
    return -1
}

fun obtenerEstado(cantidad: Int): String {
    return when {
        cantidad == 0 -> "AGOTADO"
        cantidad <= 2 -> "POCAS EXISTENCIAS"
        else -> "DISPONIBLE"
    }
}

fun calcularTotalEjemplares(): Int {
    var total = 0
    for (e in ejemplares) {
        total += e
    }
    return total
}

fun buscarIndiceMayor(): Int {
    var indiceMayor = 0
    for (i in ejemplares.indices) {
        if (ejemplares[i] > ejemplares[indiceMayor]) {
            indiceMayor = i
        }
    }
    return indiceMayor
}

fun buscarIndiceMenor(): Int {
    var indiceMenor = 0
    for (i in ejemplares.indices) {
        if (ejemplares[i] < ejemplares[indiceMenor]) {
            indiceMenor = i
        }
    }
    return indiceMenor
}

fun mostrarEstadisticas() {
    if (titulos.isEmpty()) {
        println("NO HAY LIBROS REGISTRADOS")
        return
    }

    val totalLibros = titulos.size
    val totalEjemplares = calcularTotalEjemplares()
    val promedio = totalEjemplares.toDouble() / totalLibros

    val indiceMayor = buscarIndiceMayor()
    val indiceMenor = buscarIndiceMenor()

    var cantAgotados = 0
    var cantDisponibles = 0

    for (e in ejemplares) {
        if (e == 0) {
            cantAgotados++
        } else {
            cantDisponibles++
        }
    }

    println("""
        TOTAL DE LIBROS REGISTRADOS: $totalLibros
        TOTAL DE EJEMPLARES DISPONIBLES: $totalEjemplares
        PROMEDIO DE EJEMPLARES POR LIBRO: $promedio
        LIBRO CON MAYOR CANTIDAD DE EJEMPLARES: ${titulos[indiceMayor]} (${ejemplares[indiceMayor]})
        LIBRO CON MENOR CANTIDAD DE EJEMPLARES: ${titulos[indiceMenor]} (${ejemplares[indiceMenor]})
        CANTIDAD DE LIBROS AGOTADOS: $cantAgotados
        CANTIDAD DE LIBROS DISPONIBLES: $cantDisponibles
    """.trimIndent())
}