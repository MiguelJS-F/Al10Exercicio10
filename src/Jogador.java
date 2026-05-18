public class Jogador{

    public String nome;
    public String posicao;

    public int camisa;
    public int gols;

    public void marcarGol(){
        gols += 1;
    }

    public void exibirJogador(){
        System.out.println("Nome: " + nome);
        System.out.println("Posição: " + posicao);
        System.out.println("Camisa: " + camisa);
        System.out.println("Gols: " + gols);
        
    }
}