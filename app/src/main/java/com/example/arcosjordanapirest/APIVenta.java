package com.example.arcosjordanapirest;

import android.widget.Toast;

import com.google.gson.Gson;

import okhttp3.*;
public class APIVenta {
    private static final String BASE_URL="https://api-ventas-rest.onrender.com";
    private static final OkHttpClient client = new OkHttpClient();
    private static final Gson gson = new Gson();
    private static final MediaType JSON = MediaType.parse("aplication/json");


    public static Venta getVenta_onClick(int id) throws Exception{
        final Venta[] resultado = {null};
        Thread t = new Thread(()->{
           try {
               Request consulta = new Request.Builder()
                       .url(BASE_URL+"/ventas/"+id)
                       .build();
               try(Response respuesta = client.newCall(consulta).execute()) {
                   if(respuesta.isSuccessful() && respuesta.body()!=null){
                       String json = respuesta.body().string();
                       resultado[0] = gson.fromJson(json, Venta.class);
                   }else{
                       resultado[0] = null;
                   }
               }
           } catch (Exception e) {
               e.printStackTrace();
               resultado[0]=null;
           }
        });
        t.start();
        t.join();
        return resultado[0];
    }

}
