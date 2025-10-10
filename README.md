# LEGO Sets Application

## Overview
This project is a Java application that manages LEGO sets, utilizing an H2 in-memory database for data storage. It employs JPA with Hibernate for object-relational mapping and follows a clean architecture with separate layers for domain, infrastructure, and repository.

## Project Structure
```
lego-sets-app
├── src
│   ├── main
│   │   ├── java
│   │   │   └── utnfc
│   │   │       └── isi
│   │   │           └── back
│   │   │               └── lego
│   │   │                   ├── App.java
│   │   │                   ├── domain
│   │   │                   │   ├── AgeGroup.java
│   │   │                   │   ├── Country.java
│   │   │                   │   ├── LegoSet.java
│   │   │                   │   └── Theme.java
│   │   │                   ├── infra
│   │   │                   │   ├── DataSourceProvider.java
│   │   │                   │   ├── DbInitializer.java
│   │   │                   │   └── LocalEntityManagerProvider.java
│   │   │                   └── repo
│   │   │                       ├── AgeGroupRepository.java
│   │   │                       ├── CountryRepository.java
│   │   │                       ├── CrudRepository.java
│   │   │                       ├── LegoSetRepository.java
│   │   │                       └── ThemeRepository.java
│   │   └── resources
│   │       ├── META-INF
│   │       │   └── persistence.xml
│   │       └── sql
│   │           └── ddl.sql
│   └── test
│       └── java
│           └── utnfc
│               └── isi
│                   └── back
│                       └── lego
│                           ├── SchemaSmokeTest.java
│                           ├── domain
│                           │   └── AgeGroupTest.java
│                           └── repository
│                               └── RepositoriesTest.java
├── pom.xml
└── README.md
```

## Setup Instructions
1. **Clone the Repository**
   Clone this repository to your local machine using:
   ```
   git clone <repository-url>
   ```

2. **Navigate to the Project Directory**
   ```
   cd lego-sets-app
   ```

3. **Build the Project**
   Use Maven to build the project:
   ```
   mvn clean install
   ```

4. **Run the Application**
   Execute the application using:
   ```
   mvn exec:java -Dexec.mainClass="utnfc.isi.back.lego.App"
   ```

## Usage
- The application initializes the database and performs a smoke test to verify that the database schema is correctly set up and that JPA mappings are functioning as expected.
- You can extend the application by adding more features related to LEGO sets, themes, and age groups.

## Dependencies
This project uses the following key dependencies:
- Lombok
- Jakarta Persistence (JPA)
- Hibernate
- H2 Database

## Testing
- Unit tests are included for the domain and repository layers.
- Run tests using:
  ```
  mvn test
  ```

## License
This project is licensed under the MIT License. See the LICENSE file for more details.