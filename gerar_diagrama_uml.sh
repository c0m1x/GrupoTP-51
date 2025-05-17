#!/bin/bash

# Script para gerar diagrama UML com métodos, atributos e relações

# Configurações básicas
PROJECT_DIR="."
OUTPUT_FILE="diagrama_completo.puml"
IMAGE_FILE="diagrama_completo.svg"

# Verifica se o PlantUML está instalado
if ! command -v plantuml &> /dev/null; then
    echo "❌ PlantUML não está instalado. Instale com: sudo apt install plantuml"
    exit 1
fi

# Inicia o arquivo PlantUML
echo "@startuml" > "$OUTPUT_FILE"
echo "" >> "$OUTPUT_FILE"

# Processa os arquivos Java agrupados por pacotes
find "$PROJECT_DIR" -type d | while read -r dir; do
    # Ignora diretórios de teste e exceção
    if echo "$dir" | grep -iqE "(test|exception)"; then 
        continue
    fi
    
    has_java=$(find "$dir" -maxdepth 1 -name "*.java" ! -iname "*test*" ! -iname "*exception*" | wc -l)
    
    if [ "$has_java" -gt 0 ]; then
        package=$(echo "$dir" | sed "s|^\./||" | tr '/' '.')
        if [ "$package" = "." ]; then
            package="default"
        fi
        echo "package \"$package\" {" >> "$OUTPUT_FILE"
        
        find "$dir" -maxdepth 1 -name "*.java" ! -iname "*test*" ! -iname "*exception*" | while read -r file; do
            class_name=$(basename "$file" .java)
            
            # Detecta o tipo de classe usando uma abordagem mais robusta
            class_type="class"
            if grep -q "interface.*$class_name" "$file"; then
                class_type="interface"
            elif grep -q "abstract.*class.*$class_name" "$file"; then
                class_type="abstract class"
            elif grep -q "enum.*$class_name" "$file"; then
                class_type="enum"
            fi
            
            # Registra a classe no diagrama
            echo "  $class_type $class_name {" >> "$OUTPUT_FILE"
            
            # Extrai todos os atributos
            grep -E "^\s*(private|public|protected)\s+[A-Za-z0-9_<>\[\],\. ]+\s+[A-Za-z0-9_]+\s*(=.*)?;" "$file" | 
            while read -r attr; do
                visibility=""
                if echo "$attr" | grep -q "private"; then
                    visibility="-"
                elif echo "$attr" | grep -q "public"; then
                    visibility="+"
                elif echo "$attr" | grep -q "protected"; then
                    visibility="#"
                fi
                
                # Extrai tipo e nome
                type=$(echo "$attr" | sed -r 's/^\s*(private|public|protected)\s+([A-Za-z0-9_<>\[\],\. ]+)\s+.*/\2/' | tr -s ' ')
                name=$(echo "$attr" | sed -r 's/^\s*(private|public|protected)\s+[A-Za-z0-9_<>\[\],\. ]+\s+([A-Za-z0-9_]+).*/\2/')
                echo "    $visibility $name : $type" >> "$OUTPUT_FILE"
            done
            
            # Linha divisória se houver atributos
            if grep -q "^\s*(private|public|protected)\s+[A-Za-z0-9_<>\[\],\. ]+\s+[A-Za-z0-9_]+\s*(=.*)?;" "$file"; then
                has_methods=$(grep -E "^\s*(public|private|protected)\s+[A-Za-z0-9_<>\[\],\. ]+\s+[A-Za-z0-9_]+\s*\(" "$file" | grep -v -E "(class|interface|enum)" | wc -l)
                if [ "$has_methods" -gt 0 ]; then
                    echo "    --" >> "$OUTPUT_FILE"
                fi
            fi
            
            # Extrai todos os métodos (melhorada para evitar capturar declarações de classe)
            grep -E "^\s*(public|private|protected)\s+[A-Za-z0-9_<>\[\],\. ]+\s+[A-Za-z0-9_]+\s*\([^)]*\)" "$file" |
            grep -v -E "^\s*(public|private|protected)\s+(class|interface|enum)" |
            while read -r method; do
                visibility=""
                if echo "$method" | grep -q "private"; then
                    visibility="-"
                elif echo "$method" | grep -q "public"; then
                    visibility="+"
                elif echo "$method" | grep -q "protected"; then
                    visibility="#"
                fi
                
                # Extrai tipo de retorno, nome e parâmetros 
                return_type=$(echo "$method" | sed -r 's/^\s*(private|public|protected)\s+([A-Za-z0-9_<>\[\],\. ]+)\s+.*/\2/' | tr -s ' ')
                name=$(echo "$method" | sed -r 's/^\s*(private|public|protected)\s+[A-Za-z0-9_<>\[\],\. ]+\s+([A-Za-z0-9_]+).*/\2/')
                params=$(echo "$method" | sed -r 's/.*\(([^)]*)\).*/\1/')
                
                echo "    $visibility $name($params) : $return_type" >> "$OUTPUT_FILE"
            done
            
            echo "  }" >> "$OUTPUT_FILE"
        done
        
        echo "}" >> "$OUTPUT_FILE"
        echo "" >> "$OUTPUT_FILE"
    fi
done

# Adiciona as relações entre classes
echo "' Relações" >> "$OUTPUT_FILE"

# Processa herança (extends) e implementação (implements)
find "$PROJECT_DIR" -name "*.java" ! -iname "*test*" ! -iname "*exception*" | while read -r file; do
    class_name=$(basename "$file" .java)
    
    # Relação de herança (melhorada para encontrar diferentes formatos de declaração)
    parent=$(grep -E "class\s+$class_name\s+extends\s+([A-Za-z0-9_]+)" "$file" | sed -r "s/.*extends\s+([A-Za-z0-9_]+).*/\1/")
    [ -n "$parent" ] && echo "$parent <|-- $class_name" >> "$OUTPUT_FILE"
    
    # Relação de implementação 
    implements=$(grep -E "class\s+$class_name.*(implements)\s+([A-Za-z0-9_, ]+)" "$file" | sed -r "s/.*implements\s+([A-Za-z0-9_, ]+).*/\1/")
    if [ -n "$implements" ]; then
        echo "$implements" | tr ',' '\n' | sed 's/^ *//' | while read -r interface; do
            [ -n "$interface" ] && echo "$interface <|.. $class_name" >> "$OUTPUT_FILE"
        done
    fi
    
    # Herança entre interfaces
    int_ext=$(grep -E "interface\s+$class_name\s+extends\s+([A-Za-z0-9_, ]+)" "$file" | sed -r "s/.*extends\s+([A-Za-z0-9_, ]+).*/\1/")
    if [ -n "$int_ext" ]; then
        echo "$int_ext" | tr ',' '\n' | sed 's/^ *//' | while read -r parent_int; do
            [ -n "$parent_int" ] && echo "$parent_int <|-- $class_name" >> "$OUTPUT_FILE"
        done
    fi
    
    # Relações de associação (campos de outras classes)
    grep -E "^\s*(private|public|protected)\s+[A-Za-z0-9_]+\s+[A-Za-z0-9_]+" "$file" |
    grep -v -E "(String|Integer|Double|Boolean|Float|Long|Byte|Short|Character|int|double|float|char|boolean|byte|short|long|void)" |
    while read -r line; do
        type=$(echo "$line" | sed -r 's/^\s*(private|public|protected)\s+([A-Za-z0-9_]+).*/\2/')
        [ -n "$type" ] && echo "$class_name --> $type" >> "$OUTPUT_FILE"
    done
    
    # Relações com coleções (List, Set, Map)
    grep -E "^\s*(private|public|protected)\s+(List|Set|Map|Collection)<([A-Za-z0-9_]+)>" "$file" |
    while read -r line; do
        type=$(echo "$line" | sed -r 's/.*<([A-Za-z0-9_]+)>.*/\1/')
        [ -n "$type" ] && echo "$class_name \"1\" --> \"*\" $type" >> "$OUTPUT_FILE"
    done
done

# Finaliza o arquivo PlantUML
echo "@enduml" >> "$OUTPUT_FILE"

# Gera o SVG
plantuml -tsvg "$OUTPUT_FILE" > /dev/null 2>&1

echo "✅ Arquivo PlantUML gerado: $OUTPUT_FILE"
echo "✅ Imagem SVG gerada: $IMAGE_FILE"