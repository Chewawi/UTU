#!/bin/bash

opcion=0

while [ $opcion -ne 5 ]; do
    echo
    echo "Menu"
    echo "1) Sumar o restar"
    echo "2) Cuenta regresiva"
    echo "3) Tabla de multiplicar"
    echo "4) Usuario, fecha y hora"
    echo "5) Salir"
    echo
    echo -n "Opcion: "
    read opcion
    echo

    case $opcion in

        1)
            echo -n "Numero 1: "
            read n1
            echo -n "Numero 2: "
            read n2

            echo
            echo "1) Sumar"
            echo "2) Restar"
            read op

            echo
            if [ $op -eq 1 ]; then
                echo $((n1 + n2))
            else
                echo $((n1 - n2))
            fi
            ;;

        2)
            echo -n "Numero para cuenta regresiva: "
            read n
            echo
            while [ $n -ge 0 ]; do
                echo $n
                n=$((n-1))
            done
            ;;

        3)
            echo -n "Numero: "
            read n

            echo
            for i in 1 2 3 4 5 6 7 8 9 10; do
                echo "$n x $i = $((n*i))"
            done
            ;;

        4)
            echo "Usuario: $USER"
            echo "Fecha y hora:"
            date
            ;;

        5)
            echo "Fin"
            ;;

        *)
            echo "Opcion invalida"
            ;;
    esac

    echo
done
