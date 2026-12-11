public class Main {
    public static void main(String[] args) {
        Estudiante[] estudiantes = new Estudiante[3];
        estudiantes[0] = new Estudiante(
                1001,
                "Arturo",
                9.5,
                true,
                'A'
        );
        estudiantes[1] = new Estudiante(
                1002,
                "Campos",
                13.0,
                true,
                'B'
        );
        estudiantes[2] = new Estudiante(
                1003,
                "Geovanna",
                8.7,
                false,
                'C'
        );
        for (Estudiante estudiante : estudiantes) {
            estudiante.mostrarDatos();
        }
    }
}
