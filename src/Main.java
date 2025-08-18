public class Main {

    public static void main(String[] args) {

        Carro carro = new Carro("toyota", "yaris", 2017);

        carro.exibirDados();

        Circulo circulo = new Circulo(3);

        circulo.calcularArea();

        Veiculo carro2 = new CarroHeranca("bmw", "e46", 2);

        System.out.println(carro2);

        Veiculo moto = new MotoHeranca("Honda", "cg", 350);

        System.out.println(moto);

    }
}
