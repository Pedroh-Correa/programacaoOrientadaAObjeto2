public class Circulo {
    private double raio;

    public Circulo(double raio) {
        this.raio = raio;
    }

    public double getRaio() {
        return raio;
    }

    public void setRaio(double raio) {
        if (raio > 0){
            this.raio = raio;
        }else{
            throw new IllegalArgumentException("Raio invalido");
        }
    }

    public void calcularArea(){
        double area;
        area = Math.pow(this.raio, 2) * Math.PI;
        System.out.printf("Area: %f", area);
    }

}
