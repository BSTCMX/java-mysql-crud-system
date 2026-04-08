# Java MySQL CRUD System

Customer and supplier management system with complete CRUD operations. Built with Java Swing, JDBC, and MySQL.

## Features

- **Clients module:** Create, read, update, and delete client records (code, full name, address, phone).
- **Suppliers module:** Full CRUD for suppliers (code, company name, RFC, phone, email).
- **Graphical interface:** Java Swing desktop application with main menu and submenus.
- **Database:** MySQL connection via JDBC; prepared statements and validation.
- **User feedback:** Confirmation messages and error dialogs for all operations.

## Technologies

- **Java 24**
- **Maven**
- **MySQL Server** 8.x
- **MySQL Connector/J** 8.0.33
- **Java Swing** (GUI)

## Prerequisites

- JDK 24 (or compatible)
- Maven
- MySQL Server installed and running

## Configuration

Do not commit database passwords or other secrets to this repository. The application reads the MySQL password from the environment.

**Required**

- `MYSQL_PASSWORD` — your MySQL user password (required for JDBC).

**Optional**

- `MYSQL_URL` — JDBC URL (default: `jdbc:mysql://localhost:3306/distribuidora_costa_azul`).
- `MYSQL_USER` — database user (default: `root`).

**Examples**

- macOS / Linux (current terminal session):

```bash
export MYSQL_PASSWORD='your_password'
mvn exec:java
```

- Windows PowerShell:

```powershell
$env:MYSQL_PASSWORD="your_password"
mvn exec:java
```

If you use NetBeans or another IDE, configure the same variables in the run configuration or launch the IDE from a shell where they are already exported.

## Installation & Run

### 1. Clone the repository

```bash
git clone https://github.com/BSTCMX/java-mysql-crud-system.git
cd java-mysql-crud-system
```

### 2. Create the database and tables

Run the setup script (you will be prompted for your MySQL password):

```bash
mysql -u root -p < scripts/setup_mysql.sql
```

This creates the `distribuidora_costa_azul` database and the `clientes` and `proveedores` tables.

### 3. Build the project

```bash
mvn clean compile
```

### 4. Run the application

Set `MYSQL_PASSWORD` (see **Configuration**), then:

```bash
mvn exec:java
```

Or open the project in NetBeans (or another IDE) as a Maven project and run the main class: `com.unadm.distribuidora.main.Main`.

### Optional: Logo on main screen

Place the image `costaazul.png` in `src/main/resources/` to display the logo on the main window header.

## Project structure

```
src/main/java/com/unadm/distribuidora/
├── main/
│   └── Main.java
├── datos/
│   └── ConexionBD.java
└── gui/
    ├── VentanaPrincipal.java
    ├── VentanaAltaCliente.java
    ├── VentanaBajaCliente.java
    ├── VentanaModificacionCliente.java
    ├── VentanaConsultaCliente.java
    └── proveedores/
        ├── VentanaAltaProveedor.java
        ├── VentanaBajaProveedor.java
        ├── VentanaModificacionProveedor.java
        └── VentanaConsultaProveedor.java
```

- **scripts/** — SQL script to create the database and tables.
- **pom.xml** — Maven configuration (Java 24, MySQL connector, exec plugin).

## License

This project is licensed under the MIT License — see the [LICENSE](LICENSE) file for details.

## Author

Jorge Leal Cornejo
