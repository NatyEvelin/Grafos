import java.util.*;

public class Grafo {

    private Map<String, List<String>> rotas = new HashMap<>();

    public void adicionarCidade(Cidade cidade) {
        rotas.putIfAbsent(cidade.nome, new ArrayList<>());
    }

    public void adicionarRota(String cidade1, String cidade2) {

        rotas.get(cidade1).add(cidade2);
        rotas.get(cidade2).add(cidade1);

    }

    public boolean verificarRota(String origem, String destino) {

        Queue<String> fila = new LinkedList<>();
        Set<String> visitadas = new HashSet<>();

        fila.add(origem);
        visitadas.add(origem);

        while (!fila.isEmpty()) {

            String atual = fila.poll();

            if (atual.equals(destino)) {
                return true;
            }

            for (String vizinha : rotas.get(atual)) {

                if (!visitadas.contains(vizinha)) {
                    visitadas.add(vizinha);
                    fila.add(vizinha);
                }
            }
        }

        return false;
    }
}