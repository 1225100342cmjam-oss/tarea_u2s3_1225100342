package utng.gtid2.cmjam.tarea03;

class Docente extends Empleado {
    private int materiasImpartidas;
    private double pagoMateria;


    public Docente(String nombre, int materiasImpartidas, double pagoMateria) {
        super(nombre, "Docencia");
        this.materiasImpartidas = materiasImpartidas;
        this.pagoMateria = pagoMateria;
    }
    public double bonoCatedra() {
        if (materiasImpartidas >= 3) {
            return 1500.0;
        }
        return 0.0;
    }
   
    @Override
    public double calcularSalario() {
        return (materiasImpartidas * pagoMateria) + bonoCatedra();
    }

    public void asignarMateria(String materia) {
        System.out.println("Materia '" + materia +
                "' asignada al docente " + nombre);
    }

    @Override
    public String toString() {
        return "Docente[" + nombre + ", " +  materiasImpartidas + " materias, $" + calcularSalario() + "]";
    }
}