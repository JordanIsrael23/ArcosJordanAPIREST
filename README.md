# Funcionamiento de la App Móvil consumiendo el API REST
## BASE DE DATOS 
Para realizar esta actividad se utilizo una base de datos de Ventas y detalles, junto con las tablas de productos y clientes, tal y como se observa en la sigueinte imagen. 

<img width="1524" height="800" alt="image" src="https://github.com/user-attachments/assets/ff70aad8-aab1-454e-9b69-c4d7c8b647f9" />

## API REST
Para la elaboración de la API se utilizo express y el modelo API REST, la cual fue desarrollada con NODE.JS en Visual Studio Code. Y su despliegue fue realizado en RENDER.

<img width="1919" height="1028" alt="image" src="https://github.com/user-attachments/assets/bef2cb89-36fb-400c-9437-37c8a9a2f3a7" />

Despliegue en RENDER.

<img width="1905" height="920" alt="image" src="https://github.com/user-attachments/assets/a152fee5-0dfc-411e-a881-225f1c3240a7" />

Ruta por defecto.

<img width="840" height="294" alt="image" src="https://github.com/user-attachments/assets/5c5c36a8-46a6-44ee-9a73-fcab86835de9" />

Enlace de la API: https://api-ventas-rest.onrender.com

## FUNCIONAMIENTO DE LA APP MÓVIL
### Pantalla Principal 

<img width="444" height="812" alt="image" src="https://github.com/user-attachments/assets/3cc7a000-34e0-44be-9320-2d94c7f4c057" />

### Gestión de Clientes 

<img width="416" height="823" alt="image" src="https://github.com/user-attachments/assets/13c1e272-a241-4f44-96a7-0b2103466e75" />

### CRUD DE CLIENTES
#### CREATE CLIENTES 

<img width="415" height="824" alt="image" src="https://github.com/user-attachments/assets/b8a23ddd-90ed-4e5f-8c03-8066a7941e82" />

#### READ CLIENTES

<img width="415" height="809" alt="image" src="https://github.com/user-attachments/assets/5085fac3-a23f-4fec-91ea-83b71f9f8d89" />

#### UPDATE CLIENTES 

<img width="477" height="369" alt="image" src="https://github.com/user-attachments/assets/882b9a51-00dc-4238-aca5-60285b65b3e6" />
<br>
<img width="430" height="837" alt="image" src="https://github.com/user-attachments/assets/775e1ebf-7fd1-43d6-8801-0f918a7e6b54" />

Verificación de actualización: 

<img width="409" height="822" alt="image" src="https://github.com/user-attachments/assets/267ca94d-6b4f-40c5-9e1e-54c88dfa48eb" />


#### DELETE CLIENTES 

<img width="405" height="795" alt="image" src="https://github.com/user-attachments/assets/38a6c2f5-3e92-4109-9a4e-e49a1f97dfdd" />

Verificación de eliminación: 

<img width="423" height="818" alt="image" src="https://github.com/user-attachments/assets/b932ede3-fde7-4c50-b5b8-0d19b42ed917" />

### GESTIÓN DE PRODUCTOS

<img width="427" height="834" alt="image" src="https://github.com/user-attachments/assets/df71195d-8a33-47de-949f-5eaf5bd959c7" />

### CRUD DE PRODUCTOS
#### CREATE PORDUCTO 

<img width="384" height="799" alt="image" src="https://github.com/user-attachments/assets/fe229523-940a-4cba-ba1d-981399528a66" />

<img width="393" height="805" alt="image" src="https://github.com/user-attachments/assets/9cdacb37-f0fd-4785-beb0-518d42467cb9" />

#### READ PRODUCTO 
<img width="377" height="806" alt="image" src="https://github.com/user-attachments/assets/e844a88b-7ef6-47e2-a9b1-dfa2c392311f" />

#### UPDATE PRODUCTO 
<img width="372" height="351" alt="image" src="https://github.com/user-attachments/assets/59f1b734-4589-44aa-817f-15eb17dad066" />

<img width="414" height="811" alt="image" src="https://github.com/user-attachments/assets/acdd52fd-3d15-4606-b030-3b0ae92133da" />

Verificación de actualización
<img width="426" height="821" alt="image" src="https://github.com/user-attachments/assets/6f7657d6-f4cb-4cb5-abcc-3a121074ddc3" />

#### DELETE PRODUCTO
<img width="405" height="822" alt="image" src="https://github.com/user-attachments/assets/df618776-97d2-403d-b4bb-a803378c86ef" />

Verificación de eliminación. 
<img width="398" height="790" alt="image" src="https://github.com/user-attachments/assets/d2312f50-5796-487c-928a-7f0793f5183b" />

### CRUD DETALLE-MAESTRO (VENTAS)
<img width="391" height="821" alt="image" src="https://github.com/user-attachments/assets/35c94c6c-34e6-41cd-a643-f40759606435" />

### CREATE VENTA 
<img width="404" height="830" alt="image" src="https://github.com/user-attachments/assets/76dc31e9-2302-4d21-8803-d73f31bb4e2c" />

Opción de ver carrito de venta.

<img width="423" height="825" alt="image" src="https://github.com/user-attachments/assets/c2313d98-788f-4436-801d-e0f3f3dcd005" />

<img width="428" height="826" alt="image" src="https://github.com/user-attachments/assets/df466527-0c67-439d-b3ce-a3f06b7af6dc" />

### READ VENTA

<img width="444" height="840" alt="image" src="https://github.com/user-attachments/assets/14d29dd6-1998-404b-9a43-9672f190364c" />

Ver los detalles de la venta

<img width="440" height="851" alt="image" src="https://github.com/user-attachments/assets/8b76226b-5c28-4e64-b2f9-571595fd8fa8" />

# RESTRICCIONES
### UPDATE & DELETE MAESTRO - DETALLE 
Cabe indicar que en el caso de normalidad, en una venta realizada no esta abierta a una actualización ni eliminación. Por lo cual no fueron implementadas en esta actividad en esta APP móvil. 
