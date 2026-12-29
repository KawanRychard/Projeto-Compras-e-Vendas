package view;

import java.util.ArrayList;
import javax.swing.table.AbstractTableModel;
import model.VendaProdutoModel;

public class VendaProdutoTableModel extends AbstractTableModel {

    private ArrayList<VendaProdutoModel> linhas;
    String[] colunas = {"Código", "Venda", "Produto", "Quantidade", "Preço", "Desconto", "Total"};

    public VendaProdutoTableModel(ArrayList<VendaProdutoModel> lista) {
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
        VendaProdutoModel objModel = (VendaProdutoModel) linhas.get(row);
        switch (col) {
            case 0:
                return objModel.getVep_codigo();
            case 1:
                return objModel.getVda_codigo();
            case 2:
                return objModel.getProduto() != null ? objModel.getProduto().getPro_nome() : "";
            case 3:
                return objModel.getVep_qtde();
            case 4:
                return objModel.getVep_preco();
            case 5:
                return objModel.getVep_desconto();
            case 6:
                return objModel.getVep_total();               
            default:
                return null;
        }
    }

    //Adicionamos várias linhas na tabela de uma vez, recebendo um List de VendaProdutoModel
    public void addLista(ArrayList<VendaProdutoModel> lstModel) {
        int tamanhoAntigo = getRowCount();

        //Adiciona os produtos vendidos
        linhas.addAll(lstModel);

        //Aqui reportamos a mudança para o JTable, assim ele pode se redesenhar, para visualizarmos a alteração
        fireTableRowsInserted(tamanhoAntigo, getRowCount() - 1);
    }
}
