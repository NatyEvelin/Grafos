public class Main {

    public static void main(String[] args) {

        Grafo cidades = new Grafo();

        // cadastro das cidades
        cidades.adicionarCidade(new Cidade("Luziânia", "GO"));
        cidades.adicionarCidade(new Cidade("Valparaíso", "GO"));
        cidades.adicionarCidade(new Cidade("Cidade Ocidental", "GO"));
        cidades.adicionarCidade(new Cidade("Santa Maria", "DF"));
        cidades.adicionarCidade(new Cidade("Gama", "DF"));
        cidades.adicionarCidade(new Cidade("Brasília", "DF"));

        // cadastro das rotas
        cidades.adicionarRota("Luziânia", "Valparaíso");
        cidades.adicionarRota("Valparaíso", "Cidade Ocidental");
        cidades.adicionarRota("Cidade Ocidental", "Santa Maria");
        cidades.adicionarRota("Santa Maria", "Gama");
        cidades.adicionarRota("Gama", "Brasília");

        System.out.println("Teste 1:");
        if (cidades.verificarRota("Luziânia", "Gama")) {
            System.out.println("Existe rota entre Luziânia e Gama.");
        } else {
            System.out.println("Não existe rota entre Luziânia e Gama.");
        }

        System.out.println();

        System.out.println("Teste 2:");
        if (cidades.verificarRota("Luziânia", "Brasília")) {
            System.out.println("Existe rota entre Luziânia e Brasília.");
        } else {
            System.out.println("Não existe rota entre Luziânia e Brasília.");
        }
    }
}