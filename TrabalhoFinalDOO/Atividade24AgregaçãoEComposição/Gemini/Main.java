package TrabalhoFinalDOO.Atividade24AgregaçãoEComposição.Gemini;

public class Main {
    public static void main(String[] args) {
        Fabricante intel = new Fabricante("Intel", "Estados Unidos");
        Fabricante amd = new Fabricante("AMD", "Estados Unidos");
        Fabricante kingston = new Fabricante("Kingston", "Estados Unidos");
        Fabricante samsung = new Fabricante("Samsung", "Coreia do Sul");
        Fabricante nvidia = new Fabricante("NVIDIA", "Estados Unidos");

        Computador pcEscritorio = new Computador("PC Escritório #01");
        pcEscritorio.adicionarComponente("Processador", "Core i5-12400", 850.00, intel);
        pcEscritorio.adicionarComponente("Memória RAM", "Fury Beast 16GB DDR4", 280.00, kingston);
        pcEscritorio.adicionarComponente("Armazenamento", "SSD 980 500GB NVMe", 320.00, samsung);

        Computador pcGamer = new Computador("PC Gamer #02");
        pcGamer.adicionarComponente("Processador", "Ryzen 7 7800X3D", 2400.00, amd);
        pcGamer.adicionarComponente("Memória RAM", "Fury Renegade 32GB DDR5", 750.00, kingston);
        pcGamer.adicionarComponente("Armazenamento", "SSD 990 Pro 1TB NVMe", 680.00, samsung);
        pcGamer.adicionarComponente("Placa de Vídeo", "GeForce RTX 4070", 3900.00, nvidia);

        pcEscritorio.listarComponentesInstalados();
        pcGamer.listarComponentesInstalados();

        boolean removido = pcGamer.removerComponentePorNome("Placa de Vídeo");
        System.out.println("Placa de Vídeo removida do PC Gamer? " + removido);
        System.out.println("--------------------------------------------------");

        pcGamer.listarComponentesInstalados();
    }
}