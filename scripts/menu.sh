#!/bin/bash

# Bucle infinito para mostrar el menú continuamente
while true; do
    clear
    echo "===== MENU PRINCIPAL ====="
    echo "1) Invertir texto"
    echo "2) Contar palabras"
    echo "3) Ver fecha actual"
    echo "4) Calculadora completa"
    echo "5) Conversor de unidades"
    echo "6) Información del sistema"
    echo "7) Salir"
    echo "=========================="
    read -p "Elegí una opción: " opcion  # Pedimos al usuario que elija

    case $opcion in

        1)
            # Invertir el texto ingresado
            read -p "Ingrese un texto: " txt
            echo "Texto invertido: $(echo "$txt" | rev)"
            read -p "Presione Enter para continuar..."
            ;;

        2)
            # Contar palabras de una frase
            read -p "Ingrese una frase: " frase
            cantidad=$(echo "$frase" | wc -w)
            echo "Cantidad de palabras: $cantidad"
            read -p "Presione Enter para continuar..."
            ;;

        3)
            # Mostrar la fecha actual
            echo "Fecha actual:"
            date
            read -p "Presione Enter para continuar..."
            ;;

        4)
            # Calculadora con varias operaciones
            echo "===== CALCULADORA ====="
            echo "a) Sumar"
            echo "b) Restar"
            echo "c) Multiplicar"
            echo "d) Dividir"
            echo "e) Potencia"
            echo "f) Módulo"
            read -p "Elegí una operación: " op

            read -p "Primer número: " n1
            read -p "Segundo número: " n2

            case $op in
                a) resultado=$((n1 + n2)) ;;
                b) resultado=$((n1 - n2)) ;;
                c) resultado=$((n1 * n2)) ;;
                d) resultado=$((n1 / n2)) ;;
                e) resultado=$((n1 ** n2)) ;;
                f) resultado=$((n1 % n2)) ;;
                *) echo "Operación inválida"; continue ;;
            esac

            echo "Resultado: $resultado"
            read -p "Presione Enter para continuar..."
            ;;

        5)
            # Conversor de unidades
            echo "===== CONVERSOR ====="
            echo "a) Celsius a Fahrenheit"
            echo "b) Fahrenheit a Celsius"
            echo "c) Kilómetros a Millas"
            echo "d) Millas a Kilómetros"
            read -p "Elegí una conversión: " conv

            case $conv in
                a)
                    read -p "Celsius: " c
                    echo "Fahrenheit: $(echo "$c*1.8+32" | bc)"
                    ;;
                b)
                    read -p "Fahrenheit: " f
                    echo "Celsius: $(echo "($f-32)/1.8" | bc)"
                    ;;
                c)
                    read -p "Kilómetros: " km
                    echo "Millas: $(echo "$km*0.621371" | bc)"
                    ;;
                d)
                    read -p "Millas: " mi
                    echo "Kilómetros: $(echo "$mi*1.60934" | bc)"
                    ;;
                *)
                    echo "Conversión inválida"
                    ;;
            esac

            read -p "Presione Enter para continuar..."
            ;;

        6)
            # Mostrar información básica del sistema
            echo "===== INFORMACIÓN DEL SISTEMA ====="
            echo "Sistema operativo: $(uname -o)"
            echo "Kernel: $(uname -r)"
            echo "Procesador: $(uname -p)"
            echo "RAM disponible:"
            free -h
            echo "Tiempo desde el encendido:"
            uptime
            read -p "Presione Enter para continuar..."
            ;;

        7)
            # Salir del programa
            echo "Saliendo..."
            exit
            ;;

        *)
            # Opción no válida
            echo "Opción inválida"
            read -p "Presione Enter para continuar..."
            ;;
    esac
done
