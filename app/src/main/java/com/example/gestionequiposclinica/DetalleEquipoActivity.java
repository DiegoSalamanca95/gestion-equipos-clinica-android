package com.example.gestionequiposclinica;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DetalleEquipoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle_equipo);

        TextView textoDetalle = findViewById(R.id.textoDetalle);

        String nombre = getIntent().getStringExtra("nombre");
        String placa = getIntent().getStringExtra("placa");
        String serial = getIntent().getStringExtra("serial");
        String area = getIntent().getStringExtra("area");
        String estado = getIntent().getStringExtra("estado");

        String detalle = "Nombre: " + nombre
                + "\n\nPlaca: " + placa
                + "\n\nSerial: " + serial
                + "\n\nÁrea: " + area
                + "\n\nEstado: " + estado;

        textoDetalle.setText(detalle);
    }
}