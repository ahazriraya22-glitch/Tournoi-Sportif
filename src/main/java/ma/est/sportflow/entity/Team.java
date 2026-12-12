package ma.est.sportflow.entity;
import jakarta.persistence.*;
@Entity @Table(name="teams") public class Team {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
public String name;
public Long tournament;
public Long coach;
public String status;
}
