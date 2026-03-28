#!/bin/bash
set -e

cd "$(dirname "$0")"

# ✅ Fuerza JDK 21 para todo el script (JBoss y CLI)
export JAVA_HOME="/usr/lib/jvm/java-21-openjdk"
export PATH="$JAVA_HOME/bin:$PATH"

./run-mvn21.sh clean package -DskipTests

DEPLOY_DIR="/opt/jboss-eap-8.0/standalone/deployments"
WAR="ProjectCrud-0.0.1-SNAPSHOT.war"

rm -f "$DEPLOY_DIR/$WAR"*
cp "target/$WAR" "$DEPLOY_DIR/"

# Encender JBoss EAP 8 si no está corriendo (mejor validar por puerto)
if ss -ltn | grep -q ':8080'; then
    echo "⚠️ JBoss ya está arriba (solo se desplegó el WAR)."
else
    echo "🚀 Iniciando JBoss EAP 8 con JDK 21..."
    JAVA_HOME="$JAVA_HOME" "$JAVA_HOME/bin/java" -version >/dev/null 2>&1 || true
    JAVA_HOME="$JAVA_HOME" /opt/jboss-eap-8.0/bin/standalone.sh &

    # Esperar a que el puerto 8080 esté arriba (máx 30s)
    for i in {1..30}; do
        if ss -ltn | grep -q ':8080'; then
            echo "✅ JBoss ya está arriba en 8080"
            break
        fi
        sleep 1
    done
fi

echo "📄 Log en vivo (Ctrl+C para salir):"
tail -f /opt/jboss-eap-8.0/standalone/log/server.log
