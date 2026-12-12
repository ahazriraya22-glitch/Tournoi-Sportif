package ma.est.sportflow.service;
import jakarta.persistence.EntityManager;
import ma.est.sportflow.entity.*;
import org.mindrot.jbcrypt.BCrypt;
public final class Demo {
 private static User user(EntityManager e,String name,String role){User u=new User();u.name=name;u.email=role.toLowerCase(java.util.Locale.ROOT)+"@tournoi.local";u.role=role;u.password=BCrypt.hashpw("TournoiDemo2026!",BCrypt.gensalt());e.persist(u);return u;}
 public static void seed(EntityManager e){if(e.createQuery("select count(t) from Tournament t",Long.class).getSingleResult()!=0)return;User org=user(e,"Organisateur démo","ORGANIZER"), coach=user(e,"Coach démo","COACH"),ref=user(e,"Arbitre démo","REFEREE"),player=user(e,"Joueur démo","PLAYER");Tournament t=new Tournament();t.name="Coupe universitaire";t.sport="Football";t.venue="Complexe sportif";t.startDate="2027-01-10";t.endDate="2027-01-30";t.rules="Victoire 3 points, nul 1 point";t.capacity=8;t.format="LEAGUE";t.status="APPROVED";t.owner=org.id;e.persist(t);for(String name:new String[]{"Atlas FC","Olympique","Étoile","Union Sportive"}){Team x=new Team();x.name=name;x.coach=coach.id;x.tournament=t.id;x.status="APPROVED";e.persist(x);Player p=new Player();p.name=name+" - Capitaine";p.team=x.id;if(name.equals("Atlas FC"))p.userId=player.id;e.persist(p);}Competition.generate(e,t);int i=0;for(Game g:e.createQuery("from Game where tournament=:t order by id",Game.class).setParameter("t",t.id).getResultList()){g.referee=ref.id;g.venue="Terrain A";g.schedule="2027-01-"+(10+i)+"T15:00";if(i++<2){g.homeScore=2;g.awayScore=1;g.status="FINAL";}}}
}
