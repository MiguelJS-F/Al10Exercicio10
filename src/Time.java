public class Time {
    public String nome;
    public String cidade;

    public int titulos;

    public Jogador artilheiro;
    public Jogador goleiro;

    public void apresentarTime(){

        System.out.println("Time: " + nome);
        System.out.println("Cidade: " + cidade);
        System.out.println("Títulos: " + titulos);

        if(artilheiro != null){

            System.out.println(
                "Artilheiro: " +
                artilheiro.nome
            );
        }

        if(goleiro != null){

            System.out.println(
                "Goleiro: " +
                goleiro.nome
            );
        }
    }

    public void exibirDestaques(){

        System.out.println("=== Destaques do Time ===");

        if(artilheiro != null){
            artilheiro.exibirJogador();
        }

        if(goleiro != null){
            goleiro.exibirJogador();
        }
    }

    public void ganharTitulo(String nomeTitulo){

        titulos++;
        
        System.out.println(
            nome + " conquistou o título: " +
            nomeTitulo
        );
      
        System.out.println(
            "Agora o clube possui " +
            titulos + " títulos!"
        );
    }

}
