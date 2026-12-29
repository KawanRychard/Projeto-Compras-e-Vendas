package view;

import java.util.ArrayList;
import javax.swing.table.AbstractTableModel;
import model.ProdutoModel;

public class ProdutoTableModel extends AbstractTableModel {

    private ArrayList<ProdutoModel> linhas;
    String[] colunas = {"Código", "Nome", "Unidade", "Estoque", "Preço", "Ativo"};

    public ProdutoTableModel(ArrayList<ProdutoModel> lista) {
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
        ProdutoModel objModel = (ProdutoModel) linhas.get(row);
        switch (col) {
            case 0:
                return objModel.getPro_codigo();
            case 1:
                return objModel.getPro_nome();
            case 2:
                return objModel.getPro_unidade();
            case 3:
                return objModel.getPro_estoque();
            case 4:
                return objModel.getPro_preco();
            case 5:
                return objModel.getPro_ativo() == 1 ? "Sim" : "Não";               
            default:
                return null;
        }
    }

    //Adicionamos várias linhas na tabela de uma vez, recebendo um List de ProdutoModel
    public void addLista(ArrayList<ProdutoModel> lstModel) {
        int tamanhoAntigo = getRowCount();

        //Adiciona os produtos
        linhas.addAll(lstModel);

        //Aqui reportamos a mudança para o JTable, assim ele pode se redesenhar, para visualizarmos a alteração
        fireTableRowsInserted(tamanhoAntigo, getRowCount() - 1);
    }
}
