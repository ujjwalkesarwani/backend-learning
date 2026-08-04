# Maven Basics

## What is Maven?

Apache Maven is a build automation and dependency management tool primarily used for Java projects.

It helps to:

- Build Java projects
- Manage external libraries (dependencies)
- Run tests
- Package applications into JAR/WAR files
- Maintain a standard project structure

---

## Why Maven?

Without Maven:
- Download JAR files manually
- Resolve dependency conflicts manually
- Compile project manually

With Maven:
- Downloads dependencies automatically
- Manages dependency versions
- Standardizes project structure
- Provides build lifecycle

---

## Standard Maven Project Structure

```text
project
│── pom.xml
│── src
│   ├── main
│   │   ├── java
│   │   └── resources
│   └── test
│       └── java
└── target
```

---

## pom.xml

POM = Project Object Model

It contains:

- Project information
- Dependencies
- Plugins
- Java version
- Build configuration

Example:

```xml
<groupId>com.ujjwal</groupId>
<artifactId>maven-basics</artifactId>
<version>1.0-SNAPSHOT</version>
```

---

## Maven Lifecycle

Main phases:

1. validate
2. compile
3. test
4. package
5. verify
6. install
7. deploy

---

## Useful Commands

```bash
mvn clean
mvn compile
mvn test
mvn package
mvn install
mvn dependency:tree
```

---

## Dependency Example

```xml
<dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-j</artifactId>
    <version>9.5.0</version>
</dependency>
```

---

## Build Artifacts

- `.class`
- `.jar`
- `.war`

Generated inside:

```text
target/
```

---

