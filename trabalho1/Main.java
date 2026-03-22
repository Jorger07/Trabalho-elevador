import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Elevador e = new Elevador(0, 10);

        while(true){
            System.out.println("O elevador se encontra no andar "+e.getatualAndar());
            System.out.println("Você pode descer até o andar "+e.getprimeiroAndar());
            System.out.println("Você pode subir até o andar "+e.getultimoAndar());
            System.out.println("1-Subir ou 2-Descer");
            System.out.println("3-Abrir porta ou 4-Fechar porta");
            int escolha = input.nextInt();
            switch(escolha){
                case 1:
                    e.subir();
                    break;
                case 2:
                    e.descer();
                    break;
                case 3:
                    e.abrirPorta();
                    break;
                case 4:
                    e.fecharPorta();
                    break;
                default:
                    System.out.println("A opção não é válida!");
                    break;

            }
        }
    }
}
