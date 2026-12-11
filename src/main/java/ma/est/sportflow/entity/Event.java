package ma.est.sportflow.entity;
import jakarta.persistence.*;
@Entity @Table(name="events") public class Event {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
public Long game;
public Long player;
public String kind;
}
