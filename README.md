# Circolo padel e tennis: prenotazione campi

*English summary: web application to book padel and tennis courts at a sports club. Players register, check availability and book 60 or 90 minute slots; the administrator manages courts, closures and bookings. Built with Java 17, Struts 2, Hibernate (ORM with inheritance mapping) and MySQL, following the MVC and DAO patterns.*

Applicazione web per prenotare i campi da padel e da tennis di un circolo sportivo. Progetto d'esame di **Programmazione Web e Mobile** (Università Mediterranea di Reggio Calabria).

## Funzioni

**Giocatore**
- registrazione e login;
- tabella delle disponibilità per giorno e fascia oraria, con i campi chiusi segnalati e il motivo;
- prenotazione da 60 o 90 minuti, con il prezzo calcolato dalla tariffa del campo;
- elenco delle proprie prenotazioni e disdetta.

**Amministratore**
- vede ed elimina tutte le prenotazioni;
- prenota anche per un ospite non registrato (nome e telefono);
- attiva i campi o li chiude per un periodo (dal / al) indicando il motivo, ad esempio la manutenzione: finito il periodo il campo si riapre da solo.

## Tecnologie

- **Java 17**, **Struts 2** (azioni e JSP, pattern MVC)
- **Hibernate** con mappatura XML e **MySQL**
- Pattern **DAO**: un'interfaccia per ogni entità e un'implementazione Hibernate
- Ereditarietà nel database:
  - `Persona` → `Giocatore`, `Amministratore` in un'unica tabella con colonna discriminante;
  - `Campo` → `CampoPadel`, `CampoTennis` con tabelle collegate (joined subclass); il tennis ha in più superficie e supplemento luci.

## Struttura

```
src/main/java/it/unirc/pwm/circolo/
  model/    entità e file di mappatura Hibernate (.hbm.xml)
  dao/      accesso ai dati
  action/   azioni Struts (una per operazione)
  util/     HibernateUtil
  test/     prove dei DAO
src/main/java/struts.xml, hibernate.cfg.xml
src/main/webapp/   pagine JSP
```

## Come avviarlo

1. Importare il progetto in Eclipse (Dynamic Web Project) con **Tomcat 10.1** (Jakarta Servlet 6.0).
2. Creare in MySQL il database `circolo` e impostare utente e password in `hibernate.cfg.xml`. Le tabelle le crea Hibernate al primo avvio (`hbm2ddl.auto = update`).
3. Copiare in `src/main/webapp/WEB-INF/lib` le librerie elencate sotto (dai siti ufficiali o da Maven Central).
4. Avviare su Tomcat e aprire `http://localhost:8080/circolo`.

## Librerie usate

Non sono nel repository; vanno messe in `WEB-INF/lib`:

- `angus-activation-2.0.3.jar`
- `antlr4-runtime-4.13.2.jar`
- `asm-9.10.1.jar`
- `asm-commons-9.10.1.jar`
- `asm-tree-9.10.1.jar`
- `byte-buddy-1.18.8.jar`
- `caffeine-3.2.4.jar`
- `commons-fileupload2-core-2.0.0-M5.jar`
- `commons-fileupload2-jakarta-servlet6-2.0.0-M5.jar`
- `commons-io-2.22.0.jar`
- `commons-lang3-3.20.0.jar`
- `commons-text-1.15.0.jar`
- `freemarker-2.3.35.jar`
- `hibernate-core-7.4.12.Final.jar`
- `hibernate-models-1.1.2.jar`
- `istack-commons-runtime-4.1.2.jar`
- `jakarta.activation-api-2.1.4.jar`
- `jakarta.inject-api-2.0.1.jar`
- `jakarta.persistence-api-3.2.0.jar`
- `jakarta.transaction-api-2.0.1.jar`
- `jakarta.validation-api-3.0.2.jar`
- `jakarta.xml.bind-api-4.0.4.jar`
- `javassist-3.32.0-GA.jar`
- `jaxb-core-4.0.7.jar`
- `jaxb-runtime-4.0.7.jar`
- `jboss-logging-3.6.1.Final.jar`
- `log4j-api-2.26.1.jar`
- `log4j-core-2.26.1.jar`
- `mysql-connector-j-8.4.0.jar`
- `ognl-3.4.12.jar`
- `protobuf-java-3.25.1.jar`
- `struts2-core-7.4.0.jar`
- `struts2-json-plugin-7.4.0.jar`
- `txw2-4.0.7.jar`
- `webjars-locator-lite-1.1.4.jar`
