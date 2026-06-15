# IOCProj18-SpringBeanScopes
This project explores two major architectural concepts: Spring Bean Scopes (Singleton vs. Prototype) and the Strategy Design Pattern managed via dependency injection. It also compares Spring's management of a class with a standard Java Singleton pattern.  1. Core Architecture &amp; Component Roles..


Spring Boot/Spring Core project (IOCProj18-SpringBeanScopes).

This project explores two major architectural concepts: Spring Bean Scopes (Singleton vs. Prototype) and the Strategy Design Pattern managed via dependency injection. It also compares Spring's management of a class with a standard Java Singleton pattern.

1. Core Architecture & Component Roles
The project structure can be broken down into a layered architecture with specific roles for each class:

The Target Component (Flipkart.java)
Role: Acts as the main service class managing customer orders.

Configuration: Marked with @Component("fpkt") and explicitly scoped as @Scope("singleton").

Mechanism: It relies on a helper object (Courier) to deliver the package. This dependency is injected automatically using @Autowired on the private field.

The Dependent Components (Courier Ecosystem)
Interface (Courier.java): Defines the contract method deliver(int oid).

Implementations (BlueDart, DHL, DTDC): Concrete delivery mechanisms marked with @Component.

Ambiguity Resolution: Because multiple beans implement Courier, Spring wouldn't know which one to pick. Your project solves this by adding @Primary to BlueDart.java. This tells Spring: "If someone asks for a Courier, give them BlueDart by default."

<bean id="p1" class="com.nt.ston.Printer" factory-method="getInstance" scope="prototype"/>

[Start Test App] 
       │
       ▼
[Initialize FileSystemXmlApplicationContext] 
       │
       ├─► Scans "com.nt.sbeans" via <context:component-scan>
       ├─► Instantiates 'Flipkart' (Singleton)
       └─► Injects 'BlueDart' into Flipkart (due to @Primary)
       │
       ▼
[Client requests "fpkt" and "fpkt1"]
       │
       ├─► Both variables point to the SAME instance
       └─► Output: "fpkt == fpkt1 :-> true" (Same hashcodes)
       │
       ▼
[Invoke Shopping Method]
       │
       └─► Calculates total price ──► Calls blueDart.deliver() ──► Prints Result

       Expected Console Output Highlights
Instantiation logs: You will see constructor prints (Flipkart 0 param Constructor... and BlueDart : 0 Param Constructor) right when the container starts up.

Equality check: fpkt == fpkt1 :-> true because they share the singleton scope.

Delivery message: The text will specifically mention using BlueDart Courier Service because of the @Primary annotation priority.


