package com.example.gestionequiposclinica;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

import com.example.gestionequiposclinica.model.Equipo;

/**
 * Muestra los equipos almacenados localmente y abre el detalle seleccionado.
 */
public class ListaEquiposActivity extends AppCompatActivity {

    private EquipoDatabaseHelper baseDatos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_equipos);

        ListView listaEquipos = findViewById(R.id.listViewEquipos);
        baseDatos = new EquipoDatabaseHelper(this);

        // Se consultan los registros persistentes en SQLite.
        ArrayList<Equipo> equipos = baseDatos.consultarEquipos();
        ArrayList<String> datosEquipos = new ArrayList<>();

        // Se prepara el texto de cada equipo para mostrarlo en el listado.
        for (Equipo equipo : equipos) {
            String datos = equipo.getNombre()
                    + "\nPlaca: " + equipo.getPlaca()
                    + "\nSerial: " + equipo.getSerial()
                    + "\nÁrea: " + equipo.getArea()
                    + "\nEstado: " + equipo.getEstado();

            datosEquipos.add(datos);
        }

        ArrayAdapter<String> adaptador = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                datosEquipos
        );

        listaEquipos.setAdapter(adaptador);

        // La posición de la fila identifica el equipo seleccionado.
        listaEquipos.setOnItemClickListener((parent, view, position, id) -> {
            if (position < 0 || position >= equipos.size()) {
                Toast.makeText(
                        this,
                        "No se pudo identificar el equipo.",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            Equipo seleccionado = equipos.get(position);

            Intent intent = new Intent(this, DetalleEquipoActivity.class);
            intent.putExtra("nombre", seleccionado.getNombre());
            intent.putExtra("placa", seleccionado.getPlaca());
            intent.putExtra("serial", seleccionado.getSerial());
            intent.putExtra("argit commit -m \"Primera versión del proyecto Android\"ea", seleccionado.getArea());
            intent.putExtra("estado", seleccionado.getEstado());

            startActivity(intent);
        });
    }

    @Override
    protected void onDestroy() {
        // Se cierra el helper al finalizar el ciclo de vida de la pantalla.
        if (baseDatos != null) {
            baseDatos.close();
        }

        super.onDestroy();
    }
}