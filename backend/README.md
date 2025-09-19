# backend

Build and run the Java backend. Requires Java 17+, Maven (or use the simple mvnw shim).

Build:
```
cd backend
./mvnw -T 1C package
```

Run (jar produced):
```
java -jar target/gengraphia-backend-1.0.0.jar --spring.profiles.active=local
```

Run tests:
```
./mvnw test
```
