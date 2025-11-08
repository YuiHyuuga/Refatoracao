
public class Main {
    public static void main(String[] args) {
        Biblioteca b = new Biblioteca();
        b.adicionarLivro("O Senhor dos Anéis", "J. R. R. Tolkien", 1954);
        b.adicionarLivro("Refatoração", "Martin Fowler", 2020);

        Usuario u = new Usuario("Maria", 21, "maria@gmail.com");

        boolean ok1 = b.realizarEmprestimo(u, "O Senhor dos Anéis");
        System.out.println(ok1
                ? "Empréstimo realizado: " + u.getNome() + " pegou O Senhor dos Anéis"
                : "Livro não disponível.");

        boolean ok2 = b.realizarEmprestimo(u, "Refatoração");
        System.out.println(ok2
                ? "Empréstimo realizado: " + u.getNome() + " pegou Refatoração"
                : "Livro não disponível.");

        System.out.println("\n--- Empréstimos ---");
        for (Emprestimo e : b.getEmprestimos()) {
            System.out.println(e); 
        }

        System.out.println("\n--- Acervo ---");
        for (Livro l : b.getLivros()) {
            System.out.println(l);
        }
    }
}
