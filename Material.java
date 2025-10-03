public abstract class Material {
    protected String nombre;
    //Prestado o no
    protected boolean estado;

    public Material(String nombre) {
        this.nombre = nombre;
        this.estado = false;
    }

    public String getNombre() {
        return nombre;
    }

    public boolean estaPrestado() {
        return estado;
    }

    public void prestar(){
        estado = true;
    }

    public void devolver(){
        estado = false;
    }

    public abstract double calcularMulta(int diasAtraso);


}
