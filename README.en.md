# Phoenix (Project Phoenix / Spirit of Fire)

[简体中文](README.md)

A Spring Boot web management system covering event registration, individual and team member records, awards, and administrative approval. The Maven POM identifies the current repository version as 1.25.0.

## First walkthrough: event creation and registration

This is for event/competition administration, not a generic CMS. A local practice workflow would be:

1. With an isolated test database and test identities, open the configured local service; CommonController provides homepage, login, and registration routes.
2. Create an invented event, such as Test Event A, in the admin side and confirm it appears in the event list.
3. Use a test member account to complete individual/team details and try registration; inspect the registration and approval record in administration.
4. Inspect individual/team award records and check whether the relevant export module generates the expected file. Use no real personal information.

Database settings come from spring.datasource.druid.* in application.properties; server.port specifies the listening port. Do not reuse historical credentials. A connection failure calls for checking the isolated database. Missing-table/column errors require a complete schema matching the Mappers. The repo does not establish a verified one-click database initializer or seed script.

## Modules

| Module | Purpose |
| --- | --- |
| User and administration | Registration, sign-in, profile editing, user management |
| Events | Creating, listing, editing, and deleting events |
| Registration and approval | Individual and group registrations, review, withdrawal |
| Awards | Individual and team award records |
| Documents | PDF/Excel-related services and export logic |

## Stack

- Java 21, Maven, Spring Boot 3.3.5, Thymeleaf
- MyBatis, PageHelper, Druid, MariaDB JDBC
- Apache Shiro authorization
- Apache POI, iText, CommonMark, and other document libraries

## Local development

1. Install JDK 21 and Maven.
2. Prepare an isolated test database and tables that match the Mapper definitions. A complete database-initialization migration was not found.
3. Review [application.properties](src/main/resources/application.properties) for the database and server settings, using your own least-privilege test account. Do not reuse account information or credentials embedded in historical source.
4. Build from the root:

```sh
mvn clean package
```

The Spring Boot entry point is [PhoenixMainApplication.java](src/main/java/com/phoenix/PhoenixMainApplication.java). After configuring the test environment, you can try `mvn spring-boot:run`. The build, application startup, and database connectivity were not executed in this documentation review.

## Layout

| Path | Purpose |
| --- | --- |
| [src/main/java/com/phoenix](src/main/java/com/phoenix) | Controllers, services, entities, Mappers, configuration |
| [src/main/resources/mapper](src/main/resources/mapper) | MyBatis SQL mappings |
| [src/main/resources/templates](src/main/resources/templates) | Thymeleaf admin and user pages |
| [src/main/resources/static](src/main/resources/static) | Web assets and bundled third-party UI components |
| [pom.xml](pom.xml) | Dependencies and build configuration |

## Data safety and license

Historical configuration may contain account information unsuitable for public deployment; audit credentials and permissions before use and keep real personal information out of development. No root-level license file was found. Individual bundled third-party components retain their original license terms.
