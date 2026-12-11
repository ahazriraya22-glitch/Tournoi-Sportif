package ma.est.sportflow.entity;
import jakarta.persistence.*;
@Entity @Table(name="tournaments") public class Tournament {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
public String name;
public String sport;
public String venue;
public String startDate;
public String endDate;
public String rules;
public String format;
public int capacity;
public Long owner;
public String status;
}
