package controller;

import dao.ClienteDao;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import model.ClienteModel;
import relatorios.ClienteRelatorio;

public class ClienteController implements GenericController<ClienteModel> {

    ClienteDao clientedao;

    public ClienteController() {
        clientedao = new ClienteDao();
    }

    @Override
    public void incluir(ClienteModel obj) throws Exception {
        clientedao.incluir(obj);
    }

    @Override
    public void alterar(ClienteModel obj) throws Exception {
        clientedao.alterar(obj);
    }

    @Override
    public void excluir(ClienteModel obj) throws Exception {
        clientedao.excluir(obj);
    }

    @Override
    public ArrayList<ClienteModel> consultar(String filtro) {
        return clientedao.consultar(filtro);
    }

    @Override
    public void gravar(ClienteModel obj, String operacao) throws Exception {
        if (operacao.equals("incluir")) {
            incluir(obj);
        } else {
            alterar(obj);
        }
    }

    @Override
    public Exception imprimir() {
        Exception retorno = null;
        try {
            ClienteRelatorio relatorio = new ClienteRelatorio();

            Map<String, Object> parametros = new HashMap<>();

            // Adicione parâmetros necessários se houver
            // parametros.put("PARAMETRO_EXEMPLO", "valor");
            List<ClienteModel> dados = consultar("");

            relatorio.gerarRelatorio(dados);

        } catch (Exception ex) {
            retorno = ex;
            ex.printStackTrace(); // Para debug
        }

        return retorno;
    }

}
