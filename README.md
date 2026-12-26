# Quora Backend

This is the backend of a question-and-answer app like Quora, built with Java and Spring Boot. Users can post questions, answer them, comment on answers and reply to comments. A user can also follow tags and get a feed of questions with those tags.

It is a backend only, so there are no web pages. You call it with `curl` or Postman.

## What it does

- **Users:** create, read and delete users. Passwords are hashed with BCrypt and are never sent back in a response.
- **Questions and tags:** a question can have many tags, and a tag can be on many questions.
- **Answers, comments and replies:** a comment belongs to an answer. A reply is a comment with a parent comment.
- **Feed:** a user follows tags and gets the questions that have at least one of them, newest first.
- **Pages:** lists of questions, answers and comments, and the feed, are returned one page at a time.
- **Safe deletes:** deleting a question also deletes its answers and comments. Deleting a comment also deletes its replies. Deleting a user keeps their questions and answers, but without an author.

**Tech:** Java 26, Spring Boot 4, Spring Data JPA (Hibernate), MySQL 8, BCrypt from Spring Security, Lombok, Gradle.

## How the code is organised

A request goes through three layers:

```mermaid
flowchart LR
    C[Client] -->|JSON| Controller
    Controller --> Service
    Service --> Repository
    Repository --> MySQL[(MySQL)]
```

| Folder | Job |
|---|---|
| `Controllers` | Receives the HTTP request and sends the response |
| `services` | Holds the logic, such as hashing a password or building the feed |
| `repositories` | Reads and writes the database with Spring Data JPA |
| `Models` | The database tables as Java classes |
| `dtos` | The JSON that goes in and out. This keeps fields like the password out of responses |

This is how the main tables are linked:

```mermaid
erDiagram
    USER |o--o{ QUESTION : asks
    USER |o--o{ ANSWER : writes
    USER }o--o{ TAG : follows
    QUESTION }o--o{ TAG : has
    QUESTION ||--o{ ANSWER : has
    ANSWER ||--o{ COMMENT : has
    COMMENT |o--o{ COMMENT : "has replies"
```

## Run it

You need [Java 26 (JDK)](https://adoptium.net/temurin/releases/?version=26) and [Docker Desktop](https://www.docker.com/products/docker-desktop/). Docker is only used for MySQL.

**1. Get the code**

```
git clone https://github.com/sahil95A/Quora-backend.git
cd Quora-backend
```

**2. Start MySQL**

```
docker run --name quora-mysql -e "MYSQL_ROOT_PASSWORD=sahil#123" -e MYSQL_DATABASE=quora_db_local -p 3306:3306 -d mysql:8
```

Wait about 30 seconds the first time, while MySQL sets itself up.

**3. Start the app**

On Windows:

```
.\gradlew.bat bootRun
```

On macOS or Linux:

```
sh gradlew bootRun
```

The app is ready when you see `Started QuoraAppCloneApplication`. It runs on `http://localhost:8080` and creates the tables by itself.

- If you already have MySQL on port 3306, skip step 2. Create a database called `quora_db_local`, and put your own username and password in `src/main/resources/application.yml`.
- To stop the app, press `Ctrl + C`. To delete MySQL and all saved data, run `docker rm -f quora-mysql`.

## Demo

These commands work in Windows Command Prompt, macOS and Linux. Run them in order, in a new terminal, on an empty database.

### 1. Create two users

```
curl -i -X POST http://localhost:8080/api/v1/users -H "Content-Type: application/json" -d "{\"username\":\"asha\",\"password\":\"test123\"}"
curl -i -X POST http://localhost:8080/api/v1/users -H "Content-Type: application/json" -d "{\"username\":\"ravi\",\"password\":\"test123\"}"
```

Returns `{"id":1,"username":"asha"}` and `{"id":2,"username":"ravi"}`. The password is not in the response.

### 2. Create two tags

```
curl -i -X POST http://localhost:8080/api/v1/tags -H "Content-Type: application/json" -d "{\"name\":\"java\"}"
curl -i -X POST http://localhost:8080/api/v1/tags -H "Content-Type: application/json" -d "{\"name\":\"cooking\"}"
```

`java` gets id `1` and `cooking` gets id `2`.

### 3. Asha asks two questions

```
curl -i -X POST http://localhost:8080/api/v1/questions -H "Content-Type: application/json" -d "{\"title\":\"What is a Spring bean?\",\"content\":\"Please explain it simply.\",\"userId\":1,\"tagIds\":[1]}"
curl -i -X POST http://localhost:8080/api/v1/questions -H "Content-Type: application/json" -d "{\"title\":\"How do I cook rice?\",\"content\":\"It always sticks.\",\"userId\":1,\"tagIds\":[2]}"
```

The first question has the tag `java`. The second has the tag `cooking`.

### 4. Ravi follows a tag and opens his feed

```
curl -i -X POST http://localhost:8080/api/v1/users/2/followTag/1
curl -i "http://localhost:8080/api/v1/users/2/feed?page=0&size=10"
```

The first call returns `204`. The feed has only the `java` question, because Ravi does not follow `cooking`.

### 5. Answer, comment and reply

```
curl -i -X POST http://localhost:8080/api/v1/answers -H "Content-Type: application/json" -d "{\"content\":\"An object that Spring creates and manages.\",\"userId\":2,\"questionId\":1}"
curl -i -X POST http://localhost:8080/api/v1/comments -H "Content-Type: application/json" -d "{\"content\":\"Thanks, that helps.\",\"answerId\":1}"
curl -i -X POST http://localhost:8080/api/v1/comments -H "Content-Type: application/json" -d "{\"content\":\"Happy to help.\",\"answerId\":1,\"parentCommentId\":1}"
curl -i "http://localhost:8080/api/v1/comments/answer/1?page=0&size=10"
```

The last call returns both comments. The second one has `"parentCommentId":1`, so it is a reply.

### 6. Delete the question

```
curl -i -X DELETE http://localhost:8080/api/v1/questions/1
curl -i http://localhost:8080/api/v1/answers/1
```

The first call returns `204`. The second returns `404`, because the answer was deleted with its question.

## API

All addresses start with `http://localhost:8080/api/v1`. Lists marked "paged" need `?page=0&size=10` at the end.

| Method | Address | What it does |
|---|---|---|
| GET, POST | `/users` | List or create users |
| GET, DELETE | `/users/{id}` | Read or delete one user |
| POST | `/users/{userId}/followTag/{tagId}` | Follow a tag |
| GET | `/users/{userId}/feed` | Questions with the tags the user follows, newest first (paged) |
| GET, POST | `/questions` | List (paged) or create questions |
| GET, DELETE | `/questions/{id}` | Read or delete one question |
| GET, POST | `/tags` | List or create tags |
| GET, DELETE | `/tags/{id}` | Read or delete one tag |
| POST | `/answers` | Create an answer |
| GET | `/answers/question/{questionId}` | Answers to a question (paged) |
| GET, DELETE | `/answers/{id}` | Read or delete one answer |
| POST | `/comments` | Create a comment, or a reply if you send `parentCommentId` |
| GET | `/comments/answer/{answerId}` | Comments and replies on an answer (paged) |
| GET | `/comments/comment/{commentId}` | Replies to a comment (paged) |
| GET, DELETE | `/comments/{id}` | Read or delete one comment |

## How the feed works

1. The service loads the user and collects the ids of the tags they follow.
2. One query finds the questions that have any of those tags:

```java
@Query("SELECT DISTINCT q from Question q join q.tags t where t.id in :tagIds order by q.id desc")
Page<Question> findQuestionsByTags(Set<Long> tagIds, Pageable pageable);
```

- `DISTINCT` is needed because the join gives one row for each matching tag. Without it, a question with two followed tags would come back twice.
- `order by q.id desc` puts the newest questions first. It also keeps the pages stable, so a question does not move between pages when nothing has changed.

The database does the filtering and returns only one page. The other way is to load every question into Java and filter there, which gets slower as the number of questions grows.

## Known limits

- There is no login. Passwords are stored safely, but nothing checks them yet, so anyone can call any address.
- Input is not checked. Some bad requests, like a question without `tagIds`, return `500` instead of `400`. Two users can also have the same username.
- The database has tables for likes, but there is no API for them yet.
- The database password in this repository is for local use only.
- There are only two automated tests: one checks that the app starts, and one checks the feed. Both need MySQL to be running. Run the demo before the tests, because the tests use up some ids.
