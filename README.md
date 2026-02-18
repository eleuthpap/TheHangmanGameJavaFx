# Run in VS Code (JavaFX + Maven)

## Prereqs
- Install **JDK 17** (or newer).
- VS Code extensions:
  - **Extension Pack for Java**
  - **Maven for Java**

## Open
Open the folder that contains this `pom.xml`.

## Run
From VS Code Terminal:

# The Hangman Game (JavaFX)

A simple Hangman desktop game built with JavaFX and Maven.

**Quick overview:** a small JavaFX application that loads UI from FXML and runs on Java 17+.

**Features**
- **Play Hangman:** Guess letters to reveal a hidden word.
- **FXML UI:** Uses `FXMLDocument.fxml` for layout and `FXMLDocumentController` for logic.

**Requirements**
- **Java:** 17 or newer (tested on Java 17 and Java 25).
- **Maven:** 3.6+ (for building from the command line).

**Quick start**

- Open the project directory in your IDE (the folder that contains `pom.xml`).

- Build with Maven:

```bash
mvn clean package
```

- Run from Maven (if the JavaFX plugin is configured):

```bash
mvn clean javafx:run
```

- Or run the compiled classes directly:

```bash
mvn compile
java -cp target/classes eleutheriapapazogloujavafx210105.EleutheriaPapazoglouJavaFX
```

- In an IDE (IntelliJ/VS Code/Eclipse): run the main class `eleutheriapapazogloujavafx210105.EleutheriaPapazoglouJavaFX`.

**Project layout (key files)**
- `src/main/java/.../EleutheriaPapazoglouJavaFX.java` — Application entry point.
- `src/main/resources/.../FXMLDocument.fxml` — UI layout.
- `src/main/java/.../FXMLDocumentController.java` — Controller for UI behavior.

See source: [EleutheriaPapazoglouJavaFX.java](src/main/java/eleutheriapapazogloujavafx210105/EleutheriaPapazoglouJavaFX.java#L1)

**Troubleshooting**
- Wrong JDK in VS Code: open **Java: Configure Java Runtime** from the command palette and pick a JDK 17+.
- Maven not found: install Maven or use your IDE's Maven integration.
- If JavaFX runtime errors occur, ensure the `javafx` dependencies are provided in `pom.xml`.

**Contributing**
- Open issues or PRs for bugs and improvements. Keep changes small and focused.

**License & credits**
- This project is provided as-is. Add a license file if you want a specific license.

Enjoy the game — try guessing the word!
