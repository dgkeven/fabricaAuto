import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Cadastro do Carro
        System.out.println("=== Cadastro do Carro ===");
        System.out.print("Cor do carro: ");
        String corCarro = sc.nextLine();
        System.out.print("Placa do carro: ");
        String placaCarro = sc.nextLine();
        System.out.print("Modelo do carro: ");
        String modeloCarro = sc.nextLine();
        System.out.print("Tem teto solar? (1 - sim, 0 - não): ");
        int tetoSolar = sc.nextInt();
        System.out.print("O carro está ligado? (1 - sim, 0 - não): ");
        int ligadoCarro = sc.nextInt();
        System.out.print("O carro está em movimento? (1 - sim, 0 - não): ");
        int emMovimentoCarro = sc.nextInt();
        System.out.print("O carro está aberto? (1 - sim, 0 - não): ");
        int abertoCarro = sc.nextInt();
        sc.nextLine();

        Carro carro1 = new Carro(corCarro, placaCarro, modeloCarro, tetoSolar);
        carro1.ligado = ligadoCarro;
        carro1.emMovimento = emMovimentoCarro;
        carro1.setAberto(abertoCarro);


        // Cadastro da Moto
        System.out.println("\n=== Cadastro da Moto ===");
        System.out.print("Cor da moto: ");
        String corMoto = sc.nextLine();
        System.out.print("Placa da moto: ");
        String placaMoto = sc.nextLine();
        System.out.print("Modelo da moto: ");
        String modeloMoto = sc.nextLine();
        System.out.print("Tem freio ABS? (1 - sim, 0 - não): ");
        int freioAbs = sc.nextInt();
        System.out.print("Tem baú? (1 - sim, 0 - não): ");
        int bau = sc.nextInt();
        System.out.print("A moto está ligada? (1 - sim, 0 - não): ");
        int ligadoMoto = sc.nextInt();
        System.out.print("A moto está em movimento? (1 - sim, 0 - não): ");
        int emMovimentoMoto = sc.nextInt();

        Moto moto1 = new Moto(corMoto, placaMoto, modeloMoto, freioAbs, bau);
        moto1.ligado = ligadoMoto;
        moto1.emMovimento = emMovimentoMoto;

        sc.close();

        System.out.println("\nCadastro concluído!");
    }
}
