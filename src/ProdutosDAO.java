import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProdutosDAO {

    // Lista todos os produtos do banco
    public List<ProdutosDTO> listarProdutos() {
        List<ProdutosDTO> lista = new ArrayList<>();
        String sql = "SELECT * FROM produtos";

        try (Connection con = new conectaDAO().connectDB();
             PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                ProdutosDTO p = new ProdutosDTO();
                p.setId(rs.getInt("id"));
                p.setNome(rs.getString("nome"));
                p.setValor(rs.getDouble("valor"));
                p.setStatus(rs.getString("status"));
                lista.add(p);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    // Marca um produto como vendido
    public void venderProduto(int idProduto) {
        String sql = "UPDATE produtos SET status = 'Vendido' WHERE id = ?";
        try (Connection con = new conectaDAO().connectDB();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setInt(1, idProduto);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Lista apenas os produtos vendidos
    public List<ProdutosDTO> listarProdutosVendidos() {
        List<ProdutosDTO> vendidos = new ArrayList<>();
        String sql = "SELECT * FROM produtos WHERE status = 'Vendido'";

        try (Connection con = new conectaDAO().connectDB();
             PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                ProdutosDTO p = new ProdutosDTO();
                p.setId(rs.getInt("id"));
                p.setNome(rs.getString("nome"));
                p.setValor(rs.getDouble("valor"));
                p.setStatus(rs.getString("status"));
                vendidos.add(p);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return vendidos;
    }
    
    public void cadastrarProduto(ProdutosDTO produto) {
    String sql = "INSERT INTO produtos (nome, valor, status) VALUES (?, ?, ?)";
    try (Connection con = new conectaDAO().connectDB();
         PreparedStatement stmt = con.prepareStatement(sql)) {

        stmt.setString(1, produto.getNome());
        stmt.setDouble(2, produto.getValor());
        stmt.setString(3, produto.getStatus());
        stmt.executeUpdate();

    } catch (SQLException e) {
        e.printStackTrace();
    }
}
}
