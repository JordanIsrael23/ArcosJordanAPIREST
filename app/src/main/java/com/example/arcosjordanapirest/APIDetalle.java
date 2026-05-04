package com.example.arcosjordanapirest;

import com.google.gson.Gson;

import okhttp3.*;

public class APIDetalle {
    private static final String BASE_URL = "https://api-ventas-rest.onrender.com";
    private static final OkHttpClient client = new OkHttpClient();
    private static final Gson gson = new Gson();
    private static final MediaType JSON = MediaType.parse("application/json");

    public static Venta getDetallesVenta(int idVenta) throws Exception {
        final Venta[] resultado = {null};
        Thread t = new Thread(() -> {
            try {
                Request consulta = new Request.Builder()
                        .url(BASE_URL + "/ventas/" + idVenta)
                        .build();
                try (Response respuesta = client.newCall(consulta).execute()) {
                    if (respuesta.isSuccessful()) {
                        String json = respuesta.body().string();
                        resultado[0] = gson.fromJson(json, Venta.class);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        t.start();
        t.join();
        return resultado[0];
    }
}
