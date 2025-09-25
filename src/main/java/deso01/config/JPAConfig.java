package deso01.config;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;

public class JPAConfig {
	public static EntityManager getEntityManager() {
        EntityManagerFactory factory = StartupListener.getEmf();
        if (factory == null) {
            throw new IllegalStateException("EntityManagerFactory is not initialized yet!");
        }
        return factory.createEntityManager();
    }
}
