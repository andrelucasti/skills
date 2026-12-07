#!/usr/bin/env bash

set -euo pipefail

usage() {
  cat <<'EOF'
Uso:
  ./install.sh <caminho-de-destino>

Cria uma pasta .agents no caminho informado e copia para ela a estrutura
versionada deste repositório.

Exemplos:
  ./install.sh ~/Projects/meu-projeto
  ./install.sh /caminho/para/meu-projeto/.agents
EOF
}

if [[ $# -ne 1 ]]; then
  usage >&2
  exit 1
fi

SCRIPT_DIR="$(cd -- "$(dirname -- "${BASH_SOURCE[0]}")" && pwd)"
DESTINATION="$1"

# Aceita tanto a pasta-pai quanto um caminho que já termine em .agents.
if [[ "$(basename -- "$DESTINATION")" == ".agents" ]]; then
  AGENTS_DIR="$DESTINATION"
else
  AGENTS_DIR="${DESTINATION%/}/.agents"
fi

mkdir -p -- "$AGENTS_DIR"
AGENTS_DIR="$(cd -- "$AGENTS_DIR" && pwd)"

case "$AGENTS_DIR/" in
  "$SCRIPT_DIR/"*)
    echo "Erro: o destino não pode ficar dentro do próprio repositório." >&2
    exit 1
    ;;
esac

if command -v rsync >/dev/null 2>&1; then
  rsync -a \
    --exclude='.git/' \
    --exclude='.agents/' \
    --exclude='.DS_Store' \
    --exclude='install.sh' \
    "$SCRIPT_DIR/" "$AGENTS_DIR/"
else
  # Fallback para sistemas sem rsync.
  while IFS= read -r -d '' item; do
    name="$(basename -- "$item")"
    case "$name" in
      .git|.agents|.DS_Store|install.sh) continue ;;
    esac
    cp -R -- "$item" "$AGENTS_DIR/"
  done < <(find "$SCRIPT_DIR" -mindepth 1 -maxdepth 1 -print0)
fi

echo "Estrutura copiada para: $AGENTS_DIR"
