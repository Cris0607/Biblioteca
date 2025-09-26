import java.util.*;
public class Usuario {
    private String usuario;
    private double multas;
    private List<Material> materialesPrestados;

    public Usuario(String usuario){
        this.usuario = usuario;
        this.multas = 0;
        this.materialesPrestados = new ArrayList<>();
    }
    public String getUsuario() {
        return usuario;
    }

    public double getMultas() {
        return multas;
    }

    public List<Material> getMaterialesPrestados() {
        return materialesPrestados;
    }

    public void solicitarPrestamos(Material mat){
        if(mat.estaPrestado()==false){
            mat.prestar();
            materialesPrestados.add(mat);
            System.out.println("El usuario: "+usuario+" ha prestado "+ mat.getNombre() );
        }else{
            System.out.println("Esta prestado - "+mat.getNombre());
        }
    }

    public void devolverMaterial(Material mat, int diasAtraso){
        if(materialesPrestados.remove(mat)){
            mat.devolver();
            double multa = mat.calcularMulta(diasAtraso);
            multas += multa;
            System.out.println("El usuario "+usuario+" devolvio: "+mat.getNombre()+"con multa: "+multa);
        }else{
            System.out.println("El usuario no ha prestado eso");
        }
    }

    public void mostrarPrestamos() {
        System.out.println("Préstamos de " + usuario + ": ");
        if (materialesPrestados.isEmpty()) {
            System.out.println("Ninguno");
        } else {
            for (Material m : materialesPrestados) {
                System.out.println("-" + m.getNombre());
            }
        }
    }
}
