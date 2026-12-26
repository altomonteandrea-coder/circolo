# Circolo padel e tennis: prenotazione campi

*English summary: web application to book padel and tennis courts at a sports club. Players register, check availability, book 60 or 90 minute slots (also every week), join open matches and record results; the administrator manages courts, closures and bookings and sees usage statistics. Built with Java 17, Struts 2, Hibernate (XML mapping) and MySQL, following the MVC and DAO patterns.*

Applicazione web per prenotare i campi da padel e da tennis di un circolo sportivo. Progetto d'esame di **Programmazione Web e Mobile** (Università Mediterranea di Reggio Calabria).

## Funzioni

**Senza login**
- elenco dei campi, disponibilità e partite aperte.

**Giocatore**
- registrazione e login, con una home che mostra la prossima partita;
- prenotazione da 60 o 90 minuti, con il prezzo preso dalla tariffa del campo;
- prenotazione settimanale fino a 12 settimane: le date occupate o chiuse vengono saltate e segnalate;
- partite aperte: chi prenota indica quanti giocatori mancano e gli altri possono iscriversi o ritirarsi;
- modifica e disdetta delle proprie prenotazioni fino a 1 ora prima dell'inizio;
- inserimento del risultato delle partite che ha organizzato.

**Amministratore**
- vede, filtra, modifica ed elimina tutte le prenotazioni;
- prenota anche per un ospite non registrato (nome e telefono);
- attiva i campi o li chiude per un periodo (dal / al) indicando il motivo: finito il periodo il campo si riapre da solo;
- consulta le statistiche: prenotazioni e incasso, anche per campo, orari più richiesti e giocatori più attivi.

Menu, login e registrazione sono in italiano e in inglese.

## Tecnologie

- **Java 17**, **Struts 2** (action e JSP, pattern MVC)
- **Hibernate** con mappatura XML e **MySQL**
- Pattern **DAO** con **Factory**: un'interfaccia, un'implementazione Hibernate e una factory per ogni DAO
- **Interceptor** di Struts per proteggere le pagine riservate
- **Validazione** della registrazione con file XML e un validatore personalizzato per il telefono
- **Convertitore** personalizzato per l'ora di inizio
- **JSON** per i dati usati dall'app Android (login, partite aperte, iscrizione, le mie partite)

## Modello dei dati

- `Persona` → `Giocatore`, `Amministratore`: ereditarietà in un'unica tabella con colonna discriminante.
- `Campo` → `CampoPadel`, `CampoTennis`: ereditarietà con tabelle collegate (joined subclass); il tennis ha in più la superficie.
- `Chiusura`: componente di `Campo`, senza una tabella sua.
- `Prenotazione`: collegata al campo e all'organizzatore (molti a uno) e ai partecipanti (molti a molti).
- `Serie`: raggruppa le prenotazioni settimanali (uno a molti).
- `Risultato`: uno a uno con la prenotazione.

## Struttura

```
src/main/java/it/unirc/pwm/circolo/
  model/      entità e file di mappatura Hibernate (.hbm.xml)
  dao/        accesso ai dati
  action/     action di Struts
  json/       action che rispondono in JSON all'app Android
  converter/  convertitore dell'ora
  validator/  validatore del telefono
  util/       HibernateUtil e interceptor del login
src/main/java/struts.xml, hibernate.cfg.xml, messaggi*.properties
src/main/webapp/   pagine JSP e foglio di stile
```

L'app Android è nel ramo [app-android](https://github.com/altomonteandrea-coder/circolo/tree/app-android/CircoloFaraone).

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
