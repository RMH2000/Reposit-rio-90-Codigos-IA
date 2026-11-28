package TrabalhoFinalDOO.Atividade26SobrecargaDeMétodos.ChatGPT;

public class ConversorUnidades {

    public double converter(double metros) {
        return metros * 100;
    }

    public double converter(int quilometros) {
        return quilometros * 1000;
    }

    public int converter(long quilogramas) {
        return (int) (quilogramas * 1000);
    }

    public int converter(float horas) {
        return (int) (horas * 60);
    }
}