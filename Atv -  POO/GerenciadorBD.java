import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GerenciadorBD {
    private Connection conexao;
    private final String URL = "jdbc:sqlite:biblioteca.db";
    

    //Exemplos de encapsulamento



    public GerenciadorBD() {
        conectar();
        criarTabela();
    }
    
    public void conectar() {
        try {
            Class.forName("org.sqlite.JDBC");
            conexao = DriverManager.getConnection(URL);
            System.out.println(" Conexão com SQLite estabelecida!");
        } catch (ClassNotFoundException e) {
            System.out.println("❌ Driver SQLite não encontrado: " + e.getMessage());
            System.out.println("📥 Baixe o driver em: https://github.com/xerial/sqlite-jdbc");
        } catch (SQLException e) {
            System.out.println("❌ Erro ao conectar com SQLite: " + e.getMessage());
        }
    }
    
    private void criarTabela() {
        if (conexao == null) {
            System.out.println("❌ Não foi possível criar tabela - sem conexão");
            return;
        }
        
        try (Statement stmt = conexao.createStatement()) {
            String sql = """
                CREATE TABLE IF NOT EXISTS itens_biblioteca (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    tipo VARCHAR(20) NOT NULL,
                    titulo VARCHAR(100) NOT NULL,
                    autor VARCHAR(100) NOT NULL,
                    ano INTEGER NOT NULL,
                    disponivel BOOLEAN DEFAULT TRUE,
                    isbn VARCHAR(20),
                    edicao INTEGER,
                    issn VARCHAR(20),
                    numero INTEGER,
                    formato VARCHAR(10),
                    tamanho_mb REAL
                )
            """;
            stmt.execute(sql);
            System.out.println(" Tabela verificada/criada com sucesso!");
        } catch (SQLException e) {
            System.out.println(" Erro ao criar tabela: " + e.getMessage());
        }
    }
    




//Exemplo de polimorfismo.
    public boolean cadastrar(ItemBiblioteca item) {
        if (conexao == null) {
            System.out.println(" Conexão não estabelecida!");
            return false;
        }
        
        String sql = "";
        try (PreparedStatement stmt = conexao.prepareStatement(getSqlInsert(item))) {
            preencherParametros(stmt, item);
            
            int linhasAfetadas = stmt.executeUpdate();
            
            if (linhasAfetadas > 0) {
                System.out.println(" Item cadastrado com sucesso!");
                return true;
            }
            
        } catch (SQLException e) {
            System.out.println(" Erro ao cadastrar item: " + e.getMessage());
        }
        
        return false;
    }
    
    private String getSqlInsert(ItemBiblioteca item) {
        if (item instanceof Livro) {
            return "INSERT INTO itens_biblioteca (tipo, titulo, autor, ano, disponivel, isbn, edicao) VALUES (?, ?, ?, ?, ?, ?, ?)";
        } else if (item instanceof Revista) {
            return "INSERT INTO itens_biblioteca (tipo, titulo, autor, ano, disponivel, issn, numero) VALUES (?, ?, ?, ?, ?, ?, ?)";
        } else if (item instanceof Ebook) {
            return "INSERT INTO itens_biblioteca (tipo, titulo, autor, ano, disponivel, formato, tamanho_mb) VALUES (?, ?, ?, ?, ?, ?, ?)";
        }
        return "";
    }
    
    private void preencherParametros(PreparedStatement stmt, ItemBiblioteca item) throws SQLException {
        stmt.setString(1, getTipoItem(item));
        stmt.setString(2, item.getTitulo());
        stmt.setString(3, item.getAutor());
        stmt.setInt(4, item.getAno());
        stmt.setBoolean(5, item.isDisponivel());
        
        if (item instanceof Livro) {
            Livro livro = (Livro) item;
            stmt.setString(6, livro.getIsbn());
            stmt.setInt(7, livro.getEdicao());
        } else if (item instanceof Revista) {
            Revista revista = (Revista) item;
            stmt.setString(6, revista.getIssn());
            stmt.setInt(7, revista.getNumero());
        } else if (item instanceof Ebook) {
            Ebook ebook = (Ebook) item;
            stmt.setString(6, ebook.getFormato());
            stmt.setDouble(7, ebook.getTamanhoMb());
        }
    }
    
    private String getTipoItem(ItemBiblioteca item) {
        if (item instanceof Livro) return "Livro";
        if (item instanceof Revista) return "Revista";
        if (item instanceof Ebook) return "Ebook";
        return "Desconhecido";
    }
    




//Exemplo de abestração implicita

    public List<ItemBiblioteca> consultar(String filtroTipo, String filtroTitulo) {
        List<ItemBiblioteca> itens = new ArrayList<>();
        
        if (conexao == null) {
            System.out.println(" Conexão não estabelecida!");
            return itens;
        }
        
        StringBuilder sql = new StringBuilder("SELECT * FROM itens_biblioteca WHERE 1=1");
        List<Object> parametros = new ArrayList<>();
        
        if (filtroTipo != null && !filtroTipo.equals("Todos")) {
            sql.append(" AND tipo = ?");
            parametros.add(filtroTipo);
        }
        
        if (filtroTitulo != null && !filtroTitulo.isEmpty()) {
            sql.append(" AND titulo LIKE ?");
            parametros.add("%" + filtroTitulo + "%");
        }
        
        try (PreparedStatement stmt = conexao.prepareStatement(sql.toString())) {
            for (int i = 0; i < parametros.size(); i++) {
                stmt.setObject(i + 1, parametros.get(i));
            }
            
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                ItemBiblioteca item = criarItemDoResultSet(rs);
                if (item != null) {
                    itens.add(item);
                }
            }
            
            rs.close();
            
        } catch (SQLException e) {
            System.out.println("❌ Erro ao consultar itens: " + e.getMessage());
        }
        
        return itens;
    }
    





    private ItemBiblioteca criarItemDoResultSet(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        String tipo = rs.getString("tipo");
        String titulo = rs.getString("titulo");
        String autor = rs.getString("autor");
        int ano = rs.getInt("ano");
        boolean disponivel = rs.getBoolean("disponivel");
        
        switch (tipo) {
            case "Livro":
                String isbn = rs.getString("isbn");
                int edicao = rs.getInt("edicao");
                return new Livro(id, titulo, autor, ano, isbn, edicao, disponivel);
                
            case "Revista":
                String issn = rs.getString("issn");
                int numero = rs.getInt("numero");
                return new Revista(id, titulo, autor, ano, issn, numero, disponivel);
                
            case "Ebook":
                String formato = rs.getString("formato");
                double tamanhoMb = rs.getDouble("tamanho_mb");
                return new Ebook(id, titulo, autor, ano, formato, tamanhoMb, disponivel);
                
            default:
                return null;
        }
    }
    
    public void fechar() {
        if (conexao != null) {
            try {
                conexao.close();
                System.out.println("🔌 Conexão com banco de dados fechada!");
            } catch (SQLException e) {
                System.out.println("❌ Erro ao fechar conexão: " + e.getMessage());
            }
        }
    }
}