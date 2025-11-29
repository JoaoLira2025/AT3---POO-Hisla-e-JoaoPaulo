public class Revista extends ItemBiblioteca {
    private String issn;
    private int numero;
    
    public Revista(int id, String titulo, String autor, int ano, String issn, int numero, boolean disponivel) {
        super(id, titulo, autor, ano, disponivel);
        this.issn = issn;
        this.numero = numero;
    }
    
    public String getIssn() { return issn; }
    public void setIssn(String issn) { this.issn = issn; }
    
    public int getNumero() { return numero; }
    public void setNumero(int numero) { this.numero = numero; }
    
    @Override
    public String emprestar() {
        if (isDisponivel()) {
            setDisponivel(false);
            return "Revista '" + getTitulo() + "' emprestada com sucesso!";
        }
        return "Revista '" + getTitulo() + "' não está disponível para empréstimo.";
    }
    
    @Override
    public String devolver() {
        if (!isDisponivel()) {
            setDisponivel(true);
            return "Revista '" + getTitulo() + "' devolvida com sucesso!";
        }
        return "Revista '" + getTitulo() + "' já estava disponível.";
    }
    
    @Override
    public String consultar() {
        return super.toString() + " | ISSN: " + issn + " | Número: " + numero;
    }
}