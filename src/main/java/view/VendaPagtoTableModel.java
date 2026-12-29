package view;

import java.util.ArrayList;
import javax.swing.table.AbstractTableModel;
import model.VendaPagtoModel;

public class VendaPagtoTableModel extends AbstractTableModel {

    private ArrayList<VendaPagtoModel> linhas;
    String[] colunas = {"Código", "Venda", "Forma Pagamento", "Valor"};

    public VendaPagtoTableModel(ArrayList<VendaPagtoModel> lista) {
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
        VendaPagtoModel objModel = (VendaPagtoModel) linhas.get(row);
        switch (col) {
            case 0:
                return objModel.getVdp_codigo();
            case 1:
                return objModel.getVda_codigo();
            case 2:
                return objModel.getFormaPagto() != null ? objModel.getFormaPagto().getFpg_nome() : "";
            case 3:
                return objModel.getVdp_valor();               
            default:
                return null;
        }
    }

    //Adicionamos várias linhas na tabela de uma vez, recebendo um List de VendaPagtoModel
    public void addLista(ArrayList<VendaPagtoModel> lstModel) {
        int tamanhoAntigo = getRowCount();

        //Adiciona os pagamentos de vendas
        linhas.addAll(lstModel);

        //Aqui reportamos a mudança para o JTable, assim ele pode se redesenhar, para visualizarmos a alteração
        fireTableRowsInserted(tamanhoAntigo, getRowCount() - 1);
    }
}
