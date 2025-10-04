package com.practice;

import com.fasterxml.jackson.core.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.util.Map;

import static javax.swing.text.html.FormSubmitEvent.MethodType.GET;
import static javax.swing.text.html.FormSubmitEvent.MethodType.POST;

public class Api {
    private static final String BASE_ENDPOINT = "/v1/candyman";
    private static final CandyMan candyMan = new CandyMan();
    private static final ObjectMapper mapper = new ObjectMapper();
    private static HttpServer server;

    public static void startServer(int port) throws IOException {
        server = HttpServer.create(new InetSocketAddress(port), 0);

        server.createContext(BASE_ENDPOINT + "/fill-bag", Api::handleFillBag);
        server.createContext(BASE_ENDPOINT + "/add-candystick", Api::handleAddCandyStick);
        server.createContext(BASE_ENDPOINT + "/get-total-candies", Api::handleGetTotalCandies);
        server.createContext(BASE_ENDPOINT + "/get-avg-size", Api::handleGetAvgSize);
        server.createContext(BASE_ENDPOINT + "/get-red-chance", Api::handleGetRedChance);
        server.createContext(BASE_ENDPOINT + "/get-random-candy", Api::handleGetRandomCandy);

        server.start();
        System.out.println("API running at http://localhost:" + port);
    }

    public static void stopServer() throws IOException {
        if (server != null) {
            server.stop(0);
        }
    }

    // -- Handlers --
    private static void handleFillBag(HttpExchange exchange) throws IOException {
        if (POST.toString().equals(exchange.getRequestMethod())) {
            candyMan.addRandomCandies();
            sendJson(exchange, 201, Map.of("message", "Candy bag filled"));
        } else {
            throw new RuntimeException("Unsupported HTTP method: " + exchange.getRequestMethod() + "\nMust be POST");
        }
    }

    private static void handleAddCandyStick(HttpExchange exchange) throws IOException {
        if (POST.toString().equals(exchange.getRequestMethod())) {
            try (InputStream is = exchange.getRequestBody()) {
                CandyStick candy = mapper.readValue(is, CandyStick.class);
                candyMan.addCandy(candy);
                sendJson(exchange, 201, Map.of("message", "CandyStick added"));
            } catch (Exception e) {
                sendJson(exchange, 400, Map.of("error", "Invalid JSON"));
            }
        } else {
            sendJson(exchange, 400, Map.of("error", "Method Not Allowed"));
        }
    }

    private static void handleGetTotalCandies(HttpExchange exchange) throws IOException {
        if (GET.toString().equals(exchange.getRequestMethod())) {
            int total = candyMan.getTotalAmount();
            sendJson(exchange, 200, total);
        }
    }

    private static void handleGetAvgSize(HttpExchange exchange) throws IOException {
        if (GET.toString().equals(exchange.getRequestMethod())) {
            int avg = candyMan.getAverageSize();
            sendJson(exchange, 200, avg);
        }
    }

    private static void handleGetRedChance(HttpExchange exchange) throws IOException {
        if (GET.toString().equals(exchange.getRequestMethod())) {
            double decimal = candyMan.getRedCandyChance();
            sendJson(exchange, 200, decimal);
        }
    }

    private static void handleGetRandomCandy(HttpExchange exchange) throws IOException {
        if (GET.toString().equals(exchange.getRequestMethod())) {
            CandyStick candy = candyMan.getARandomCandy();
            sendJson(exchange, 200, candy);
        }
    }

    // -- Helper --
    private static void sendJson(HttpExchange exchange, int status, Object body) throws IOException {
        exchange.getResponseHeaders().set("Content-Type", "application/json");
        byte[] responseBody = mapper.writeValueAsBytes(body);
        exchange.sendResponseHeaders(status, responseBody.length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(responseBody);
        }
    }

    public static void main(String[] args) throws IOException {
        startServer(8080);
        System.out.println("Practice API running at http://localhost:" + 8080);
    }
}