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

public class Clientes extends AppCompatActivity {

    Button btnVolver, btnLeer, btnGuardar, btnActualizar, btnEliminar;
    EditText txtCedula, txtNombre, txtApellido;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_clientes);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ///  Botones
        btnVolver = findViewById(R.id.btnVolver);
        btnLeer = findViewById(R.id.btnLeer);
        btnGuardar = findViewById(R.id.btnGuardar);
        btnActualizar = findViewById(R.id.btnActualizar);
        btnEliminar=findViewById(R.id.btnEliminar);

        /// Texto Inputs
        txtCedula = findViewById(R.id.txtCedula);
        txtNombre = findViewById(R.id.txtNombre);
        txtApellido = findViewById(R.id.txtApellido);
    }

    public void btnVolver_onClick(View v){
        Intent intento = new Intent(this, MainActivity.class);
        startActivity(intento);
    }

    public void btnLeer_onClick(View v){
        try {
            String cedula = txtCedula.getText().toString().trim();
            if(cedula.isEmpty()){
                Toast.makeText(this,"INGRESA UNA CEDULA",Toast.LENGTH_SHORT).show();
            }
            Cliente cliente = APIClient.getCliente(cedula);
            if(cliente != null && cliente.cedula!=null){
                txtNombre.setText(cliente.nombre);
                txtApellido.setText(cliente.apellido);
                Toast.makeText(this,"DATOS RECUPERADOS",Toast.LENGTH_SHORT).show();
            }else{
                Toast.makeText(this,"NO EXISTE EL CLIENTE",Toast.LENGTH_SHORT).show();
                txtCedula.setText("");
                txtNombre.setText("");
                txtApellido.setText("");
            }
        } catch (Exception e) {
            Toast.makeText(this,e.getMessage(),Toast.LENGTH_SHORT).show();
        }
    }

    public void btnCrearCliente_onClick(View v){
        Cliente cliente = new Cliente();
        cliente.cedula=txtCedula.getText().toString();
        cliente.nombre=txtNombre.getText().toString();
        cliente.apellido=txtApellido.getText().toString();
        try {
            Cliente nuevo = APIClient.createCliente(cliente);
            if(nuevo!=null){
                Toast.makeText(this,"CLIENTE CREADO",Toast.LENGTH_SHORT).show();
                txtApellido.setText("");
                txtApellido.setText("");
            }else{
                Toast.makeText(this,"NO SE PUEDE GUARDAR AL CLIENTE",Toast.LENGTH_SHORT).show();
                txtCedula.setText("");
                txtNombre.setText("");
                txtApellido.setText("");
            }
        } catch (Exception e) {
            Toast.makeText(this,"Error"+e.getMessage(),Toast.LENGTH_SHORT).show();
        }
    }

    public void btnActualizar_onClick(View v){
        try {
            Cliente cliente = new Cliente();
            cliente.cedula=txtCedula.getText().toString();
            cliente.nombre=txtNombre.getText().toString();
            cliente.apellido=txtApellido.getText().toString();
            Cliente actualziado = APIClient.updateCliente(cliente.cedula, cliente);
            if(actualziado.cedula.equals(cliente.cedula)){
                Toast.makeText(this,"DATOS ACTUALIZADOS",Toast.LENGTH_LONG).show();
                txtNombre.setText("");
                txtApellido.setText("");
            }else{
                Toast.makeText(this,"NO SE PUDO ACTUALIZA",Toast.LENGTH_LONG).show();
                txtCedula.setText("");
                txtNombre.setText("");
                txtApellido.setText("");
            }
        } catch (Exception e) {
            Toast.makeText(this,"Error:"+e.getMessage(),Toast.LENGTH_LONG).show();
        }
    }

    public void EliminarCliente (View v){
        try {
            String cedula = txtCedula.getText().toString();
            APIClient.EliminarCLiente(cedula);
            txtCedula.setText("");
            txtNombre.setText("");
            txtApellido.setText("");
            Toast.makeText(this,"CLIENTE ELIMINADO",Toast.LENGTH_LONG).show();
        } catch (Exception e) {
            Toast.makeText(this,"ERROR:"+e.getMessage(),Toast.LENGTH_LONG).show();
        }
    }

}