package com.reparation.server;

import com.reparation.dao.JpaUtil;
import com.reparation.server.handler.AuthHandler;
import com.reparation.server.handler.BoutiqueHandler;
import com.reparation.server.handler.CaisseHandler;
import com.reparation.server.handler.PaiementHandler;
import com.reparation.server.handler.PretHandler;
import com.reparation.server.handler.ReparationHandler;
import com.reparation.server.handler.SuiviHandler;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.util.concurrent.Executors;

/**
 * Serveur web de la plateforme (API JSON avec Gson).
 * Lancer : mvn -pl reparation-server exec:java   (après mvn install)
 */
public class ServerMain {

    public static void main(String[] args) throws IOException {
        int port = Integer.parseInt(System.getenv().getOrDefault("PORT", "8080"));

        HttpServer server = HttpServer.create(new InetSocketAddress("0.0.0.0", port), 0);
        server.createContext("/api/auth", new AuthHandler());
        server.createContext("/api/suivi", new SuiviHandler());
        server.createContext("/api/boutique", new BoutiqueHandler());
        server.createContext("/api/reparations", new ReparationHandler());
        server.createContext("/api/paiements", new PaiementHandler());
        server.createContext("/api/caisse", new CaisseHandler());
        server.createContext("/api/prets", new PretHandler());
        server.setExecutor(Executors.newFixedThreadPool(8));

        JpaUtil.emf(); // connexion à MySQL + création des tables au démarrage
        server.start();
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            server.stop(0);
            JpaUtil.close();
        }));
        System.out.println("Serveur démarré sur http://localhost:" + port);
    }
}
