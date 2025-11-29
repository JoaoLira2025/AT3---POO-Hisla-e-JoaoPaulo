public class Livro extends ItemBiblioteca {
    private String isbn;
    private int edicao;
    
    public Livro(int id, String titulo, String autor, int ano, String isbn, int edicao, boolean disponivel) {
        super(id, titulo, autor, ano, disponivel);
        this.isbn = isbn;
        this.edicao = edicao;
    }
    
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    
    public int getEdicao() { return edicao; }
    public void setEdicao(int edicao) { this.edicao = edicao; }
    
    @Override
    public String emprestar() {
        if (isDisponivel()) {
            setDisponivel(false);
            return "Livro '" + getTitulo() + "' emprestado com sucesso!";
        }
        return "Livro '" + getTitulo() + "' não está disponível para empréstimo.";
    }
    
    @Override
    public String devolver() {
        if (!isDisponivel()) {
            setDisponivel(true);
            return "Livro '" + getTitulo() + "' devolvido com sucesso!";
        }
        return "Livro '" + getTitulo() + "' já estava disponível.";
    }
    
    @Override
    public String consultar() {
        return super.toString() + " | ISBN: " + isbn + " | Edição: " + edicao;
    }
}