public class Bibliotca {
    public static void main(String[] args) {
        //Creacion de usuarios, libros y revistas
        Prestamo u1 = new Prestamo("Cristhian");
        Prestamo u2 = new Prestamo("David");
        Libro l1 = new Libro("Odisea");
        Libro l2 = new Libro("Cien anios de Soledad");
        Revista r1 = new Revista("GamePro");
        Revista r2 = new Revista("Nintendo Power");

        //Simulacion de prestamos
        u1.solicitarPrestamos(l1);
        u1.solicitarPrestamos(r1);
        u2.solicitarPrestamos(l2);
        u2.solicitarPrestamos(r2);
        //Solicitamos un libro que ya tiene Cristhian
        u2.solicitarPrestamos(l1);

        //Mostramos los préstamos
        u1.mostrarPrestamos();
        u2.mostrarPrestamos();

        //Simulamos devoluciones, uno con 3 dias y otro con 0 dias de atrado
        u1.devolverMaterial(l1, 3);
        u2.devolverMaterial(l2, 0);

        //Mostramos las multas
        System.out.println("Listado de usuarios y multas:");
        System.out.println(u1.getUsuario() + " - Multas: $" + u1.getMultas());
        System.out.println(u2.getUsuario() + " - Multas: $" + u2.getMultas());

    }

}
