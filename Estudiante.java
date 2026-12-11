public class Estudiante {
    int matricula;
    String nombre;
    double promedio;
    boolean activo;
    char grupo;

    public Estudiante(int matricula, String nombre,
                      double promedio, boolean activo,
                      char grupo) {
        this.matricula = matricula;
        this.nombre = nombre;
        this.promedio = promedio;
        this.activo = activo;
        this.grupo = grupo;
    }

    public boolean validarPromedio() {
        return promedio >= 0 && promedio <= 10;
    }

    public boolean validarNombre() {
        return nombre != null && !nombre.isEmpty();
    }

    public void mostrarDatos() {
        System.out.println("Matrícula: " + matricula);
        System.out.println("Nombre: " + nombre);
        System.out.println("Promedio: " + promedio);
        System.out.println("Activo: " + activo);
        System.out.println("Grupo: " + grupo);
        if (validarPromedio() && validarNombre()) {
            System.out.println("Registro válido");
        } else {
            System.out.println("Registro inválido");
        }
    }
}
