package utng.gtid2.cmjam.tarea03;

public class Main {
    public static void main(String[] args) {

        EmpleadoFijo ef = new EmpleadoFijo("Ana", "TI", 15000, 2500);
        EmpleadoHoras ep = new EmpleadoHoras("Luis", "Mantenimiento", 160, 85.0);
        Docente d = new Docente("Dr. Garcia", 4, 3500.0);

        System.out.println("=== Casos de prueba Tarea 2 ===");
        System.out.println(ef.calcularSalario());   // 17500.0
        System.out.println(ep.calcularSalario());   // 13600.0
        System.out.println(d.calcularSalario());    // 15500.0

        
        Empleado[] empleados = {
            new EmpleadoFijo("Ana", "TI", 15000, 2500),
            new EmpleadoHoras("Luis", "Mantenimiento", 160, 85.0),
            new Docente("Dr. Garcia", 4, 3500.0),
            new EmpleadoFijo("Maria", "Contabilidad", 12000, 1800),
            new EmpleadoHoras("Carlos", "Seguridad", 200, 70.0),
            new Docente("Mtra. Lopez", 2, 3000.0)
        };

        System.out.println("\n=== Reporte General de Nomina ===");
        generarReporte(empleados);

        System.out.printf("\nTotal nomina mensual: $%.1f%n", calcularNomina(empleados));
    }

    public static double calcularNomina(Empleado[] empleados) {
        double total = 0.0;
        for (Empleado e : empleados) {
            total += e.calcularSalario();
        }
        return total;
    

    public static void generarReporte(Empleado[] empleados) {
        for (Empleado e : empleados) {
            System.out.println(e);

            if (e instanceof Docente miDocente) {
                miDocente.asignarMateria("POO");
            } else if (e instanceof EmpleadoHoras porHoras) {
                System.out.println("  Horas trabajadas: " + porHoras.getHorasTrabajadas());

        }
    
}


