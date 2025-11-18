#!/bin/bash

nombres=()

for i in 1 2 3 4 5
do
    while true
    do
        echo "ingresa un nombre para la carpeta nº $i:"
        read nombre

        if [ -d "$nombre" ]; then
            echo "la carpeta '$nombre' ya existe. ingresa otro nombre."
        else
            mkdir "$nombre"
            nombres[$i]="$nombre"
            break
        fi
    done
done

echo "Las carpetas '${nombres[@]}' fueron creadas!"


