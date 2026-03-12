# FSAD Exam - Hibernate HQL Demo

This project demonstrates a simple Maven + Hibernate setup using HQL on a `Booking` entity.

## Project Structure
- `com.klef.fsad.exam.Booking` — JPA entity with properties `id`, `name`, `date`, `status`, and `description`.
- `com.klef.fsad.exam.ClientDemo` — Runs:
  1. Inserts records via persistent objects.
  2. Queries all records using HQL (`from Booking`) without a `WHERE` clause.
  3. Queries records by status using a positional HQL parameter (`?1`).

## Database
- Uses an embedded H2 database stored in the workspace folder as **`fsadexam`**.
- Configuration: `src/main/resources/hibernate.cfg.xml`

## Run
From the project root:

```bash
mvn clean compile exec:java -Dexec.mainClass=com.klef.fsad.exam.ClientDemo
```

> Tip: If you want to run against MySQL, update `hibernate.cfg.xml` with your MySQL connection settings and dialect.
