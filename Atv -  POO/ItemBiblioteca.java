public abstract class ItemBiblioteca {
    private int id;
    private String titulo;
    private String autor;
    private int ano;
    private boolean disponivel;
    
    public ItemBiblioteca(int id, String titulo, String autor, int ano, boolean disponivel) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.ano = ano;
        this.disponivel = disponivel;
    }
    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    
    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }
    
    public int getAno() { return ano; }
    public void setAno(int ano) { this.ano = ano; }
    
    public boolean isDisponivel() { return disponivel; }
    public void setDisponivel(boolean disponivel) { this.disponivel = disponivel; }
    
    public abstract String emprestar();
    public abstract String devolver();
    public abstract String consultar();
    
    @Override
    public String toString() {
        String status = disponivel ? "Disponível" : "Emprestado";
        return String.format("ID: %d | %s - %s (%d) | %s", 
                           id, titulo, autor, ano, status);
    }
}