import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class GerenciadorDeLivros {
    // Estruturas principais
    static List<Livro> listaLivros = new ArrayList<>();
    static Set<Integer> isbns = new HashSet<>();
    static Map<Integer, Livro> mapaLivros = new HashMap<>();

    public static void main(String[] args) {
        // Cadastro de Livros
        cadastrarLivro(new Livro(1, "Suicidas", "Raphael Montes", "Companhia das Letras"));
        cadastrarLivro(new Livro(2, "Dias Perfeitos", "Raphael Montes", "Companhia das Letras"));
        cadastrarLivro(new Livro(3, "Jantar Secreto", "Raphael Montes", "Companhia das Letras"));
        cadastrarLivro(new Livro(4, "Uma Segunda Chance", "Colleen Hoover", "Editora Galera Record"));
        //Exemplo com isbn duplicado
        cadastrarLivro(new Livro(1, "Outro Livro", "Outro Autor", "Outra Editora"));

        //Mostra a lista de livros já cadastrados
        imprimirLivros();

        //Verifica a existência de um livro
        System.out.println("Livro com isbn 3 existe? " + existeLivro(new Livro(3, "", "", "")));

        Livro livroObtido = obterLivro(new Livro(2, "", "", ""));
        System.out.println("Livro obtido: " + livroObtido);

        //Remove um livro
        removerLivro(new Livro(1, "", "", ""));

        //lista depois da remoção de Suícidas
        imprimirLivros();

        System.out.println("A lista está vazia? " + listaEstaVazia());


    }

    //Responsabilidades
    private static void cadastrarLivro(Livro livro) {
        int isbn = livro.getIsbn();
        if (isbns.contains(isbn)) {
            System.out.println("Livro com ISBN " + isbn + " já está cadastrado.");
        } else {
            listaLivros.add(livro);
            isbns.add(isbn);
            mapaLivros.put(isbn, livro);
            System.out.println("Livro cadastrado: " + livro);
        }
    }

    private static  void removerLivro(Livro livro) {
        int isbn = livro.getIsbn();
        if (isbns.contains(isbn)) {
            listaLivros.remove(livro);
            isbns.remove(isbn);
            mapaLivros.remove(isbn);
            System.out.println("Livro removido: " + livro);
        }
    }

    private static Livro obterLivro(Livro livro) {
        int isbn = livro.getIsbn();
        if (isbns.contains(isbn)) {
            return mapaLivros.get(isbn);
        }
        return null;
    }

    private static boolean existeLivro(Livro livro) {
        return isbns.contains(livro.getIsbn());
    }

    private static void imprimirLivros() {
        if (listaLivros.isEmpty()) {
            System.out.println("A lista está vazia.");
        } else {
            for (Livro livro : listaLivros) {
                System.out.println(livro);
            }
        }
    }

    private static boolean listaEstaVazia() {
        return listaLivros.isEmpty();
    }
}
