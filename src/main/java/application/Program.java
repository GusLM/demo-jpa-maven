package application;

import java.util.Scanner;

import domain.entities.Person;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Program {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		// Creates the EntityManagerFactory based on the persistence-unit name
		// defined in persistence.xml ("exemplo-jpa").
		// This object is heavyweight and should usually be created once per
		// application.
		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("exemplo-jpa");

		// Creates an EntityManager from the factory.
		// The EntityManager is responsible for managing entity lifecycle
		// and executing database operations within a persistence context.
		EntityManager entityManager = entityManagerFactory.createEntityManager();

		// Requests the user to inform the ID of the entity (Person) to be removed.
		System.out.print("Enter the person's ID to display their data: ");
		int personId = scanner.nextInt();

		// Uses the find() method to retrieve a managed entity instance
		// from the database by its primary key.
		// If no record is found, this method returns null.
		Person person = entityManager.find(Person.class, personId);

		// Starts a transaction.
		// In JPA, any operation that modifies the database (INSERT, UPDATE, DELETE)
		// must be executed inside a transaction.
		entityManager.getTransaction().begin();

		// Removes the entity from the database.
		// The entity must be managed (attached to the persistence context)
		// for remove() to work properly.
		entityManager.remove(person);

		// Commits the transaction, making the DELETE operation permanent in the
		// database.
		entityManager.getTransaction().commit();

		// Simple confirmation message.
		System.out.println("End!");

		// Closes the EntityManager, releasing database resources.
		// After this point, the persistence context is no longer usable.
		entityManager.close();

		// Closes the EntityManagerFactory.
		// This should be done when the application is shutting down.
		entityManagerFactory.close();
		scanner.close();
	}
}
