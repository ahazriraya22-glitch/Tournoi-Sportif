package ma.est.sportflow.entity;
import jakarta.persistence.*;
@Entity @Table(name="games") public class Game {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
public Long tournament;
public Long home;
public Long away;
public Long referee;
public String venue;
public String schedule;
public int stage;
public int groupNo;
public Integer homeScore;
public Integer awayScore;
public String status;
}
