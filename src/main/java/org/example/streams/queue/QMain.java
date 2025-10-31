package org.example.streams.queue;

public class QMain {

    static GestorTareas gestor;


    public static void main(String[] args) {
        gestor = new PQGestorTareas();
        gestor.agregarTarea(new Tarea("Urgente: Llamar cliente", 2));
        gestor.agregarTarea(new Tarea("Enviar reporte", 1));
        gestor.agregarTarea(new Tarea("Revisar PR", 2));
        gestor.agregarTarea(new Tarea("Actualizar", 5));
        System.out.println("Ejecutando tareas en orden de prioridad:\n");
        while (gestor.hayTareasPendientes()) {
            System.out.println("→ " + gestor.siguienteTarea());
        }
    }
}