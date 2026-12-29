package dao;

import java.util.ArrayList;
import java.util.List;
import model.CompraProdutoModel;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;

public class CompraProdutoDao implements GenericDao<CompraProdutoModel> {

    @Override
    public void incluir(CompraProdutoModel objModel) throws Exception {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction t = session.beginTransaction();

            // Garante que o ID seja nulo para nova inserção
            objModel.setCpp_codigo(0);

            session.persist(objModel);
            t.commit();
        }
    }

    @Override
    public void alterar(CompraProdutoModel objModel) throws Exception {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction t = session.beginTransaction();
            session.merge(objModel); // Mudar persist para merge para atualização
            t.commit();
        }
    }

    @Override
    public ArrayList<CompraProdutoModel> consultar(String filtro) {
        String hql = "from " + CompraProdutoModel.class.getName();
        if (filtro != null && !filtro.trim().isEmpty()) {
            hql += " " + filtro;
        }

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Removida transação desnecessária para operação de leitura
            List<CompraProdutoModel> resultList = session.createQuery(hql, CompraProdutoModel.class).getResultList();
            return new ArrayList<>(resultList);
        }
    }

    @Override
    public void excluir(CompraProdutoModel objModel) throws Exception {
    try (Session session = HibernateUtil.getSessionFactory().openSession()) {
        Transaction t = session.beginTransaction();
        
        // Para garantir que o objeto está no contexto de persistência
        CompraProdutoModel managedEntity = session.merge(objModel);
        session.remove(managedEntity);
        
        t.commit();
    }
    }

    @Override
    public CompraProdutoModel get(Integer id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        return (CompraProdutoModel) session.getReference(CompraProdutoModel.class, id);
    }
}
