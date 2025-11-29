public class Ebook extends ItemBiblioteca {
    private String formato;
    private double tamanhoMb;
    
    public Ebook(int id, String titulo, String autor, int ano, String formato, double tamanhoMb, boolean disponivel) {
        super(id, titulo, autor, ano, disponivel);
        this.formato = formato;
        this.tamanhoMb = tamanhoMb;
    }
    
    public String getFormato() { return formato; }
    public void setFormato(String formato) { this.formato = formato; }
    
    public double getTamanhoMb() { return tamanhoMb; }
    public void setTamanhoMb(double tamanhoMb) { this.tamanhoMb = tamanhoMb; }
    
    @Override
    public String emprestar() {
        return "Ebook '" + getTitulo() + "' disponível para download em " + formato;
    }
    
    @Override
    public String devolver() {
        return "Ebook '" + getTitulo() + "' - Download mantido permanentemente";
    }
    
    @Override
    public String consultar() {
        return super.toString() + " | Formato: " + formato + " | Tamanho: " + tamanhoMb + "MB";
    }
}