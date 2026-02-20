package application;

import java.util.Scanner;

import domain.entities.Person;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Program {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("exemplo-jpa");
		EntityManager entityManager = entityManagerFactory.createEntityManager();

		System.out.print("Enter the person's ID to display their data: ");
		int personId = scanner.nextInt();

		Person person = entityManager.find(Person.class, personId);

		System.out.println(person);

		System.out.println("End!");

		entityManager.close();
		entityManagerFactory.close();
		scanner.close();
	}
}
