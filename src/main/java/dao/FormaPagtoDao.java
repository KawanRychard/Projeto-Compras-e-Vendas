package dao;

import java.util.ArrayList;
import java.util.List;
import model.FormaPagtoModel;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;

public class FormaPagtoDao implements GenericDao<FormaPagtoModel> {

    @Override
    public void incluir(FormaPagtoModel objModel) throws Exception {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction t = session.beginTransaction();

            // Garante que o ID seja nulo para nova inserção
            objModel.setFpg_codigo(0);

            session.persist(objModel);
            t.commit();
        }
    }

    @Override
    public void alterar(FormaPagtoModel objModel) throws Exception {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction t = session.beginTransaction();
            session.merge(objModel); // Mudar persist para merge para atualização
            t.commit();
        }
    }

    @Override
    public ArrayList<FormaPagtoModel> consultar(String filtro) {
        String hql = "from " + FormaPagtoModel.class.getName();
        if (filtro != null && !filtro.trim().isEmpty()) {
            hql += " " + filtro;
        }

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Removida transação desnecessária para operação de leitura
            List<FormaPagtoModel> resultList = session.createQuery(hql, FormaPagtoModel.class).getResultList();
            return new ArrayList<>(resultList);
        }
    }

    @Override
    public void excluir(FormaPagtoModel objModel) throws Exception {
    try (Session session = HibernateUtil.getSessionFactory().openSession()) {
        Transaction t = session.beginTransaction();
        
        // Para garantir que o objeto está no contexto de persistência
        FormaPagtoModel managedEntity = session.merge(objModel);
        session.remove(managedEntity);
        
        t.commit();
    }
    }

    @Override
    public FormaPagtoModel get(Integer id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        return (FormaPagtoModel) session.getReference(FormaPagtoModel.class, id);
    }
}
