#!/bin/bash

nombres=()

for i in 1 2 3 4 5
do
    echo "Ingrese el nombre $i: " 
    read nombre
    nombres[$i]="$nombre"
done

echo "Los nombres ingresados son:"
echo "${nombres[@]}"

