package dao;

import java.util.ArrayList;
import java.util.List;
import model.ClienteModel;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;

public class ClienteDao implements GenericDao<ClienteModel> {

    @Override
    public void incluir(ClienteModel objModel) throws Exception {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction t = session.beginTransaction();

            // Save Pessoa first to get generated ID
            if (objModel.getPessoa() != null) {
                session.persist(objModel.getPessoa());
                session.flush(); // Force the insert to get the generated ID
                objModel.setPes_codigo(objModel.getPessoa().getPes_codigo());
            }

            // Garante que o ID seja nulo para nova inserção
            objModel.setCli_codigo(0);

            session.persist(objModel);
            t.commit();
        }
    }

    @Override
    public void alterar(ClienteModel objModel) throws Exception {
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
    public ArrayList<ClienteModel> consultar(String filtro) {
        String hql = "from " + ClienteModel.class.getName();
        if (filtro != null && !filtro.trim().isEmpty()) {
            hql += " " + filtro;
        }
        hql += " order by cli_codigo";
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Removida transação desnecessária para operação de leitura
            List<ClienteModel> resultList = session.createQuery(hql, ClienteModel.class).getResultList();
            return new ArrayList<>(resultList);
        }
    }

    @Override
    public void excluir(ClienteModel objModel) throws Exception {
    try (Session session = HibernateUtil.getSessionFactory().openSession()) {
        Transaction t = session.beginTransaction();
        
        // Para garantir que o objeto está no contexto de persistência
        ClienteModel managedEntity = session.merge(objModel);
        session.remove(managedEntity);
        
        t.commit();
    }
    }

    @Override
    public ClienteModel get(Integer id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        return (ClienteModel) session.getReference(ClienteModel.class, id);
    }
}
