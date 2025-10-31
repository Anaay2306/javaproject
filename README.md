# Food Storage Management System

A JavaFX application for managing food items in storage with expiry date tracking.

## Features

- Add food items with name, category, quantity, and expiry date
- View all food items in a table format
- Delete food items
- Data persistence using SQLite database

## Requirements

- Java 24 or higher
- JavaFX 25.0.1
- SQLite JDBC Driver
- SLF4J API and Simple Logger

## Setup

1. Clone the repository
2. Make sure you have JavaFX SDK installed
3. Add the required libraries to your project:
   - JavaFX SDK
   - SQLite JDBC Driver
   - SLF4J API and Simple implementation

## Running the Application

```bash
# Compile the application
javac --module-path "/path/to/javafx-sdk/lib" --add-modules javafx.controls,javafx.fxml -d bin -cp "src;resources;lib/*" src/application/Main.java src/controller/MainController.java src/database/DBUtil.java src/model/FoodItem.java

# Run the application
java --module-path "/path/to/javafx-sdk/lib" --add-modules javafx.controls,javafx.fxml --enable-native-access=ALL-UNNAMED -cp "bin;resources;lib/*" application.Main
```

## Project Structure

```
├── src/
│   ├── application/
│   │   ├── Main.java
│   │   └── MainView.fxml
│   ├── controller/
│   │   └── MainController.java
│   ├── database/
│   │   └── DBUtil.java
│   └── model/
│       └── FoodItem.java
├── resources/
│   └── MainView.fxml
└── lib/
    ├── javafx-sdk-25.0.1/
    ├── sqlite-jdbc-3.45.0.0.jar
    ├── slf4j-api-2.0.12.jar
    └── slf4j-simple-2.0.12.jar
```