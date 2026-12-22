# System Design step by step

This file describes the system design of the file uploader step by step within the path we'll follow to get this done.

## Index

- [User requirements](#user-requirements)

    - [Functional](#functional)

    - [Non-functional](#non-functional)

- [Core entities](#core-entities)

- [API Definition]()

- [Diving deep in improvements]()


## User requirements

Defining the user requirements is essential when designing a system because everything relies on what they're able to do. A user must be able to do just enough things, with core security principles done.

### Functional

The user must be able to perform the next actions:

- Upload a video

- Watch the video in multiple resolutions

- Remove a video

- Edit an uploaded video information


### Non-functional

The system must

- Upload the video without blocking the UI

- Upload the video in multiple resolutions

- Be extremely fast when updating or removing videos (< 2s).


## Core entities

The system will use a PostgreSQL database to save the information and S3 buckets for the videos.

The database entities are:

- **User**
    - ID
    - Name
    - Username
    - Email
    - Subscribers
    - TotalVideos

- **Video**:
    - Title
    - Description
    - Date
    - Likes
    - Dislikes
    - Link
    - User ID

These entities are described visually on the Figure 1:

![entities](assets/entities.png "Figure 1")