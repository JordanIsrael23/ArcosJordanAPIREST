package com.example.arcosjordanapirest;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class detallesVenta extends AppCompatActivity {

    Button btnVolver4, btnCancelar, btnVerCarrito;
    Spinner spClientes, spProductos;
    List<Cliente> listaClientesGlobal;

    List<Carrito> carrito = new ArrayList<>();
    List<Producto> listaProductosGlobal;
    Producto productoSeleccionado;
    EditText txtCantidad;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detalles_venta);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Botonesd
        btnVolver4 = findViewById(R.id.btnVolver4);
        btnCancelar = findViewById(R.id.btnCancelar);
        spClientes = findViewById(R.id.spClientes);
        spProductos = findViewById(R.id.spProductos);
        txtCantidad = findViewById(R.id.txtCantidad);
        btnVerCarrito  = findViewById(R.id.btnVerCarrito);

        cargarSpinnerClientes();
        cargarSpinnerProductos();

        spClientes.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                // Si la posición es 0 (suponiendo que el primero es "Seleccione...") no bloqueamos
                // Pero si selecciona un cliente real (posición > 0):
                if (position > 0) {
                    spClientes.setEnabled(false); // BLOQUEA el Spinner
                    Toast.makeText(detallesVenta.this, "Cliente fijado para la venta", Toast.LENGTH_SHORT).show();
                }
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    public void btnVolver_onClick(View v){
        Intent intento = new Intent(this, Ventas.class);
        startActivity(intento);
    }

    // Dentro de tu Activity detallesVenta
    private void cargarSpinnerClientes() {
        // Ejecutamos en un hilo secundario para no bloquear la pantalla
        new Thread(() -> {
            try {
                List<Cliente> lista = APIDetallesVentas.getAllClientes();

                // Una vez tenemos los datos, volvemos al hilo de la interfaz para llenar el Spinner
                runOnUiThread(() -> {
                    if (lista != null && !lista.isEmpty()) {
                        List<String> cedulas = new ArrayList<>();
                        cedulas.add("Seleccione el Cliente...");
                        for (Cliente c : lista) {
                            cedulas.add(c.cedula);
                        }
                        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                                android.R.layout.simple_spinner_item, cedulas);
                        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                        spClientes.setAdapter(adapter);
                    } else {
                        Toast.makeText(this, "No se pudieron cargar clientes", Toast.LENGTH_SHORT).show();
                    }
                });
            } catch (Exception e) {
                runOnUiThread(() -> Toast.makeText(this, "Error de red", Toast.LENGTH_SHORT).show());
            }
        }).start();
    }

    public void btnCancelar_onClick(View v) {
        spClientes.setEnabled(true);
        spClientes.setSelection(0); // Regresa a la opción "Seleccione..."
    }

    private void cargarSpinnerProductos() {
        new Thread(() -> {
            try {
                listaProductosGlobal = APIProduct.getAllProductos();
                runOnUiThread(() -> {
                    List<String> nombres = new ArrayList<>();
                    for (Producto p : listaProductosGlobal) {
                        nombres.add(p.nombre);
                    }
                    ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                            android.R.layout.simple_spinner_item, nombres);
                    spProductos.setAdapter(adapter);
                });
            } catch (Exception e) { e.printStackTrace(); }
        }).start();
    }

    public void btnAgregarProducto_onClick(View v) {
        String cantStr = txtCantidad.getText().toString();

        if (cantStr.isEmpty()) {
            Toast.makeText(this, "Ingresa una cantidad", Toast.LENGTH_SHORT).show();
            return;
        }

        int cantidad = Integer.parseInt(cantStr);
        // Obtenemos el objeto Producto completo según la posición del Spinner
        int posicion = spProductos.getSelectedItemPosition();
        Producto p = listaProductosGlobal.get(posicion);

        // Creamos el item y lo añadimos a nuestra lista temporal (CARRITO)
        Carrito item = new Carrito(p.id, p.nombre, cantidad);
        carrito.add(item);

        Toast.makeText(this, p.nombre + " agregado al carrito", Toast.LENGTH_SHORT).show();
        txtCantidad.setText(""); // Limpiamos para el siguiente
    }

    public void btnVerCarrito_onClick(View v) {
        if (carrito.isEmpty()) {
            Toast.makeText(this, "El carrito está vacío", Toast.LENGTH_SHORT).show();
            return;
        }

        StringBuilder sb = new StringBuilder();
        for (Carrito item : carrito) {
            sb.append("- ").append(item.nombre).append(" x").append(item.cantidad).append("\n");
        }

        new AlertDialog.Builder(this)
                .setTitle("Productos en esta Venta")
                .setMessage(sb.toString())
                .setPositiveButton("Cerrar", null)
                .show();
    }

    public void btnRegistrarVenta_onClick(View v) {
        // 1. Validar que haya productos
        if (carrito.isEmpty()) {
            Toast.makeText(this, "Agrega al menos un producto", Toast.LENGTH_SHORT).show();
            return;
        }

        // 2. Obtener la cédula seleccionada del Spinner
        // Si el cliente está bloqueado, el valor sigue ahí
        String cedulaSeleccionada = spClientes.getSelectedItem().toString();

        if (cedulaSeleccionada.equals("Seleccione el Cliente...")) {
            Toast.makeText(this, "Debes seleccionar un cliente", Toast.LENGTH_SHORT).show();
            return;
        }

        // 3. Crear el objeto de envío
        VentaRequest nuevaVenta = new VentaRequest(cedulaSeleccionada, carrito);

        // 4. Enviar a la API
        try {
            boolean ok = APIDetallesVentas.registrarVentaCompleta(nuevaVenta);

            if (ok) {
                Toast.makeText(this, "VENTA REGISTRADA CON ÉXITO", Toast.LENGTH_LONG).show();
                // 5. Limpiar todo para una nueva venta
                carrito.clear();
                spClientes.setEnabled(true);
                spClientes.setSelection(0);
                txtCantidad.setText("");
            } else {
                Toast.makeText(this, "Error al registrar en el servidor", Toast.LENGTH_LONG).show();
            }
        } catch (Exception e) {
            Toast.makeText(this, "Error crítico: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
}