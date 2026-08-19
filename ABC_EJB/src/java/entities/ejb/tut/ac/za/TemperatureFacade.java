/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package entities.ejb.tut.ac.za;

import ejb.ac.za.tut.Temperature;
import java.util.ArrayList;
import java.util.List;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

/**
 *
 * @author reneilwe
 */
@Stateless
public class TemperatureFacade extends AbstractFacade<Temperature> implements TemperatureFacadeLocal {

    @PersistenceContext(unitName = "ABC_EJBPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public TemperatureFacade() {
        super(Temperature.class);
    }

    @Override
    public List<Temperature> HighTemperature() {
        String qr = "SELECT t FROM Temperature t WHERE t.temperature > 38";
        Query q = em.createQuery(qr);
        List<Temperature> temp = q.getResultList();
        return temp;
    }

    @Override
    public List<Temperature> AcceptableTemperature() {
        String qr = "SELECT t FROM Temperature t WHERE t.temperature <= 38";
        Query q = em.createQuery(qr);
        List<Temperature> temp = q.getResultList();
        return temp;
    }

    @Override
    public List<Temperature> RepeatingHighRecords() {
        String qs = "SELECT t.employeeId FROM Temperature t WHERE t.temperature > 38 GROUP BY t.employeeId HAVING COUNT(t.id) > 1";
        Query q1 = em.createQuery(qs);
        List<Long> empIds = q1.getResultList();
        
        if(empIds.isEmpty()){
            return new ArrayList<>();
        }
        String qs2 = "SELECT t FROM Temperature t WHERE t.temperature > 38 AND t.employeeId IN :ids ORDER BY t.employeeId, t.creationDate";
        Query q2 = em.createQuery(qs2);
        q2.setParameter("ids", empIds);
        List<Temperature> temp = q2.getResultList();
        
        
        return temp;
    }
    
}
