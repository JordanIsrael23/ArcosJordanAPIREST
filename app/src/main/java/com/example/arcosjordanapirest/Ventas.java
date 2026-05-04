package com.example.arcosjordanapirest;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.SimpleDateFormat;

public class Ventas extends AppCompatActivity {

    Button btnVolver2, btnLeerVenta, btnCrear, btnDetalles;

    EditText txtIDV, txtFecha, txtCedulaCliente;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_ventas);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnVolver2 = findViewById(R.id.btnVolver2);
        btnLeerVenta = findViewById(R.id.btnLeerVenta);
        btnCrear = findViewById(R.id.btnCrear);
        btnDetalles = findViewById(R.id.btnDetalles);

        // Inputs

        txtIDV = findViewById(R.id.txtIDV);
        txtFecha = findViewById(R.id.txtFecha);
        txtCedulaCliente = findViewById(R.id.txtCedulaCliente);
    }

    public void btnVolver_onCLick(View v){
        Intent intento = new Intent(this, MainActivity.class);
        startActivity(intento);
    }

    public void btnCrear_onClick(View v){
        Intent intento = new Intent(this, detallesVenta.class);
        startActivity(intento);
    }

    public void btnDetalles_onClick(View v){
        int idVenta = Integer.parseInt(txtIDV.getText().toString());
        Intent intento = new Intent(this, Detalles.class);
        intento.putExtra("idVenta",idVenta);
        startActivity(intento);
    }

    public void btnLeerVenta_onClick(View v){
        try {
            String idVenta = txtIDV.getText().toString();
            if(idVenta.isEmpty()){
                Toast.makeText(this,"INGRESA UN ID DE VENTA",Toast.LENGTH_SHORT).show();
                txtIDV.requestFocus();
                return;
            }
            int id = Integer.parseInt(txtIDV.getText().toString()) ;
            Venta venta = APIVenta.getVenta_onClick(id);
            if(venta != null){
                SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
                String fecha = formato.format(venta.fecha);
                txtFecha.setText(fecha);
                txtCedulaCliente.setText(venta.cedula_cliente);
                Toast.makeText(this,"DATOS RECUPERADOS",Toast.LENGTH_SHORT).show();
            }else{
                Toast.makeText(this,"VENTA NO EXISTE",Toast.LENGTH_SHORT).show();
                txtIDV.setText("");
                txtFecha.setText("");
                txtCedulaCliente.setText("");
            }
        } catch (Exception e) {
            Toast.makeText(this,e.getMessage(),Toast.LENGTH_SHORT).show();
        }
    }
}