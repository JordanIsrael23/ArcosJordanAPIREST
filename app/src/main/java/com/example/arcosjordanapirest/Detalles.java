package com.example.arcosjordanapirest;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class Detalles extends AppCompatActivity {

    Button btnVolver5;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detalles);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // id de la venta recibido
        int idVenta = getIntent().getIntExtra("idVenta",0);
        // botones
        btnVolver5 = findViewById(R.id.btnVolver5);
        TextView txtInfoVenta = findViewById(R.id.txtInfoVenta); // Un TextView para mostrar el ID/Fecha
        ListView lvDetalles = findViewById(R.id.lvDetalles);     // El ListView para los productos

        // 4. Lógica de carga de datos (Llamada a la API)
        cargarDatosVenta(idVenta, txtInfoVenta, lvDetalles);
    }

    public void btnVolver_Onclick(View v){
        Intent intento = new Intent(this, Ventas.class);
        startActivity(intento);
    }

    private void cargarDatosVenta(int id, TextView cabecera, ListView lista) {
        try {
            Venta venta = APIDetalle.getDetallesVenta(id);
            if (venta != null) {
                cabecera.setText("Venta:" + venta.id + "\nCliente: " + venta.cedula_cliente);

                // Preparar los strings para la lista
                List<String> items = new ArrayList<>();
                for (Detalle d : venta.detalles) {
                    items.add(d.nombre + " \nCantidad: " + d.cantidad);
                }

                // Adaptador para el ListView
                ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                        android.R.layout.simple_list_item_1, items);
                lista.setAdapter(adapter);
            }
        } catch (Exception e) {
            Toast.makeText(this, "Error al cargar: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }


}