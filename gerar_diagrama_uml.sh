#!/bin/bash

# Diretório raiz do projeto
PROJECT_DIR="."
OUTPUT_FILE="diagrama_basico.puml"
IMAGE_FILE="diagrama_basico.svg"

if ! command -v plantuml &> /dev/null; then
    echo "❌ PlantUML não está instalado. Instale com: sudo apt install plantuml"
    exit 1
fi

echo "@startuml" > "$OUTPUT_FILE"
echo "" >> "$OUTPUT_FILE"

# Geração de pacotes e classes
find "$PROJECT_DIR" -type d | while read -r dir; do
  if echo "$dir" | grep -iqE "(test|exception)"; then continue; fi

  has_java=$(find "$dir" -maxdepth 1 -name "*.java" ! -iname "*test*" ! -iname "*exception*" | wc -l)
  if [ "$has_java" -gt 0 ]; then
    package=$(echo "$dir" | sed "s|^\./||" | tr '/' '.')

    # Corrigir nome do pacote inválido
    if [ -z "$package" ] || [ "$package" = "." ]; then
      echo "package root {" >> "$OUTPUT_FILE"
    else
      echo "package $package {" >> "$OUTPUT_FILE"
    fi

    find "$dir" -maxdepth 1 -name "*.java" ! -iname "*test*" ! -iname "*exception*" | while read -r file; do
      class_name=$(basename "$file" .java)

      if grep -q "interface $class_name" "$file"; then
        echo "  interface $class_name {" >> "$OUTPUT_FILE"
      elif grep -q "abstract class $class_name" "$file"; then
        echo "  abstract class $class_name {" >> "$OUTPUT_FILE"
      elif grep -q "class $class_name" "$file"; then
        echo "  class $class_name {" >> "$OUTPUT_FILE"
      else
        continue
      fi

      # Adicionar atributos (variáveis de instância)
      grep -E "^\s*(public|private|protected)\s+[^;=]+\s+\w+\s*;" "$file" | \
        sed -E 's/^\s*(public|private|protected)\s+([^\s]+)\s+(\w+)\s*;.*/    \1 \2 \3/' >> "$OUTPUT_FILE"

      # Adicionar métodos
      grep -E "^\s*(public|private|protected)\s+[^\s]+\s+\w+\s*\([^)]*\)\s*{" "$file" | \
        sed -E 's/^\s*(public|private|protected)\s+([^\s]+)\s+(\w+)\s*\(([^)]*)\).*/    \1 \2 \3(\4)/' >> "$OUTPUT_FILE"

      echo "  }" >> "$OUTPUT_FILE"
    done

    echo "}" >> "$OUTPUT_FILE"
    echo "" >> "$OUTPUT_FILE"
  fi
done

# Relações entre classes
echo "' Relações" >> "$OUTPUT_FILE"
find "$PROJECT_DIR" -name "*.java" ! -iname "*test*" ! -iname "*exception*" | while read -r file; do
  class_name=$(basename "$file" .java)

  parent=$(grep -oP "class $class_name\s+extends\s+\K[A-Za-z0-9_]+" "$file")
  [ -n "$parent" ] && echo "$parent <|-- $class_name" >> "$OUTPUT_FILE"

  interfaces=$(grep -oP "class $class_name.*implements\s+\K[A-Za-z0-9_, ]+" "$file")
  for interface in $(echo "$interfaces" | tr ',' ' '); do
    [ -n "$interface" ] && echo "$interface <|.. $class_name" >> "$OUTPUT_FILE"
  done

  int_ext=$(grep -oP "interface $class_name\s+extends\s+\K[A-Za-z0-9_, ]+" "$file")
  for iface in $(echo "$int_ext" | tr ',' ' '); do
    [ -n "$iface" ] && echo "$iface <|-- $class_name" >> "$OUTPUT_FILE"
  done
done

echo "" >> "$OUTPUT_FILE"
echo "@enduml" >> "$OUTPUT_FILE"

# Gerar SVG
plantuml -tsvg "$OUTPUT_FILE" > /dev/null 2>&1

echo "✅ Arquivo PlantUML gerado: $OUTPUT_FILE"
echo "✅ Imagem SVG gerada: $IMAGE_FILE"
