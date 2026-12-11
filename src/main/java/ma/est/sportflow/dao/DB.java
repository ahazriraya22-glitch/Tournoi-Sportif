package ma.est.sportflow.dao;
import jakarta.persistence.*;
import java.util.*;
import java.util.function.*;
import java.nio.file.*;
import ma.est.sportflow.entity.User;
import org.mindrot.jbcrypt.BCrypt;
public final class DB {
 private static EntityManagerFactory factory;
 private static synchronized EntityManagerFactory factory() {
  if(factory!=null && factory.isOpen()) return factory;
  String url=System.getenv("SF_DB_URL");
  boolean local=!"mysql".equalsIgnoreCase(System.getenv("SF_DB_MODE"));
  if(local) {
   Path dir=Path.of(System.getProperty("user.home"),".tournoi-sportif");
   try { Files.createDirectories(dir); } catch(java.io.IOException ex){throw new IllegalStateException(ex);}
   url="jdbc:h2:file:"+dir.resolve("sportflow").toAbsolutePath().toString().replace('\\','/')+";MODE=MySQL";
  }
  if(!local && (url==null || url.isBlank())) throw new IllegalStateException("SF_DB_URL requis en mode MySQL");
  var props=new HashMap<String,Object>();
  props.put("jakarta.persistence.jdbc.url",url);
  props.put("jakarta.persistence.jdbc.driver",local?"org.h2.Driver":"com.mysql.cj.jdbc.Driver");
  props.put("jakarta.persistence.jdbc.user",local?"sa":System.getenv().getOrDefault("SF_DB_USER","sportapp"));
  props.put("jakarta.persistence.jdbc.password",local?"":System.getenv().getOrDefault("SF_DB_PASSWORD",""));
  EntityManagerFactory candidate=Persistence.createEntityManagerFactory("sportflow",props);
  try {
   if(local) {
    var e=candidate.createEntityManager();
    try { e.getTransaction().begin();
     if(e.createQuery("select count(u) from User u",Long.class).getSingleResult()==0L) {
      User u=new User();u.name="Administrateur local";u.email="admin@tournoi.local";u.role="ADMIN";u.password=BCrypt.hashpw("TournoiDemo2026!",BCrypt.gensalt());e.persist(u);
      ma.est.sportflow.service.Demo.seed(e);
     }
     e.getTransaction().commit();
    } finally { if(e.getTransaction().isActive())e.getTransaction().rollback();e.close(); }
   }
   factory=candidate;return factory;
  } catch(RuntimeException ex){candidate.close();throw ex;}
 }
 public static synchronized void close(){if(factory!=null){factory.close();factory=null;}}
 public static <T> T tx(Function<EntityManager,T> f){var e=factory().createEntityManager();try{e.getTransaction().begin();T x=f.apply(e);e.getTransaction().commit();return x;}catch(RuntimeException x){if(e.getTransaction().isActive())e.getTransaction().rollback();throw x;}finally{e.close();}}
 public static <T> List<T> all(Class<T> c){return tx(e->e.createQuery("from "+c.getSimpleName(),c).getResultList());}
}
