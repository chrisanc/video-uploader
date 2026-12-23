# Video Uploader • System Design

`Christian Sanchez • Computer Engineering`

This codebase describes step by step how to implement a backend for a YouTube-alike video uploader. In order to understand the concepts, architecture and code you must understand about the core of `Java`, `Spring` and `Relational Databases`. Anyway, I'll try to explain the best I can so everyone understand the underlying architecture on a big system like this on the modern days.

YouTube is often a understimated system because the simplicity it offers makes it look simple to create, but it's definitely not like that. This kind of platforms must handle video resolutions, accounts and their security, comments and practicity.

## Content

- [**Definition of entities**](#definition-of-entities)

- [**Learning notes**](#learning-notes)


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
    <tr><td>user_id</td><td><b>text</td></tr>
    </table>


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