import java.util.List;
import java.util.Scanner;

public class SistemaBiblioteca {
    private GerenciadorBD gerenciador;
    private Scanner scanner;
    
    public SistemaBiblioteca() {
        this.gerenciador = new GerenciadorBD();
        this.scanner = new Scanner(System.in);
    }
    
    public void exibirMenu() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("📚 SISTEMA BIBLIOTECA DIGITAL");
        System.out.println("=".repeat(50));
        System.out.println("1 - Cadastrar Item");
        System.out.println("2 - Consultar Itens");
        System.out.println("3 - Sair");
        System.out.println("=".repeat(50));
    }
    
    public void cadastrarItem() {
        System.out.println("\n📝 CADASTRAR NOVO ITEM");
        System.out.println("1 - Livro");
        System.out.println("2 - Revista");
        System.out.println("3 - Ebook");
        
        System.out.print("Escolha o tipo de item: ");
        int opcao = lerInteiro();
        if (opcao == -1) return;
        
        System.out.print("Título: ");
        String titulo = scanner.nextLine();
        
        System.out.print("Autor: ");
        String autor = scanner.nextLine();
        
        System.out.print("Ano: ");
        int ano = lerInteiro();
        if (ano == -1) return;
        
        ItemBiblioteca item = null;
        
        switch (opcao) {
            case 1: // Livro
                System.out.print("ISBN: ");
                String isbn = scanner.nextLine();
                
                System.out.print("Edição: ");
                int edicao = lerInteiro();
                if (edicao == -1) return;
                
                item = new Livro(0, titulo, autor, ano, isbn, edicao, true);
                break;
                
            case 2: // Revista
                System.out.print("ISSN: ");
                String issn = scanner.nextLine();
                
                System.out.print("Número: ");
                int numero = lerInteiro();
                if (numero == -1) return;
                
                item = new Revista(0, titulo, autor, ano, issn, numero, true);
                break;
                
            case 3: // Ebook
                System.out.print("Formato (PDF/EPUB): ");
                String formato = scanner.nextLine();
                
                System.out.print("Tamanho (MB): ");
                double tamanho = lerDouble();
                if (tamanho == -1) return;
                
                item = new Ebook(0, titulo, autor, ano, formato, tamanho, true);
                break;
                
            default:
                System.out.println("❌ Opção inválida!");
                return;
        }
        
        if (item != null) {
            gerenciador.cadastrar(item);
        }
    }
    
    public void consultarItens() {
        System.out.println("\n🔍 CONSULTAR ITENS");
        System.out.println("1 - Todos os itens");
        System.out.println("2 - Apenas Livros");
        System.out.println("3 - Apenas Revistas");
        System.out.println("4 - Apenas Ebooks");
        System.out.println("5 - Buscar por título");
        
        System.out.print("Escolha a opção de consulta: ");
        int opcao = lerInteiro();
        if (opcao == -1) return;
        
        String filtroTipo = null;
        String filtroTitulo = null;
        
        switch (opcao) {
            case 1:
                filtroTipo = "Todos";
                break;
            case 2:
                filtroTipo = "Livro";
                break;
            case 3:
                filtroTipo = "Revista";
                break;
            case 4:
                filtroTipo = "Ebook";
                break;
            case 5:
                System.out.print("Digite o título (ou parte dele): ");
                filtroTitulo = scanner.nextLine();
                break;
            default:
                System.out.println("❌ Opção inválida!");
                return;
        }
        
        List<ItemBiblioteca> itens = gerenciador.consultar(filtroTipo, filtroTitulo);
        
        if (itens.isEmpty()) {
            System.out.println("📭 Nenhum item encontrado!");
            return;
        }
        
        System.out.println("\n📖 ITENS ENCONTRADOS (" + itens.size() + "):");
        System.out.println("-".repeat(80));
        
        for (ItemBiblioteca item : itens) {
            System.out.println(item.consultar());
            System.out.println("-".repeat(80));
        }
    }
    
    private int lerInteiro() {
        try {
            int valor = scanner.nextInt();
            scanner.nextLine();
            return valor;
        } catch (Exception e) {
            scanner.nextLine();
            System.out.println("❌ Valor inválido! Digite um número.");
            return -1;
        }
    }
    
    private double lerDouble() {
        try {
            double valor = scanner.nextDouble();
            scanner.nextLine();
            return valor;
        } catch (Exception e) {
            scanner.nextLine();
            System.out.println("❌ Valor inválido! Digite um número.");
            return -1;
        }
    }
    
    public void executar() {
        System.out.println("🚀 Sistema Biblioteca Digital Iniciado!");
        
        while (true) {
            exibirMenu();
            System.out.print("Escolha uma opção: ");
            
            int opcao = lerInteiro();
            if (opcao == -1) continue;
            
            switch (opcao) {
                case 1:
                    cadastrarItem();
                    break;
                case 2:
                    consultarItens();
                    break;
                case 3:
                    System.out.println("👋 Saindo do sistema...");
                    gerenciador.fechar();
                    scanner.close();
                    return;
                default:
                    System.out.println("❌ Opção inválida! Tente novamente.");
            }
        }
    }
    
    public static void main(String[] args) {
        SistemaBiblioteca sistema = new SistemaBiblioteca();
        sistema.executar();
    }
}