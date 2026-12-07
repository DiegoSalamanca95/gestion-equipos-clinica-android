package com.example.gestionequiposclinica;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.gestionequiposclinica.model.Equipo;

import java.util.ArrayList;

/**
 * Administra el almacenamiento local de equipos mediante SQLite.
 * La primera apertura inserta registros de demostración; después los datos
 * permanecen guardados en el dispositivo hasta que se borre la aplicación.
 */
public class EquipoDatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "gestion_equipos.db";
    private static final int DATABASE_VERSION = 1;

    private static final String TABLE_EQUIPO = "equipo";
    private static final String COL_ID = "id";
    private static final String COL_NOMBRE = "nombre";
    private static final String COL_PLACA = "placa";
    private static final String COL_SERIAL = "serial";
    private static final String COL_AREA = "area";
    private static final String COL_ESTADO = "estado";

    public EquipoDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Define la estructura local para los datos de los equipos.
        String crearTabla = "CREATE TABLE " + TABLE_EQUIPO + " ("
                + COL_ID + " INTEGER PRIMARY KEY, "
                + COL_NOMBRE + " TEXT NOT NULL, "
                + COL_PLACA + " TEXT NOT NULL UNIQUE, "
                + COL_SERIAL + " TEXT NOT NULL, "
                + COL_AREA + " TEXT NOT NULL, "
                + COL_ESTADO + " TEXT NOT NULL)";
        db.execSQL(crearTabla);

        // Carga datos ficticios únicamente al crear la base por primera vez.
        insertarEquipo(db, new Equipo(1, "Computador de escritorio", "EQ-001",
                "SN-001", "Administración", "Disponible"));
        insertarEquipo(db, new Equipo(2, "Impresora", "EQ-002",
                "SN-002", "Recepción", "En mantenimiento"));
        insertarEquipo(db, new Equipo(3, "Portátil", "EQ-003",
                "SN-003", "Consulta externa", "Disponible"));
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // En una versión futura, agregar aquí migraciones sin perder datos.
    }

    private void insertarEquipo(SQLiteDatabase db, Equipo equipo) {
        ContentValues valores = new ContentValues();
        valores.put(COL_ID, equipo.getId());
        valores.put(COL_NOMBRE, equipo.getNombre());
        valores.put(COL_PLACA, equipo.getPlaca());
        valores.put(COL_SERIAL, equipo.getSerial());
        valores.put(COL_AREA, equipo.getArea());
        valores.put(COL_ESTADO, equipo.getEstado());
        db.insertOrThrow(TABLE_EQUIPO, null, valores);
    }

    /** Recupera todos los equipos ordenados por su identificador. */
    public ArrayList<Equipo> consultarEquipos() {
        ArrayList<Equipo> equipos = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();

        try (Cursor cursor = db.query(TABLE_EQUIPO, null, null, null,
                null, null, COL_ID + " ASC")) {
            while (cursor.moveToNext()) {
                equipos.add(new Equipo(
                        cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_NOMBRE)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_PLACA)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_SERIAL)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_AREA)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_ESTADO))
                ));
            }
        }
        return equipos;
    }
}
