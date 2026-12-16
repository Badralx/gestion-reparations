# Image de développement : Java 17 + Maven + client MySQL + bureau virtuel pour Swing
FROM maven:3.9-eclipse-temurin-17

ENV DEBIAN_FRONTEND=noninteractive \
    DISPLAY=:1 \
    SCREEN_RESOLUTION=1366x768x24 \
    TZ=Africa/Casablanca \
    LANG=C.UTF-8

# - git, client MySQL           : travail quotidien
# - xvfb, fluxbox               : écran virtuel + gestionnaire de fenêtres
# - x11vnc, novnc, websockify   : voir l'écran depuis le navigateur (port 6080)
# - lib*, fonts                 : bibliothèques graphiques nécessaires à Swing
RUN apt-get update && apt-get install -y --no-install-recommends \
        git mysql-client curl nano tzdata \
        xvfb fluxbox x11vnc novnc websockify \
        libxext6 libxrender1 libxtst6 libxi6 libfreetype6 fontconfig fonts-dejavu \
    && ln -sf /usr/share/novnc/vnc.html /usr/share/novnc/index.html \
    && rm -rf /var/lib/apt/lists/*

COPY start-desktop.sh /usr/local/bin/start-desktop.sh
RUN chmod +x /usr/local/bin/start-desktop.sh

WORKDIR /workspace
EXPOSE 8080 6080 5900

ENTRYPOINT ["/usr/local/bin/start-desktop.sh"]
CMD ["sleep", "infinity"]
