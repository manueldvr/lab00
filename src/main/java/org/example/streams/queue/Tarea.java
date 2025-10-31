package org.example.streams.queue;


class Tarea {

    String descripcion;

    int prioridad; // 1 = alta, 5 = baja


    public Tarea(String descripcion, int prioridad) {
        if (prioridad < 1 || prioridad > 5) {
            throw new IllegalArgumentException("Prioridad debe estar entre 1 y 5");
        }
        this.descripcion = descripcion;
        this.prioridad = prioridad;
    }


    public String getDescripcion() {
        return descripcion;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    public int getPrioridad() {
        return prioridad;
    }
    public void setPrioridad(int prioridad) {
        this.prioridad = prioridad;
    }

    @Override
    public String toString() {
        return String.format("Tarea{'%s', pri=%d}", descripcion, prioridad);
    }
}