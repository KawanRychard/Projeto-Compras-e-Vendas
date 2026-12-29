package view;

import java.util.ArrayList;
import javax.swing.table.AbstractTableModel;
import model.PessoaModel;

public class PessoaTableModel extends AbstractTableModel {

    private ArrayList<PessoaModel> linhas;
    String[] colunas = {"Código", "Nome", "CPF/CNPJ", "Cidade", "Telefone", "Ativo"};

    public PessoaTableModel(ArrayList<PessoaModel> lista) {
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
        PessoaModel objModel = (PessoaModel) linhas.get(row);
        switch (col) {
            case 0:
                return objModel.getPes_codigo();
            case 1:
                return objModel.getPes_nome();
            case 2:
                return objModel.getPes_cpfCnpj();
            case 3:
                return objModel.getPes_cidade();
            case 4:
                return objModel.getPes_fone1();
            case 5:
                return "1".equals(objModel.getPes_ativo()) ? "Sim" : "Não";               
            default:
                return null;
        }
    }

    //Adicionamos várias linhas na tabela de uma vez, recebendo um List de PessoaModel
    public void addLista(ArrayList<PessoaModel> lstModel) {
        int tamanhoAntigo = getRowCount();

        //Adiciona as pessoas
        linhas.addAll(lstModel);

        //Aqui reportamos a mudança para o JTable, assim ele pode se redesenhar, para visualizarmos a alteração
        fireTableRowsInserted(tamanhoAntigo, getRowCount() - 1);
    }
}
