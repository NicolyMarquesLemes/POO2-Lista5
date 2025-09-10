
package ProdutoDAO;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class DAOProduto {
    private List<ProdutoDTO.Produto> listaProdutos = new ArrayList<>();

    public void salvarProduto(ProdutoDTO.Produto produto) {
        listaProdutos.add(produto);
        JOptionPane.showMessageDialog(null, "Produto cadastrado com sucesso:\n\n" + produto);
    }

    public List<ProdutoDTO.Produto> listarProdutos() {
        return listaProdutos;
    }
}
