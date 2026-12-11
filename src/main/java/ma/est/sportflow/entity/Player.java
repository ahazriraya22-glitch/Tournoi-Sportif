package ma.est.sportflow.entity;
import jakarta.persistence.*;
@Entity @Table(name="players") public class Player {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
public String name;
public Long team;
public Long userId;
}
