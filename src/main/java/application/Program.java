package application;

import domain.entities.Person;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Program {

	public static void main(String[] args) {

		Person p1 = new Person(null, "Gustavo Santos", "gustavo@mail.com");
		Person p2 = new Person(null, "Mário Silva", "mario@mail.com");
		Person p3 = new Person(null, "Amanda Soares", "amanda@mail.com");

		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("exemplo-jpa");
		EntityManager entityManager = entityManagerFactory.createEntityManager();

		entityManager.getTransaction().begin();
		entityManager.persist(p1);
		entityManager.persist(p2);
		entityManager.persist(p3);
		entityManager.getTransaction().commit();

		System.out.println("End!");
	}

}
