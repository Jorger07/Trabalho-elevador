//Classe elevador
public class Elevador {
    private int atualAndar;
    private int primeiroAndar;
    private int ultimoAndar;
    private boolean porta;


    //Construtor
    public Elevador(int primeiroAndar, int ultimoAndar) {
        setprimeiroAndar(primeiroAndar);
        setultimoAndar(ultimoAndar);
    }


    //Funções get
    public int getatualAndar() {
        return atualAndar;
    }
    public int getprimeiroAndar() {
        return primeiroAndar;
    }
    public int getultimoAndar() {
        return ultimoAndar;
    }
    public boolean getPorta() {
        return porta;
    }


    //Funções set
    public void setatualAndar(int atualAndar) {
        this.atualAndar = atualAndar;
    }
    public void setprimeiroAndar(int primeiroAndar) {
        this.primeiroAndar = primeiroAndar;
    }
    public void setultimoAndar(int ultimoAndar) {
        this.ultimoAndar = ultimoAndar;
    }


    //Função subir/descer elevador
    public int subir() {
        if (atualAndar == ultimoAndar) {
            System.out.println("Não há andares para cima!");
            return atualAndar;
        } else {
            if (porta) {
                System.out.println("Você subiu");
                return atualAndar = atualAndar + 1;
            } else {
                System.out.println("Não é possível subir pois a porta está aberta!!");
                return atualAndar;
            }
        }
    }
    public int descer() {
        if (atualAndar == primeiroAndar) {
            System.out.println("Não há andares para baixo!");
            return atualAndar;
        } else {
            if (porta) {
                System.out.println("Você desceu");
                return atualAndar = atualAndar - 1;
            } else {
                System.out.println("Não é possível descer pois a porta está aberta!!");
                return atualAndar;
            }
        }
    }

    //Função abrir/fechar porta
    public void abrirPorta() {
        System.out.println("Porta aberta");
        porta = !porta;
    }
    public void fecharPorta() {
        System.out.println("Porta fechada");
       porta = !porta;
    }

}