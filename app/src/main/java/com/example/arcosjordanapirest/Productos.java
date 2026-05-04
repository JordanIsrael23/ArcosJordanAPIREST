package com.example.arcosjordanapirest;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Productos extends AppCompatActivity {

    Button btnVolver3, btnLeerP, btnGuardarP, btnActulizarP, btnEliminarP;
    EditText txtID, txtNombreProducto, txtPrecio;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_productos);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ///  BOTONES////
        btnVolver3 = findViewById(R.id.btnVolver3);
        btnLeerP=findViewById(R.id.btnLeerP);
        btnGuardarP=findViewById(R.id.btnGuardarP);
        btnActulizarP=findViewById(R.id.btnActualizarP);
        btnEliminarP=findViewById(R.id.btnEliminarP);

        /// / Inputs
        txtID=findViewById(R.id.txtID);
        txtNombreProducto=findViewById(R.id.txtNombreProducto);
        txtPrecio=findViewById(R.id.txtPrecio);
    }

    public void btnVolver3_onClick(View v){
        Intent intento = new Intent(this, MainActivity.class);
        startActivity(intento);
    }

    public void btnLeer_onClick(View v){
        try {
            String idV = txtID.getText().toString();
            if(idV.isEmpty()){
                Toast.makeText(this,"INGRESA UN ID",Toast.LENGTH_SHORT).show();
                txtID.requestFocus();
                return;
            }
            int id = Integer.parseInt(txtID.getText().toString());
            Producto producto = APIProduct.getProducto(id);
            if(producto != null){
                txtNombreProducto.setText(producto.nombre);
                txtPrecio.setText(String.valueOf(producto.precio));
                Toast.makeText(this,"DATOS RECUPERADOS",Toast.LENGTH_SHORT).show();
            }else{
                Toast.makeText(this,"EL PRODUCTO NO EXISTE",Toast.LENGTH_SHORT).show();
                txtID.setText("");
                txtNombreProducto.setText("");
                txtPrecio.setText("");
            }
        } catch (Exception e) {
            Toast.makeText(this,e.getMessage(),Toast.LENGTH_SHORT).show();
        }
    }

    public void btnCrearProducot_onClick(View v){
        Producto producto = new Producto();
        producto.nombre=txtNombreProducto.getText().toString();
        producto.precio= Double.parseDouble(txtPrecio.getText().toString());
        try {
            Producto nuevo = APIProduct.createProducto(producto);
            if(nuevo != null){
                Toast.makeText(this,"PRODUCTO CREADO",Toast.LENGTH_LONG).show();
                txtID.setText("");
                txtNombreProducto.setText("");
                txtPrecio.setText("");
            }else{
                Toast.makeText(this,"NO SE PUDO CREAR EL PRODUCTO",Toast.LENGTH_LONG).show();
                txtID.setText("");
                txtNombreProducto.setText("");
                txtPrecio.setText("");
            }

        } catch (Exception e) {
            Log.e("Error: ",e.getMessage());
            Toast.makeText(this,"Error:"+e.getMessage(),Toast.LENGTH_LONG).show();
        }
    }

    public void btnActualizar_onCLick(View v){
        try {
            Producto producto = new Producto();
            producto.id = Integer.parseInt(txtID.getText().toString());
            producto.nombre = txtNombreProducto.getText().toString();
            producto.precio= Double.parseDouble(txtPrecio.getText().toString());
            Producto actualizado = APIProduct.updateProducto(producto.id,producto);
            if(actualizado.id==producto.id){
                Toast.makeText(this,"PRODUCTO ACTUALIZADO",Toast.LENGTH_LONG).show();
                txtPrecio.setText("");
                txtNombreProducto.setText("");
            }else{
                Toast.makeText(this,"PRODUCTO NO EXISTE",Toast.LENGTH_LONG).show();
                txtID.setText("");
                txtNombreProducto.setText("");
                txtPrecio.setText("");
            }
        } catch (Exception e) {
            Toast.makeText(this,"Error:"+e.getMessage(),Toast.LENGTH_SHORT).show();
        }
    }

    public void btnEliminarProducto_onclick(View v){
        try {
            int id = Integer.parseInt(txtID.getText().toString());
            String eliminar = APIProduct.EliminarProducto(id);
            if(eliminar.equals("ok")){
                Toast.makeText(this,"PRODUCTO ELIMINADO",Toast.LENGTH_LONG).show();
                txtID.setText("");
                txtNombreProducto.setText("");
                txtPrecio.setText("");
            }else{
                Toast.makeText(this, eliminar, Toast.LENGTH_LONG).show();
            }

        } catch (Exception e) {
            Toast.makeText(this,e.getMessage(),Toast.LENGTH_LONG).show();
        }
    }
}