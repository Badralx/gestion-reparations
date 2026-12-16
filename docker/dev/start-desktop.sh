#!/usr/bin/env bash
# Démarre le bureau virtuel (pour Swing) puis exécute la commande demandée.
set -e

rm -f /tmp/.X1-lock /tmp/.X11-unix/X1

Xvfb :1 -screen 0 "${SCREEN_RESOLUTION:-1366x768x24}" -nolisten tcp >/tmp/xvfb.log 2>&1 &
sleep 1
fluxbox >/tmp/fluxbox.log 2>&1 &
x11vnc -display :1 -forever -shared -nopw -quiet -rfbport 5900 >/tmp/x11vnc.log 2>&1 &
websockify --web /usr/share/novnc 6080 localhost:5900 >/tmp/novnc.log 2>&1 &

echo "Bureau Swing disponible sur http://localhost:6080 (cliquer sur « Connect »)"

exec "$@"
