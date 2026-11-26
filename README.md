# GRIT-JD26-Databaser

Kursmaterial för databasdelen i GRIT JD26. Repot innehåller en färdig utvecklingsmiljö med MySQL och phpMyAdmin i Docker, samt en grundkonfiguration för Hibernate så att du kan koppla upp en Java-applikation mot databasen.

## Innehåll

| Fil | Beskrivning |
| --- | --- |
| `Config/docker-compose.yml` | Startar MySQL 8.4 och phpMyAdmin 5.2 i Docker-containrar |
| `Config/hibernate.cfg.xml` | Mall för Hibernate-konfiguration som pekar mot MySQL-databasen |

## Förutsättningar

- [Docker Desktop](https://www.docker.com/products/docker-desktop/) (eller Docker Engine med Compose)
- Java (JDK 17 eller senare rekommenderas)
- Ett byggverktyg som Maven eller Gradle för att hämta Hibernate och MySQL-drivrutinen

## Kom igång

### 1. Starta databasen

```bash
cd Config
docker compose up -d
```

Detta startar två containrar:

| Tjänst | Container | Adress |
| --- | --- | --- |
| MySQL | `course_javadb_mysql-container` | `localhost:3306` |
| phpMyAdmin | `course_javadb_phpmyadmin-container` | <http://localhost:8081> |

Databasens data sparas i Docker-volymen `db_data` och finns kvar även om containrarna stoppas.

### 2. Inloggningsuppgifter

| Användare | Lösenord | Kommentar |
| --- | --- | --- |
| `root` | `rootpassword` | Full behörighet |
| `user` | `userpassword` | Vanlig användare med åtkomst till `mydatabase` |

Databasen `mydatabase` skapas automatiskt vid första start.

> **Obs!** Lösenorden är endast avsedda för lokal utveckling. Använd aldrig dessa uppgifter i en produktionsmiljö.

### 3. Logga in i phpMyAdmin

Öppna <http://localhost:8081> och logga in med `root` / `rootpassword` (eller `user` / `userpassword`).

### 4. Ansluta från kommandoraden (valfritt)

```bash
docker exec -it course_javadb_mysql-container mysql -u root -p
```

## Hibernate

`Config/hibernate.cfg.xml` är förkonfigurerad för att ansluta till den lokala databasen:

```
jdbc:mysql://localhost:3306/mydatabase?sslMode=DISABLED&allowPublicKeyRetrieval=true
```

Kopiera filen till `src/main/resources/` i ditt Java-projekt. Några inställningar att känna till:

- **`hibernate.show_sql` / `hibernate.format_sql`** – skriver ut genererad SQL i konsolen, praktiskt vid felsökning.
- **`hibernate.hbm2ddl.auto`** – styr hur Hibernate hanterar tabellerna. Standardvärdet är `none`, vilket betyder att du själv skapar tabellerna. Andra värden:
  - `validate` – kontrollerar att tabellerna matchar dina entiteter
  - `update` – uppdaterar tabellerna efter entiteterna (utan att radera data)
  - `create` / `create-drop` – skapar om tabellerna (data försvinner)
- **Entiteter** – registrera dina entitetsklasser i filen:

  ```xml
  <mapping class="se.exempel.model.Person" />
  ```

### Beroenden (Maven-exempel)

```xml
<dependencies>
    <dependency>
        <groupId>org.hibernate.orm</groupId>
        <artifactId>hibernate-core</artifactId>
        <version>6.6.0.Final</version>
    </dependency>
    <dependency>
        <groupId>com.mysql</groupId>
        <artifactId>mysql-connector-j</artifactId>
        <version>9.1.0</version>
    </dependency>
</dependencies>
```

## Vanliga kommandon

```bash
docker compose up -d        # Starta containrarna i bakgrunden
docker compose stop         # Stoppa containrarna
docker compose down         # Stoppa och ta bort containrarna (data finns kvar)
docker compose down -v      # Ta bort containrarna OCH all databasdata
docker compose logs -f mysql  # Följ loggen från MySQL
```

Kommandona körs från mappen `Config/`.

## Felsökning

- **Port 3306 eller 8081 är upptagen** – en annan MySQL-installation eller tjänst använder porten. Stoppa den, eller ändra portmappningen i `docker-compose.yml` (t.ex. `"3307:3306"`) och uppdatera JDBC-URL:en i `hibernate.cfg.xml`.
- **`Public Key Retrieval is not allowed`** – kontrollera att `allowPublicKeyRetrieval=true` finns med i JDBC-URL:en.
- **Ändrade lösenord eller databasnamn i `docker-compose.yml` slår inte igenom** – miljövariablerna läses bara vid första start. Kör `docker compose down -v` och starta igen (all data raderas).
