package org.example.streams.queue;

import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

class PQGestorTareasTest {


    private PQGestorTareas gestor;


    @BeforeEach
    void setup(){
        gestor = new PQGestorTareas();
        gestor.agregarTarea(new Tarea("Urgente: Llamar cliente", 2));
        gestor.agregarTarea(new Tarea("Enviar reporte", 1));
        gestor.agregarTarea(new Tarea("Revisar PR", 2));
        gestor.agregarTarea(new Tarea("Actualizar", 5));
    }

    @org.junit.jupiter.api.Test
    void agregarTarea() {
    }

    @org.junit.jupiter.api.Test
    void siguienteTarea() {
    }

    @org.junit.jupiter.api.Test
    void hayTareasPendientes() {
    }


}