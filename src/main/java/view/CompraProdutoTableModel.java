package view;

import java.util.ArrayList;
import javax.swing.table.AbstractTableModel;
import model.CompraProdutoModel;

public class CompraProdutoTableModel extends AbstractTableModel {

    private ArrayList<CompraProdutoModel> linhas;
    String[] colunas = {"Código", "Compra", "Produto", "Quantidade", "Preço", "Desconto", "Total"};

    public CompraProdutoTableModel(ArrayList<CompraProdutoModel> lista) {
        linhas = lista;
    }

    //Retorna a quantidade de colunas do modelo, que no caso será fixa
    @Override
    public int getColumnCount() {
        return colunas.length;
    }

    //Retorna a quantidade de linhas atual do objeto, que no caso é o tamnho da lista
    @Override
    public int getRowCount() {
        return linhas.size();
    }

    //Retorna o nome da coluna, recebendo seu índice
    @Override
    public String getColumnName(int indiceColuna) {
        return colunas[indiceColuna];
    }

    @Override
    public Object getValueAt(int row, int col) {
        CompraProdutoModel objModel = (CompraProdutoModel) linhas.get(row);
        switch (col) {
            case 0:
                return objModel.getCpp_codigo();
            case 1:
                return objModel.getCpr_codigo();
            case 2:
                return objModel.getProduto() != null ? objModel.getProduto().getPro_nome() : "";
            case 3:
                return objModel.getCpr_qtde();
            case 4:
                return objModel.getCpr_preco();
            case 5:
                return objModel.getCpr_desconto();
            case 6:
                return objModel.getCpr_total();               
            default:
                return null;
        }
    }

    //Adicionamos várias linhas na tabela de uma vez, recebendo um List de CompraProdutoModel
    public void addLista(ArrayList<CompraProdutoModel> lstModel) {
        int tamanhoAntigo = getRowCount();

        //Adiciona os produtos comprados
        linhas.addAll(lstModel);

        //Aqui reportamos a mudança para o JTable, assim ele pode se redesenhar, para visualizarmos a alteração
        fireTableRowsInserted(tamanhoAntigo, getRowCount() - 1);
    }
}
