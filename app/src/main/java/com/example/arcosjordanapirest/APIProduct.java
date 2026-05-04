package com.example.arcosjordanapirest;

import android.util.Log;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

import okhttp3.*;
public class APIProduct {
    private static final String  BASE_URL="https://api-ventas-rest.onrender.com";
    private static  final OkHttpClient client = new OkHttpClient();
    private static final Gson gson = new Gson();
    private static  final MediaType JSON = MediaType.parse("application/json");

    public static Producto getProducto(int id) throws Exception{
        final Producto [] resultado = {null};
        Thread t = new Thread(()->{
            try {
                Request consulta = new Request.Builder()
                        .url(BASE_URL+"/productos/"+id)
                        .build();
                try (Response respuesta = client.newCall(consulta).execute()){
                    if(respuesta.isSuccessful() && respuesta.body()!=null){
                        String json = respuesta.body().string();
                        resultado[0]=gson.fromJson(json, Producto.class);
                    }else{
                        resultado[0]=null;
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

    public static List<Producto> getAllProductos() throws Exception {
        final List<Producto>[] lista = new List[]{new ArrayList<>()};
        Thread t = new Thread(() -> {
            try {
                Request consulta = new Request.Builder()
                        .url(BASE_URL + "/productos")
                        .build();
                try (Response respuesta = client.newCall(consulta).execute()) {
                    if (respuesta.isSuccessful() && respuesta.body() != null) {
                        String json = respuesta.body().string();

                        // Definimos el tipo de dato esperado: una Lista de Productos
                        Type tipoLista = new TypeToken<List<Producto>>(){}.getType();
                        lista[0] = gson.fromJson(json, tipoLista);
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

    public static Producto createProducto (Producto producto)throws Exception{
        final Producto[] result = {null};
        Thread t = new Thread(()->{
           try {
               Request consulta = new Request.Builder()
                       .url(BASE_URL+"/productos")
                       .post(RequestBody.create(gson.toJson(producto),JSON))
                       .build();
               Response respuesta = client.newCall(consulta).execute();
               ResponseBody body = respuesta.body();
               String json = body !=null ? body.string():"{}";
               result[0] = gson.fromJson(json, Producto.class);
           } catch (Exception e) {
               Log.e("ERROR_HILO", "Fallo en red: " + e.getMessage());
               e.printStackTrace();
           }
        });
        t.start();
        t.join();
        return result[0];
    }

    public static Producto updateProducto (int id, Producto producto) throws Exception{
        final Producto [] result = {null};
        Thread t = new Thread(()->{
           try {
               Request consulta = new Request.Builder()
                       .url(BASE_URL+"/productos/"+id)
                       .put(RequestBody.create(gson.toJson(producto),JSON))
                       .build();
               Response respuesta = client.newCall(consulta).execute();
               String json = respuesta.body()!=null ? respuesta.body().string():"{}";
               result[0] = gson.fromJson(json, Producto.class);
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
        return result[0];
    }

    public static String EliminarProducto (int id)throws Exception{
        final String[] result = {"Error"};
        Thread t = new Thread(()->{
            try {
                Request consulta = new Request.Builder()
                        .url(BASE_URL+"/productos/"+id)
                        .delete()
                        .build();
                try (Response respuesta = client.newCall(consulta).execute()) {
                    if (respuesta.isSuccessful()) {
                        result[0] = "ok";
                    }else{
                        String errorJson = respuesta.body().string();
                        result[0] = errorJson;
                    }
                }
            } catch (Exception e) {
                result[0] = "Error de conexión: " + e.getMessage();
            }
        });
        t.start();
        t.join();
        return  result[0];
    }


}
