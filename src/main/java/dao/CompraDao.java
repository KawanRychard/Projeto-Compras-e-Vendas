package dao;

import java.util.ArrayList;
import java.util.List;
import model.CompraModel;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;

public class CompraDao implements GenericDao<CompraModel> {

    @Override
    public void incluir(CompraModel objModel) throws Exception {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction t = session.beginTransaction();

            // Garante que o ID seja nulo para nova inserção
            objModel.setCpr_codigo(0);

            session.persist(objModel);
            t.commit();
        }
    }

    @Override
    public void alterar(CompraModel objModel) throws Exception {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction t = session.beginTransaction();
            session.merge(objModel); // Mudar persist para merge para atualização
            t.commit();
        }
    }

    @Override
    public ArrayList<CompraModel> consultar(String filtro) {
        String hql = "from " + CompraModel.class.getName();
        if (filtro != null && !filtro.trim().isEmpty()) {
            hql += " " + filtro;
        }

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Removida transação desnecessária para operação de leitura
            List<CompraModel> resultList = session.createQuery(hql, CompraModel.class).getResultList();
            return new ArrayList<>(resultList);
        }
    }

    @Override
    public void excluir(CompraModel objModel) throws Exception {
    try (Session session = HibernateUtil.getSessionFactory().openSession()) {
        Transaction t = session.beginTransaction();
        
        // Para garantir que o objeto está no contexto de persistência
        CompraModel managedEntity = session.merge(objModel);
        session.remove(managedEntity);
        
        t.commit();
    }
    }

    @Override
    public CompraModel get(Integer id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        return (CompraModel) session.getReference(CompraModel.class, id);
    }
}
