#!/bin/bash
JAR="lib/mysql-connector-j-9.4.0.jar"
OUT_DIR=".out"

if [ ! -f "$JAR" ]; then
  echo "❌ No se encontró $JAR"
  echo "   Colocá el JAR del conector MySQL en la carpeta lib/"
  exit 1
fi

mkdir -p "$OUT_DIR"

echo "🧱 Compilando CrudJugadores.java..."
javac -cp ".:$JAR" -d "$OUT_DIR" CrudJugadores.java
if [ $? -ne 0 ]; then
  echo "❌ Error al compilar."
  exit 1
fi

echo "🚀 Ejecutando aplicación..."
java -Dsun.java2d.uiScale=2 -cp "$OUT_DIR:$JAR" CrudJugadores
