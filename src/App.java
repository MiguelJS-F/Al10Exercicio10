// Miguel José
// 1261944632

public class App {
    public static void main(String[] args) throws Exception {
        Jogador artilheiro = new Jogador();
        artilheiro.nome = "Hulk";
        artilheiro.posicao = "Atacante";
        artilheiro.camisa = 7;
        artilheiro.gols = 18;
        
        Jogador goleiro = new Jogador();
        goleiro.nome = "Everson";
        goleiro.posicao = "Goleiro";
        goleiro.camisa = 22;
        goleiro.gols = 0;
        
        Time time = new Time();
        
        time.nome = "Cruzeiro";
        time.cidade = "Belo Horizonte";
        time.titulos = 40;
        
        time.artilheiro = artilheiro;
        time.goleiro = goleiro;
        
        time.apresentarTime();
        
        System.out.println();
        
        time.exibirDestaques();
        
        System.out.println();
        
        time.ganharTitulo("Campeonato Mineiro");
        }
}
