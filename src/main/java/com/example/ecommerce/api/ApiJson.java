package com.example.ecommerce.api;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

public final class ApiJson {

    private static final Gson GSON = new GsonBuilder()
            .disableHtmlEscaping()
            .create();

    private ApiJson() {
    }

    public static Gson gson() {
        return GSON;
    }

    public static JsonObject readBody(HttpServletRequest req) throws IOException {
        String raw = new String(req.getInputStream().readAllBytes(), StandardCharsets.UTF_8).trim();
        if (raw.isEmpty()) {
            return new JsonObject();
        }
        JsonElement el = JsonParser.parseString(raw);
        return el.isJsonObject() ? el.getAsJsonObject() : new JsonObject();
    }

    public static void writeJson(HttpServletResponse resp, int status, Object body) throws IOException {
        resp.setStatus(status);
        resp.setCharacterEncoding(StandardCharsets.UTF_8.name());
        resp.setContentType("application/json");
        resp.getWriter().write(GSON.toJson(body));
    }

    public static void writeJson(HttpServletResponse resp, int status, JsonObject body) throws IOException {
        resp.setStatus(status);
        resp.setCharacterEncoding(StandardCharsets.UTF_8.name());
        resp.setContentType("application/json");
        resp.getWriter().write(GSON.toJson(body));
    }
}
