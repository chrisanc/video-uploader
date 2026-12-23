# Video Uploader • System Design

`Christian Sanchez • Computer Engineering`

This codebase describes step by step how to implement a backend for a YouTube-alike video uploader. In order to understand the concepts, architecture and code you must understand about the core of `Java`, `Spring` and `Relational Databases`. Anyway, I'll try to explain the best I can so everyone understand the underlying architecture on a big system like this on the modern days.

YouTube is often a understimated system because the simplicity it offers makes it look simple to create, but it's definitely not like that. This kind of platforms must handle video resolutions, accounts and their security, comments and practicity.

## Content

- [**Definition of entities**](#definition-of-entities)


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