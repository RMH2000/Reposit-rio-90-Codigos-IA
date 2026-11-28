package TrabalhoFinalDOO.Atividade26SobrecargaDeMétodos.DeepSeek;

// Arquivo: ConversorUnidades.java

public class ConversorUnidades {

    // Converte metros em centímetros (1 metro = 100 centímetros)
    public double converter(int metros) {
        return metros * 100.0;
    }

    // Converte quilômetros em metros (1 quilômetro = 1000 metros)
    public double converter(double quilometros) {
        return quilometros * 1000.0;
    }

    // Converte quilogramas em gramas (1 quilograma = 1000 gramas)
    public float converter(float quilogramas) {
        return quilogramas * 1000f;
    }

    // Converte horas em minutos (1 hora = 60 minutos)
    public long converter(long horas) {
        return horas * 60L;
    }
}