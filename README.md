# Library Management System (Without Database)

Java 17 + Jakarta Servlet + JSP + HTML/CSS. No MySQL or database connection is used.
Data is stored in application memory and resets whenever the server/application restarts.

## Run
1. Install JDK 17, Maven, and Apache Tomcat 10.1+.
2. Import this folder into Eclipse: File > Import > Existing Maven Projects.
3. Run `mvn clean package`.
4. Deploy `target/LibraryManagementSystem.war` to Tomcat.
5. Open `http://localhost:8080/LibraryManagementSystem/`.

## Demo login
Username: `admin`
Password: `admin123`

No database setup is required.
