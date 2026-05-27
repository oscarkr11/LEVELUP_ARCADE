package service;

import java.io.IOException;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class LlmService {

    private static final String API_URL = "https://openrouter.ai/api/v1/chat/completions";
    private static final String DEFAULT_MODEL = "openrouter/free";

    private final String apiKey;
    private final String model;

    public LlmService() {
        this.apiKey = System.getenv("OPENROUTER_API_KEY");
        this.model = obtenerVariableEntorno("OPENROUTER_MODEL", DEFAULT_MODEL);
    }

    public String generarRespuesta(String prompt) {
        if (apiKey == null || apiKey.trim().isEmpty()) {
            return "No se ha configurado la variable de entorno OPENROUTER_API_KEY.";
        }

        String json = construirJson(prompt);

        try {
            HttpURLConnection conexion = crearConexion();
            enviarJson(conexion, json);

            int codigoRespuesta = conexion.getResponseCode();
            String cuerpoRespuesta = leerRespuesta(conexion, codigoRespuesta);

            if (codigoRespuesta < 200 || codigoRespuesta >= 300) {
                return "Error en la respuesta de OpenRouter. Codigo: "
                        + codigoRespuesta + ". Detalle: " + extraerMensajeError(cuerpoRespuesta);
            }

            return extraerTextoGenerado(cuerpoRespuesta);

        } catch (IOException e) {
            return "Error de conexion con OpenRouter: " + e.getMessage();
        }
    }

    private HttpURLConnection crearConexion() throws IOException {
        URL url = new URL(API_URL);
        HttpURLConnection conexion = (HttpURLConnection) url.openConnection();

        conexion.setRequestMethod("POST");
        conexion.setConnectTimeout(15000);
        conexion.setReadTimeout(45000);
        conexion.setDoOutput(true);
        conexion.setRequestProperty("Authorization", "Bearer " + apiKey);
        conexion.setRequestProperty("Content-Type", "application/json");
        conexion.setRequestProperty("HTTP-Referer", "http://localhost");
        conexion.setRequestProperty("X-Title", "LevelUp Arcade");

        return conexion;
    }

    private void enviarJson(HttpURLConnection conexion, String json) throws IOException {
        byte[] datos = json.getBytes(StandardCharsets.UTF_8);

        try (OutputStream outputStream = conexion.getOutputStream()) {
            outputStream.write(datos);
        }
    }

    private String leerRespuesta(HttpURLConnection conexion, int codigoRespuesta) throws IOException {
        InputStream inputStream;

        if (codigoRespuesta >= 200 && codigoRespuesta < 300) {
            inputStream = conexion.getInputStream();
        } else {
            inputStream = conexion.getErrorStream();
        }

        if (inputStream == null) {
            return "";
        }

        try (InputStream stream = inputStream) {
            ByteArrayOutputStream buffer = new ByteArrayOutputStream();
            byte[] datos = new byte[1024];
            int leidos;

            while ((leidos = stream.read(datos)) != -1) {
                buffer.write(datos, 0, leidos);
            }

            return new String(buffer.toByteArray(), StandardCharsets.UTF_8);
        }
    }

    private String construirJson(String prompt) {
        return "{"
                + "\"model\":\"" + escaparJson(model) + "\","
                + "\"messages\":["
                + "{"
                + "\"role\":\"system\","
                + "\"content\":\"Eres un asistente para una tienda arcade. Responde en espanol, de forma breve y util.\""
                + "},"
                + "{"
                + "\"role\":\"user\","
                + "\"content\":\"" + escaparJson(prompt) + "\""
                + "}"
                + "]"
                + "}";
    }

    private String extraerTextoGenerado(String json) {
        String marcador = "\"content\"";
        int posicion = json.indexOf(marcador);

        if (posicion == -1) {
            return "No se pudo extraer el texto generado de la respuesta.";
        }

        int inicioValor = json.indexOf(':', posicion);
        if (inicioValor == -1) {
            return "No se pudo extraer el texto generado de la respuesta.";
        }

        int inicioTexto = json.indexOf('"', inicioValor + 1);
        if (inicioTexto == -1) {
            return "No se pudo extraer el texto generado de la respuesta.";
        }

        String texto = leerCadenaJson(json, inicioTexto);
        if (texto == null) {
            return "No se pudo extraer el texto generado de la respuesta.";
        }

        return texto.trim();
    }

    private String extraerMensajeError(String json) {
        String mensaje = extraerCampoJson(json, "message");
        if (mensaje == null || mensaje.trim().isEmpty()) {
            return json;
        }
        return mensaje;
    }

    private String extraerCampoJson(String json, String campo) {
        String marcador = "\"" + campo + "\"";
        int posicion = json.indexOf(marcador);

        if (posicion == -1) {
            return null;
        }

        int inicioValor = json.indexOf(':', posicion);
        int inicioTexto = json.indexOf('"', inicioValor + 1);

        if (inicioValor == -1 || inicioTexto == -1) {
            return null;
        }

        return leerCadenaJson(json, inicioTexto);
    }

    private String leerCadenaJson(String json, int inicioTexto) {
        StringBuilder texto = new StringBuilder();

        for (int i = inicioTexto + 1; i < json.length(); i++) {
            char caracter = json.charAt(i);

            if (caracter == '"') {
                return texto.toString();
            }

            if (caracter == '\\' && i + 1 < json.length()) {
                i++;
                char escape = json.charAt(i);

                if (escape == 'u' && i + 4 < json.length()) {
                    String codigoHex = json.substring(i + 1, i + 5);
                    try {
                        texto.append((char) Integer.parseInt(codigoHex, 16));
                        i += 4;
                    } catch (NumberFormatException e) {
                        texto.append("\\u").append(codigoHex);
                        i += 4;
                    }
                } else {
                    texto.append(convertirEscape(escape));
                }
            } else {
                texto.append(caracter);
            }
        }

        return null;
    }

    private char convertirEscape(char caracter) {
        switch (caracter) {
            case 'n':
                return '\n';
            case 'r':
                return '\r';
            case 't':
                return '\t';
            case '"':
                return '"';
            case '\\':
                return '\\';
            default:
                return caracter;
        }
    }

    private String escaparJson(String texto) {
        return texto
                .replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r")
                .replace("\t", "\\t");
    }

    private String obtenerVariableEntorno(String nombre, String valorPorDefecto) {
        String valor = System.getenv(nombre);
        if (valor == null || valor.trim().isEmpty()) {
            return valorPorDefecto;
        }
        return valor;
    }
}
