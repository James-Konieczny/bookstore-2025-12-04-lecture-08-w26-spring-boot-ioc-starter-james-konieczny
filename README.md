# CSD214 w26 Lecture 8 Starter App
- [Lecture 8...](https://docs.google.com/document/d/1DqL55GGoQbX6LO9NgkX5eCzmMfDRyoH_PEh4T4bo9QQ/edit?usp=sharing)

# Lab 6 Questions
### Part E: Reflection Questions
1. **The Vanishing Act:** In Lab 5, we had to write logic for every repository. In Lab 6, we just wrote an interface. How does Spring replace the coding?  \
<br>
   Spring reads the method name like `findByPriceLessThan` and automatically figures out the SQL for you. You don't write any loops or filters, Spring generates the code behind the scenes.  \
   Spring Data JPA uses method name parsing to automatically generate SQL queries at runtime. When you declare a method like `findByPriceLessThan(double price)`, Spring analyzes the method name – it sees `findBy` (query), `Price` (field name), LessThan (comparison operator) – and builds the JPQL/SQL query behind the scenes. This eliminates the need to write manual loops, filters, or JDBC code. The Spring IoC container then creates a proxy implementation of the interface dynamically.  \
<br>
2. **The Power of Annotations:** If you forgot @Service, what would happen?  \
<br>
   Spring wouldn't know that class is a service, so it won't create an object for it. Then when you try to use it, the app crashes with an error saying it can't find the bean.  \
   If you forget `@Service` on a service class, Spring will not create a bean for that class. Any other component (like a controller or CLI) that tries to inject that service via constructor will cause a `NoSuchBeanDefinitionException` at startup, and the application will fail to start. The annotation tells Spring’s component scanner to register the class as a managed bean in the IoC container.  \
<br>
3. **Constructor Injection vs. New:** Why is it better?  \
<br>
   With constructor injection, Spring gives you the dependencies. With `new`, you have to create them yourself. Constructor injection makes testing easier, keeps your code cleaner, and prevents null pointer errors.  
   - Decoupling: The class doesn’t know how its dependencies are created; Spring provides them.  
   - Testability: You can easily pass mock objects in unit tests via the constructor.   
   - Immutability: Dependencies can be declared `final`, ensuring they are set once at creation.   \
<br>
4. **Profiles vs. Lab 5 Menu:** Why is the Profile approach better for real-world deployment?  \
<br>
   Profiles let you switch databases (like H2 for testing, MySQL for production) without changing any code. In Lab 5 you had to manually edit things, switching from H2 (test) to MySQL (production) would require changing code or manually editing properties files each time. With profiles, you just change a setting and the same app works everywhere.
<br>
### Multiple Choice Questions

1. What does "Inversion of Control" (IoC) mean in the context of Spring Boot?  \
   B. The framework (Spring) manages the object lifecycle and dependencies instead of the developer.  \
<br>
2. Which annotation is used to tell Spring that a class is a Business Logic component?  \
   C. @Service  \
<br>
3. What happens if you have two classes that implement the same Interface and try to inject that Interface into a constructor?  \
   B. Spring throws an Ambiguous Bean exception unless you use @Qualifier.  \
<br>
4. How does Spring Data JPA know how to execute  \
   B. It parses the method name and generates the SQL query automatically.  \
<br>
5. Which annotation is the "parent" of @Service and @Repository?  \
   C. @Component  \
<br>
6. What is "Constructor Injection"?  \
   B. Defining dependencies in the constructor so Spring can provide them automatically.  \
<br>
7. In `application-dev.properties`, what does "dev" represent?  \
   B. A Spring Profile.  \
<br>
8. When using `@GeneratedValue(strategy = GenerationType.IDENTITY)`, what is the `Long` in `JpaRepository<ProductEntity, Long>`?  \
   B. The data type of the Entity's Primary Key (@Id).  \
<br>
9. Why is `@Transactional` important on a method that saves to multiple repositories?  \
   B. It ensures that if one database operation fails, the entire transaction is rolled back.  \
<br>
10. What is the Spring "Bean"?  \
    B. An object that is instantiated, assembled, and managed by the Spring IoC container.  \
<br>
11. Which annotation includes `@ComponentScan`, `@EnableAutoConfiguration`, and `@Configuration`?  \
    B. @SpringBootApplication  \
<br>
12. To use an H2 database for testing and MySQL for production, how many `application-*.properties` files do you need?  \
    A. Two  \
<br>
13. What interface do you implement to make a class run immediately after the Spring container starts?  \
    B. CommandLineRunner  \
<br>
14. What does the `@Repository` annotation indicate?  \
    A. This class handles Data Access logic.  \
<br>
15. If class A requires class B, and class B requires class A, what happens in Spring?  \
    B. A "Circular Dependency" error occurs at startup.  \
<br>
16. Which Maven dependency provides the `@Entity`, `@Id`, and `JpaRepository`?
    B. spring-boot-starter-data-jpa
<br>
17. How do you activate the "prod" profile from the command line?  \
    A. mvn spring-boot:run -Dspring-boot.run.profiles=prod  \
<br>
18. What is the main benefit of "Loose Coupling"?  \
    B. You can change one part of the system (like the DB) without breaking other parts (like the UI).  \
<br>
19. What does `@GeneratedValue(strategy = GenerationType.IDENTITY)` do?  \
    B. Tells the database to automatically increment the Primary Key ID.  \
<br>
20. In Spring Boot, who is the "Assembler"?  \
    B. The ApplicationContext (IoC Container). 