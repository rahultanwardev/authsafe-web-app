#!/bin/sh
set -eu

CONFIG_PATH="/usr/share/nginx/html/assets/config.json"
API_URL_VALUE="${API_URL:-http://localhost:8080/api}"

cat > "$CONFIG_PATH" <<EOF
{
  "apiUrl": "$API_URL_VALUE"
}
EOF

exec nginx -g "daemon off;"
