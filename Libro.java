public class Libro extends Material {
    public Libro(String titulo){
        super(titulo);
    }

    public double calcularMulta(int diasAtraso){
        return diasAtraso * 3.99;
    }
}
