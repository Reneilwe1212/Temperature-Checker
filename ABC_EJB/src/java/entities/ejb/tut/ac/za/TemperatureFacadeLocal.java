/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package entities.ejb.tut.ac.za;

import ejb.ac.za.tut.Temperature;
import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author reneilwe
 */
@Local
public interface TemperatureFacadeLocal {

    void create(Temperature temperature);

    void edit(Temperature temperature);

    void remove(Temperature temperature);

    Temperature find(Object id);

    List<Temperature> findAll();

    List<Temperature> findRange(int[] range);

    int count();
    
    List<Temperature> HighTemperature();
    List<Temperature> AcceptableTemperature();
    List<Temperature> RepeatingHighRecords();
}
