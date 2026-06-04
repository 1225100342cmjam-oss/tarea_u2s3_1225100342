package utng.gtid2.cmjam.tarea03;

class Empleado {
    protected String nombre;
    protected String departamento;
    protected int numEmpleado;

    private static int contadorEmpleados = 0;
    public Empleado(String nombre, String departamento) {
        this.nombre = nombre;
        this.departamento = departamento;
        contadorEmpleados ++;
        this.numEmpleado = contadorEmpleados;
    }

    public double calcularSalario() {
        return 0.0;
    }

    public void mostrarInfo() {
        System.out.println("Empleado #" + numEmpleado +
                " | Nombre: " + nombre +
                " | Depto: " + departamento);
    }

    @Override
    public String toString() {
        return "[" + numEmpleado + "] " + nombre + " | " + departamento + " | $" + calcularSalario();
    }
}