package ejb.ac.za.tut;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.5.2.v20140319-rNA", date="2026-08-16T14:59:55")
@StaticMetamodel(Temperature.class)
public class Temperature_ { 

    public static volatile SingularAttribute<Temperature, String> name;
    public static volatile SingularAttribute<Temperature, Integer> temperature;
    public static volatile SingularAttribute<Temperature, String> tempOutcome;
    public static volatile SingularAttribute<Temperature, Long> employeeId;
    public static volatile SingularAttribute<Temperature, Long> id;
    public static volatile SingularAttribute<Temperature, Date> creationDate;

}