package com.example.arcosjordanapirest;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button btnClientes, btnVentas, btnProdcutos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        btnClientes = findViewById(R.id.btnClientes);
        btnProdcutos=findViewById(R.id.btnProductos);
        btnVentas=findViewById(R.id.btnVentas);

    }


    public void cmdClientes_onClick(View v){
        Intent intent = new Intent(this, Clientes.class);
        startActivity(intent);
    }

    public void cmdProductos_onClick(View v){
        Intent intento = new Intent(this, Productos.class);
        startActivity(intento);
    }

    public void btnVentas_onCLick(View v){
        Intent intento = new Intent(this, Ventas.class);
        startActivity(intento);
    }

}