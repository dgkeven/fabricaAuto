public class Automovel {
    protected String cor;
    protected String placa;
    protected String modelo;
    protected int ligado;
    protected int emMovimento;

    // Construtor
    public Automovel(String cor, String placa, String modelo) {
        this.cor = cor;
        this.placa = placa;
        this.modelo = modelo;
        this.ligado = 0;
        this.emMovimento = 0;
    }

    // Metodo ligar
    public void ligar() {
        ligado = 1;
        System.out.println(modelo + " ligado!");
    }

    // Metodo mover
    public void mover() {
        if (ligado == 1) {
            emMovimento = 1;
            System.out.println(modelo + " está em movimento!");
        } else {
            System.out.println(modelo + " não está ligado. Não pode se mover!");
        }
    }

    // Metodo parar
    public void parar() {
        if (emMovimento == 1) {
            emMovimento = 0;
            System.out.println(modelo + " parado!");
        } else {
            System.out.println(modelo + " não está em movimento.");
        }
    }
}
