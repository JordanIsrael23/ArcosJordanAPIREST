package com.example.arcosjordanapirest;

import android.util.Log;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.util.ArrayList;
import java.util.List;

import okhttp3.*;

public class APIDetallesVentas {
    private static final String BASE_URl="https://api-ventas-rest.onrender.com";
    private static final OkHttpClient client = new OkHttpClient.Builder()
            .connectTimeout(30, java.util.concurrent.TimeUnit.SECONDS) // Espera 30s para conectar
            .readTimeout(30, java.util.concurrent.TimeUnit.SECONDS)    // Espera 30s para leer datos
            .build();
    private static final Gson gson = new Gson();
    private static final MediaType JSON = MediaType.parse("application/json");


    public static List<Cliente> getAllClientes() throws Exception {
        final List<Cliente>[] lista = new List[]{new ArrayList<>()};
        Thread t = new Thread(() -> {
            try {
                Request request = new Request.Builder()
                        .url(BASE_URl + "/clientes")
                        .build();
                try (Response response = client.newCall(request).execute()) {
                    if (response.isSuccessful()) {
                        String json = response.body().string();
                        // Usamos TypeToken para convertir el JSON Array en una List<Cliente>
                        lista[0] = gson.fromJson(json, new TypeToken<List<Cliente>>(){}.getType());
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        t.start();
        t.join();
        return lista[0];
    }
    public static boolean registrarVentaCompleta(VentaRequest request) throws Exception {
        final boolean[] exito = {false};
        Thread t = new Thread(() -> {
            try {
                // Convertimos el objeto a JSON
                String jsonBody = gson.toJson(request);

                Request consulta = new Request.Builder()
                        .url(BASE_URl + "/ventas") // Asegúrate que sea tu ruta POST
                        .post(RequestBody.create(jsonBody, JSON))
                        .build();

                try (Response respuesta = client.newCall(consulta).execute()) {
                    if (respuesta.isSuccessful()) {
                        exito[0] = true;
                    } else {
                        Log.e("API_ERROR", "Error: " + respuesta.body().string());
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        t.start();
        t.join();
        return exito[0];
    }
}
