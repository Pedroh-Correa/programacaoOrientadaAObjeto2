public class CarroHeranca extends Veiculo{
    private int numeroDePortas;

    public CarroHeranca(String marca, String modelo, int numeroDePortas){
        super.marca = marca;
        super.modelo = modelo;
        this.numeroDePortas = numeroDePortas;
    }

    public int getNumeroDePortas() {
        return numeroDePortas;
    }

    @Override
    public String toString() {
        return "Marca: " + super.marca + ", Modelo: " + super.modelo + ", Numero de portas: " + this.numeroDePortas ;
    }
}
