package dao;

import java.util.ArrayList;
import java.util.List;
import model.FornecedorModel;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;

public class FornecedorDao implements GenericDao<FornecedorModel> {

    @Override
    public void incluir(FornecedorModel objModel) throws Exception {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction t = session.beginTransaction();

            // Save Pessoa first to get generated ID
            if (objModel.getPessoa() != null) {
                session.persist(objModel.getPessoa());
                session.flush(); // Force the insert to get the generated ID
                objModel.setPes_codigo(objModel.getPessoa().getPes_codigo());
            }

            // Garante que o ID seja nulo para nova inserção
            objModel.setFor_codigo(0);

            session.persist(objModel);
            t.commit();
        }
    }

    @Override
    public void alterar(FornecedorModel objModel) throws Exception {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction t = session.beginTransaction();
            
            // Update Pessoa first if it exists
            if (objModel.getPessoa() != null) {
                session.merge(objModel.getPessoa());
            }
            
            session.merge(objModel); // Mudar persist para merge para atualização
            t.commit();
        }
    }

    @Override
    public ArrayList<FornecedorModel> consultar(String filtro) {
        String hql = "from " + FornecedorModel.class.getName();
        if (filtro != null && !filtro.trim().isEmpty()) {
            hql += " " + filtro;
        }

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Removida transação desnecessária para operação de leitura
            List<FornecedorModel> resultList = session.createQuery(hql, FornecedorModel.class).getResultList();
            return new ArrayList<>(resultList);
        }
    }

    @Override
    public void excluir(FornecedorModel objModel) throws Exception {
    try (Session session = HibernateUtil.getSessionFactory().openSession()) {
        Transaction t = session.beginTransaction();
        
        // Para garantir que o objeto está no contexto de persistência
        FornecedorModel managedEntity = session.merge(objModel);
        session.remove(managedEntity);
        
        t.commit();
    }
    }

    @Override
    public FornecedorModel get(Integer id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        return (FornecedorModel) session.getReference(FornecedorModel.class, id);
    }
}
