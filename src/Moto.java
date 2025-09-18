public class Moto extends Automovel {
    private int freioAbs;
    private int bau;

    // Construtor
    public Moto(String cor, String placa, String modelo, int freioAbs, int bau) {
        super(cor, placa, modelo);
        this.freioAbs = freioAbs;
        this.bau = bau;
    }

    // Metodo alarme
    public void alarme() {
        System.out.println("Alarme ligado");
    }

    // Getters e setters se necessário
    public int getFreioAbs() {
        return freioAbs;
    }

    public void setFreioAbs(int freioAbs) {
        this.freioAbs = freioAbs;
    }

    public int getBau() {
        return bau;
    }

    public void setBau(int bau) {
        this.bau = bau;
    }
}
