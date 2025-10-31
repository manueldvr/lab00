package org.example.streams.queue;

import java.util.PriorityQueue;

public class PQGestorTareas implements GestorTareas{

    /**
     * ordena por orden natural o Comparator.   */
    PriorityQueue<Tarea> queue;

    /**  Comparator: menor número = mayor prioridad   */
    public PQGestorTareas() {
        this.queue = new PriorityQueue<>(
                (a, b) -> Integer.compare(a.getPrioridad(), b.getPrioridad())
        );
    }


    @Override
    public void agregarTarea(Tarea tarea) {
        if (tarea != null)
            this.queue.offer(tarea);
    }

    /** Devuelve y elimina la de mayor prioridad */
    @Override
    public Tarea siguienteTarea(){
        return this.queue.poll();
    }

    @Override
    public boolean hayTareasPendientes() {
        return !this.queue.isEmpty();
    }
}