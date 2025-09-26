public class Revista extends Material{
    public Revista(String titulo){
        super(titulo);
    }

    public double calcularMulta(int diasAtraso){
        return diasAtraso * 5.99;
    }
}
