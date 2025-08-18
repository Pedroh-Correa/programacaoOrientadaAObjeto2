public class MotoHeranca extends Veiculo{
    private int cilindrada;

    public MotoHeranca(String marca, String modelo, int cilindrada) {
        super.marca = marca;
        super.modelo = modelo;
        this.cilindrada = cilindrada;
    }

    @Override
    public String toString() {
        return "Marca: " + super.marca + ", Modelo: " + super.modelo + ", Cilindrada: " + cilindrada;
    }
}
