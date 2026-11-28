package TrabalhoFinalDOO.Atividade08MultiplicidadeERelacionamentosEntreClasses.DeepSeek;

// Arquivo: Veiculo.java

public class Veiculo {
    protected String modelo;
    protected double distanciaPercorridaKm;
    protected double litrosConsumidos;

    public Veiculo(String modelo, double distanciaPercorridaKm, double litrosConsumidos) {
        this.modelo = modelo;
        this.distanciaPercorridaKm = distanciaPercorridaKm;
        this.litrosConsumidos = litrosConsumidos;
    }

    public String getModelo() {
        return modelo;
    }

    public double calcularConsumo() {
        return 0;
    }

    public void apresentarDados() {
        System.out.println("Modelo: " + modelo);
        System.out.println("Distância percorrida: " + distanciaPercorridaKm + " km");
        System.out.println("Litros consumidos: " + litrosConsumidos + " L");
        System.out.println("Consumo: " + calcularConsumo() + " km/L");
        System.out.println();
    }
}