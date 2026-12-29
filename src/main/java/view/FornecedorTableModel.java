package view;

import java.util.ArrayList;
import javax.swing.table.AbstractTableModel;
import model.FornecedorModel;

public class FornecedorTableModel extends AbstractTableModel {

    private ArrayList<FornecedorModel> linhas;
    String[] colunas = {"Código", "Nome", "CPF/CNPJ", "Contato"};

    public FornecedorTableModel(ArrayList<FornecedorModel> lista) {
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
        FornecedorModel objModel = (FornecedorModel) linhas.get(row);
        switch (col) {
            case 0:
                return objModel.getFor_codigo();
            case 1:
                return objModel.getPessoa() != null ? objModel.getPessoa().getPes_nome() : "";
            case 2:
                return objModel.getPessoa() != null ? objModel.getPessoa().getPes_cpfCnpj() : "";
            case 3:
                return objModel.getFor_contato();               
            default:
                return null;
        }
    }

    //Adicionamos várias linhas na tabela de uma vez, recebendo um List de FornecedorModel
    public void addLista(ArrayList<FornecedorModel> lstModel) {
        int tamanhoAntigo = getRowCount();

        //Adiciona os fornecedores
        linhas.addAll(lstModel);

        //Aqui reportamos a mudança para o JTable, assim ele pode se redesenhar, para visualizarmos a alteração
        fireTableRowsInserted(tamanhoAntigo, getRowCount() - 1);
    }
}
