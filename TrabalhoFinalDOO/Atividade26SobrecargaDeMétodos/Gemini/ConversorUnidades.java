package TrabalhoFinalDOO.Atividade26SobrecargaDeMétodos.Gemini;

public class ConversorUnidades {

    public double converter(double metros) {
        return metros * 100.0;
    }

    public double converter(double quilometros, boolean paraMetros) {
        if (paraMetros) {
            return quilometros * 1000.0;
        }
        return quilometros;
    }

    public double converter(double quilogramas, String unidadeDestino) {
        if (unidadeDestino != null && unidadeDestino.equalsIgnoreCase("gramas")) {
            return quilogramas * 1000.0;
        }
        return quilogramas;
    }

    public int converter(int horas) {
        return horas * 60;
    }
}