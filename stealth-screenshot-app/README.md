# Stealth Screenshot Application

## Overview
The Stealth Screenshot Application is a web application designed to detect and log screenshot events taken by users in a browser. It captures this information silently and stores it in a PostgreSQL database for further analysis.

## Project Structure
```
stealth-screenshot-app
├── backend
│   ├── src
│   │   ├── main
│   │   │   ├── java
│   │   │   │   └── com
│   │   │   │       └── example
│   │   │   │           └── screenshot
│   │   │   │               ├── ScreenshotApplication.java
│   │   │   │               ├── controller
│   │   │   │               │   └── ScreenshotController.java
│   │   │   │               ├── model
│   │   │   │               │   └── ScreenshotEvent.java
│   │   │   │               ├── repository
│   │   │   │               │   └── ScreenshotRepository.java
│   │   │   │               └── service
│   │   │   │                   └── ScreenshotService.java
│   │   │   └── resources
│   │   │       ├── application.properties
│   │   │       └── .env
│   └── pom.xml
├── frontend
│   ├── public
│   │   └── index.html
│   ├── src
│   │   ├── css
│   │   │   └── styles.css
│   │   ├── js
│   │   │   └── screenshot-detect.js
│   │   └── assets
│   └── package.json
└── README.md
```

## Technologies Used
- **Backend**: Java, Spring Boot, PostgreSQL
- **Frontend**: HTML, CSS, JavaScript
- **Build Tool**: Maven

## Setup Instructions

### Backend
1. Navigate to the `backend` directory.
2. Create a `.env` file in the `src/main/resources` directory with the following content:
   ```
   DATABASE_URL=jdbc:postgresql://localhost:5432/your_database
   DATABASE_USERNAME=your_username
   DATABASE_PASSWORD=your_password
   ```
3. Update the `application.properties` file with the necessary configurations.
4. Build the project using Maven:
   ```
   mvn clean install
   ```
5. Run the application:
   ```
   mvn spring-boot:run
   ```

### Frontend
1. Navigate to the `frontend` directory.
2. Install the necessary dependencies:
   ```
   npm install
   ```
3. Start the frontend application:
   ```
   npm start
   ```

## Usage
Once the application is running, it will silently detect when a user takes a screenshot in the browser and log the event to the PostgreSQL database. You can access the logged events through the backend API.

## Contributing
Feel free to contribute to this project by submitting issues or pull requests. Your feedback and contributions are welcome!

## License
This project is licensed under the MIT License.