package ma.est.sportflow.entity;
import jakarta.persistence.*;
@Entity @Table(name="users") public class User {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
public String name;
public String email;
public String password;
public String role;
}
