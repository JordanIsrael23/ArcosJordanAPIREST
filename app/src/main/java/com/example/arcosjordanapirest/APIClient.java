package com.example.arcosjordanapirest;

import androidx.annotation.NonNull;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.util.List;

import okhttp3.*;
public class APIClient {
    private static final String BASE_URL = "https://api-ventas-rest.onrender.com";
    private static final OkHttpClient client = new OkHttpClient();
    private static final Gson gson = new Gson();
    private static final MediaType JSON = MediaType.parse("application/json");

    //_--------- CLIENTES ---------///
    public static Cliente getCliente(String cedula) throws Exception{
        final Cliente[] resultado = {null};
        Thread t = new Thread(()->{
           try {
               Request consulta = new Request.Builder()
                       .url(BASE_URL+"/clientes/"+cedula)
                       .build();
               try (Response respuesta = client.newCall(consulta).execute()){
                    if(respuesta.isSuccessful() && respuesta.body()!= null){
                        String json = respuesta.body().string();
                        resultado [0]= gson.fromJson(json, Cliente.class);
                    }else{
                        resultado[0]=null;
                    }
               }
           } catch (Exception e) {
               e.printStackTrace();
               resultado[0] = null;
           }
        });
        t.start();
        t.join();
        return  resultado[0];
    }
    public static Cliente createCliente(Cliente cliente) throws  Exception{
        final Cliente[] result = {null};
        Thread t = new Thread(()->{
           try {
                Request consulta = new Request.Builder()
                        .url(BASE_URL+"/clientes")
                        .post(RequestBody.create(gson.toJson(cliente),JSON))
                        .build();
                Response respuesta = client.newCall(consulta).execute();
                ResponseBody body = respuesta.body();
                String json = body != null ? body.string() : "{}";
                result[0] =gson.fromJson(json, Cliente.class);
           } catch (Exception e) {
               e.printStackTrace();
           }
        });
        t.start();
        try{t.join();}catch (Exception e){e.printStackTrace();}
        return result[0];
    }

    public static Cliente updateCliente(String cedula, Cliente cliente) throws Exception{
        final Cliente[] result = {null};
        Thread t = new Thread(()->{
            try {
                Request consulta = new Request.Builder()
                        .url(BASE_URL+"/clientes/"+cedula)
                        .put(RequestBody.create(gson.toJson(cliente),JSON))
                        .build();
                Response respuesta = client.newCall(consulta).execute();
                String json = respuesta.body()!=null?respuesta.body().string():"{}";
                result[0] =gson.fromJson(json,Cliente.class);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        t.start();
        try {
            t.join();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return result[0];
    }

    public static void EliminarCLiente(String cedula) throws Exception{
        Thread t = new Thread(()->{
           try {
               Request consulta = new Request.Builder()
                       .url(BASE_URL+"/clientes/"+cedula)
                       .delete()
                       .build();
               client.newCall(consulta).execute();
           } catch (Exception e) {
               e.printStackTrace();
           }
        });
        t.start();
        try {
            t.join();
        }catch (Exception e){
            e.printStackTrace();
        }
    }

}
