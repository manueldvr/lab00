package org.example.streams.queue;

@SuppressWarnings("ALL")
public interface GestorTareas {

    void agregarTarea(Tarea tarea);

    Tarea siguienteTarea(); // devuelve y elimina la de mayor prioridad

    boolean hayTareasPendientes();
}
