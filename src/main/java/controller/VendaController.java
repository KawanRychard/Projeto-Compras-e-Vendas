package controller;

import dao.VendaDao;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import model.VendaModel;
import relatorios.VendaRelatorio;

public class VendaController implements GenericController<VendaModel> {

    VendaDao vendadao;

    public VendaController() {
        vendadao = new VendaDao();
    }

    @Override
    public void incluir(VendaModel obj) throws Exception {
        vendadao.incluir(obj);
    }

    @Override
    public void alterar(VendaModel obj) throws Exception {
        vendadao.alterar(obj);
    }

    @Override
    public void excluir(VendaModel obj) throws Exception {
        vendadao.excluir(obj);
    }

    @Override
    public ArrayList<VendaModel> consultar(String filtro) {
        return vendadao.consultar(filtro);
    }

    @Override
    public void gravar(VendaModel obj, String operacao) throws Exception {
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
            VendaRelatorio relatorio = new VendaRelatorio();

            Map<String, Object> parametros = new HashMap<>();

            // Adicione parâmetros necessários se houver
            // parametros.put("PARAMETRO_EXEMPLO", "valor");
            List<VendaModel> dados = consultar("");

            relatorio.gerarRelatorio(dados);

        } catch (Exception ex) {
            retorno = ex;
            ex.printStackTrace(); // Para debug
        }

        return retorno;
    }

}
