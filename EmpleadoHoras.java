package utng.gtid2.cmjam.tarea03;

class EmpleadoHoras extends Empleado {
    private int horasTrabajadas;
    private double tarifaHora;

    
    public EmpleadoHoras(String nombre, String departamento, int horasTrabajadas, double tarifaHora) {
        super(nombre, departamento);
        this.horasTrabajadas = horasTrabajadas;
        this.tarifaHora = tarifaHora;
    }

    @Override
    public double calcularSalario() {
        return horasTrabajadas * tarifaHora;
    }

    public int getHorasTrabajadas() {
        return horasTrabajadas;
    }

    @Override
    public String toString() {
        return "EmpleadoHoras[" + nombre + ", "+ departamento + ", " + horasTrabajadas +"hrs, $" + calcularSalario() + "]";
    }
}
