public class Carro extends Automovel {
    private int tetoSolar;
    private int aberto;

    // Construtor
    public Carro(String cor, String placa, String modelo, int tetoSolar) {
        super(cor, placa, modelo);
        this.tetoSolar = tetoSolar;
        this.aberto = 0;
    }

    // Metodo abrirFechar
    public void abrirFechar() {
        if (aberto == 0) {
            aberto = 1;
            System.out.println("Carro aberto");
        } else {
            aberto = 0;
            System.out.println("Carro fechado");
        }
    }

    // Getters e setters
    public int getTetoSolar() {
        return tetoSolar;
    }

    public void setTetoSolar(int tetoSolar) {
        this.tetoSolar = tetoSolar;
    }
    public void setAberto(int aberto) {
        this.aberto = aberto;
    }
}
