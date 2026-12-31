# Video Uploader • System Design

`Christian Sanchez • Computer Engineering`

This codebase describes step by step how to implement a backend for a YouTube-alike video uploader. In order to understand the concepts, architecture and code you must understand about the core of `Java`, `Spring` and `Relational Databases`. Anyway, I'll try to explain the best I can so everyone understand the underlying architecture on a big system like this on the modern days.

YouTube is often a understimated system because the simplicity it offers makes it look simple to create, but it's definitely not like that. This kind of platforms must handle video resolutions, accounts and their security, comments and practicity.

## Content

- [**Definition of entities**](#definition-of-entities)

- [**Docker strategy**](#docker-strategy)
    - [**Services**](#services)
    - [**Multistage building**](#multistage-building)
    - [**Secrets**](#docker-secrets)

- [**Learning notes**](#learning-notes)
    - [**Repositories**](#repositories)
    - [**Service method configuration**](#service-method-configuration)
    - [**Endpoint design**](#endpoint-design)
    - [**Exception handling**](#exception-handling)
    - [**UUIDv4 usage and why**](#uuidv4-usage-and-why)
    - [**Constructor encapsulation level**](#constructor-encapsulation-level)
    - [**`Configuration` class and beans**](#configuration-class-and-beans)


## Definition of entities
The entities we'll use to define the system will be:

-   <table>
    <tr><td><b>Name</td><td><b>Datatype</td></tr>
    <tr><td colspan="2" style="text-align: center"><b>User</td></tr>
    <tr><td>id</td><td><b>UUID</td></tr>
    <tr><td>email</td><td><b>text</td></tr>
    <tr><td>username</td><td><b>text</td></tr>
    <tr><td>name</td><td><b>text</td></tr>
    <tr><td>subscribers</td><td><b>uint</td></tr>
    <tr><td>total_videos</td><td><b>uint</td></tr>
    </table>


-   <table>
    <tr><td><b>Name</td><td><b>Datatype</td></tr>
    <tr><td colspan="2" style="text-align: center"><b>Video</td></tr>
    <tr><td>id</td><td><b>UUID</td></tr>
    <tr><td>title</td><td><b>text</td></tr>
    <tr><td>description</td><td><b>text</td></tr>
    <tr><td>link</td><td><b>text</td></tr>
    <tr><td>likes</td><td><b>uint</td></tr>
    <tr><td>dislikes</td><td><b>uint</td></tr>
    <tr><td>views</td><td><b>uint</td></tr>
    <tr><td>user_id</td><td><b>text</td></tr>
    </table>


## Docker strategy

In order to keep all the project pieces together from the start and to understand every command better, we started to dockerize the project in the early stages.

### Services

For this project, I've had to create 4 different services (at the moment) to make them work together:

1. *Database*: Using a Postgres15 image, this module job is to store relational data via Spring JPA backend.
2. *Backend*: Using Java 21 and Spring, a enterprise-level backend with the best practices I know. Depends on the *database* and *localstack*.
3. *Testing*: Using H2 (a in-memory database), this module job is to test out my functionalities. Depends on *localstack*.
4. *Localstack*: AWS emulator for S3 buckets.

### Multistage building

On the `Dockerfile` we can see I wrote two different `FROM` statements with different steps on each one. This is a common strategy for image optimization called **Multistage building**.

This strategy allows developers to write and build the application in layers and keeping just enough things to make it work on the final container. In my case, the first layer (*builder*) is the one to compile the whole project and, the second layer (*executor*) copies the required scripts and data from the *buidler* and runs it.

### Docker Secrets

A *secret* in Docker is very similar to the usage of a `.env` file to define environment variables but in a safe way for containers.

If you use a .env to load your variables and run the project it'll run, but `docker inspect` might show them in plain text if someone gets in your system. To avoid this, I used `docker secrets` because docker encrypts the data and the attacker will be able to see garbage.

The only problem I've got with this approach is that *you need to create a file per secret*, as there's no way to read multiple secrets from one single file (unlike `.env` files) without manual parsing. Also, I had to create some `.sh` files and put them as `ENTRYPOINT` on both `Dockerfile` because I had to manually load the environment vars from the secret files, but at least they're safe from attacks.

## Learning notes

### Repositories

If you look into `domain/repositories/`, you'll see I didn't implement `JpaRepository` directly on the entity repositories (e.g. `UserRepository`) and that's because there's multiple kind of repositories.

I used a technique where you define intermediate repositories to use the DRY pattern (Don't Repeat Yourself) and define reusable methods for all across my entities. This intermediate repositories must be annotated with the `@NoRepositoryBean` so Spring doesn't try to instanciate them (as they're intermediate and doesn't have a datatype defined yet, just generics).

```java
@NoRepositoryBean
public interface ReadOnlyRepository<T, ID> extends Repository<T, ID> {}

@NoRepositoryBean
public interface BaseRepository<T, ID> extends ReadOnlyRepository<T, ID> {}

// This one will be the only instanciated by Spring
public interface UserRepository extends BaseRepository<User, String> {}
```

On the base repositories we can define the reusable methods, as Spring will be able to instanciate and make them usable for us using its proxy.

We are using `Repository<T, ID>` instead of `JpaRepository<T, ID>` because we'll only have available the methods we define and nothing else. I do this because most of the time you don't need the methods the `JpaRepository` gives you, as you write your own custom methods.

*Note: The method signing on the interfaces must be equal to any method on the `CrudRepository`, `JpaRepository`, etc... or it won't work.*

This is very useful to reduce loads on the real Spring instances and avoid layer 8 mistakes when writing code. We make sure of just exposing what should be exposed.


### Service method configuration

One of my biggest doubts while implementing each function was on which repository/service do I write the functions when two or more entities work together.

A real example would be when I was implementing the `/users/{id}/videos` endpoint, which is related to two different entities. I solved this by creating a mental rule: I must write it down on the entity I'm returning (Video, in this case) but making both services work together (if needed).


### Endpoint design

The rules I defined for the API design were based on the RESTful standard:

- *Every endpoint must be a noun*: There shouldn't be `/user` but `/users`, for example.

- *Every endpoint must be maximum of depth 2*: A valid endpoint would be `/users/{id}/movies` but `/users/{id}/movies/{movieId}/reviews/{reviewId}`. If you want the reviews, it would be better to expose a single endpoint `/reviews/{id}` and filter by query params.

- *Use of *kebab-case* in minus*

If a given value changes which entity you look at, it must be a *PathVariable*. On the other hand, if it's optional, combinable or a search/pagination criteria it must be a *QueryParam*.

Also, we are using `ResponseEntity<T>` as a default for responses, as it's cleaner to work with and set up HTTP codes and customizations instead of working with `HttpServletResponse`.


### Exception handling

To successfully handle the exceptions without having a mess, we'll centralize their management.

The annotation `@RestControllerAdvice` allows us to define methods to handle exceptions (a *global exception handler*) via `@ExceptionHandler`.

```java
@RestControllerAdvice
public class ControllerExceptionHandler {
  @ExceptionHandler(value = {ResourceNotFoundException.class, CertainException.class})
  @ResponseStatus(value = HttpStatus.NOT_FOUND)
  public ErrorMessage resourceNotFoundException(ResourceNotFoundException ex, WebRequest request) {
    ErrorMessage message = new ErrorMessage(
        status,
        date,
        ex.getMessage(),
        description);
    
    return message;
  }
}
```
*Source: https://www.bezkoder.com/spring-boot-restcontrolleradvice/*

On each method, we define which thrown exception this will intercept to define the global behaviour we need.

The standard is for this methods to return `ProblemDetail` as it is very customizable.

Also, the annotation `@ResponseStatus` forces us to details which HTTP code is the one this exception corresponds.


### UUIDv4 usage and why

As you know, every endpoint returning a List must be controlled on the quantity of elements it contains so our application doesn't explode. For this, I used *cursor pagination*.

But there was a problem: *cursor pagination* only works on sorteable, unique values and the `UUIDv4` is just a random number. There was two possible solutions I came with:

- **UUIDv7**: This new UUID version adds a timestamp on its value, making it enough for the pagination. The problem was with my testing module, as it uses H2 (which doesn't have the support/syntax for `UUIDv7`) and not Postgres 18.

- **UUIDv4 and `createdAt` field**: This solution was the best one. It adds the `createdAt` field to the entity so it already contains an unique value to which we can perform the pagination but it has a slight problem: more than one registry can contain the same value there so the pagination WON'T work at all. To solve this efficiently, I defined a *tiebreaker* with a *compound cursor* using `createdAt` and `id` (indexing them as well for performance).


### Constructor encapsulation level

While working on the base `save` method for the `Video` entity, I came across a problem: I didn't had an empty constructor defined. This is a problem because, wehn overriding the default empty constructor, then I must explicitely define one for JPA to work. I solved this by adding the `AllArgsConstructor` and `NoArgsConstructor` annotations.

When I finally added them, I wondered about their encapsulation levels and their safety on the code because their default is `public` and that's a severe code safety problem as anyone could freely instanciate my entities the way they wanted. So, to avoid this, I encapsulated them as `protected` methods, so the only way to instanciate my objects is with the `Builders`.


### Configuration class and beans

While working on the S3 bucket definition and instanciation I came across multiple doubts, but the most interesting one was about the `@Configuration` and `@Bean` annotations, as I wanted to fully understand how this works behind the magic annotation.

The `@Configuration` defines the annotated class contains beans the IoC (ApplicationContext) must manage itself. Spring executes all the `@Bean` annotated methods and saves the instance on the container (as a singleton by default) to inject it when requested.

```java
@Configuration
public class AppConfig {
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(12);
    }

    @Bean
    public Clock systemClock() {
        return Clock.systemUTC();
    }
}
```

And, on the services/components:

```java
@Service
public class Service {
    private final PasswordEncoder passwordEncoder;

    public Service(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }
}
```

This results great for configuration definition, where you need to centralize this logics and run them once.

There's more useful complementary annotations such as `@Profile` or `@Primary`, but I won't write this down yet. 