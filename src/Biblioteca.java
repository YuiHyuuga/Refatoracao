import java.util.ArrayList;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;


public class Biblioteca {
	private final List<Livro> livros = new ArrayList<>();
    private final List<Emprestimo> emprestimos = new ArrayList<>();
	
    public void adicionarLivro(String titulo, String autor, int ano) {
        livros.add(new Livro(titulo, autor, ano)); 
    }
	
    public boolean realizarEmprestimo(Usuario usuario, String tituloLivro) {
        Livro l = encontrarLivroDisponivelPorTitulo(tituloLivro);
        if (l == null) {
            return false; 
        }
        Emprestimo e = new Emprestimo(usuario, l, LocalDate.now());
        emprestimos.add(e);
        l.setDisponivel(false);
        return true;
    }
	
    public List<Emprestimo> getEmprestimos() {
        return Collections.unmodifiableList(emprestimos);
    }
	
    public List<Livro> getLivros() {
        return Collections.unmodifiableList(livros);
    }
    
    private Livro encontrarLivroDisponivelPorTitulo(String titulo) {
        for (Livro l : livros) {
            if (l.isDisponivel() && l.getTitulo().equalsIgnoreCase(titulo)) {
                return l;
            }
        }
        return null;
    }
}
