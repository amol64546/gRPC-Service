# Standalone gRPC Service

A standalone gRPC service built with Spring Boot 3.2.2 and Java 21 - server only, no client.

## Features

- Pure gRPC server implementation
- Three RPC methods:
  - `SayHello`: Simple greeting with a name
  - `SayHelloPersonalized`: Personalized greeting with title and full name
  - `SayHelloStream`: Server streaming example (sends multiple greetings)
- Ready for Postman gRPC testing

## Requirements

- Java 21
- Maven 3.6+
- Postman (for testing gRPC)

## Project Structure

```
grpc-service/
├── src/
│   ├── main/
│   │   ├── java/com/example/grpc/
│   │   │   ├── GrpcServiceApplication.java    # Main application
│   │   │   └── service/
│   │   │       └── GreetingServiceImpl.java   # gRPC service implementation
│   │   ├── proto/
│   │   │   └── greeting.proto                 # Protocol Buffer definition
│   │   └── resources/
│   │       └── application.yml                # Configuration
├── pom.xml
└── README.md
```

## Build & Run

1. **Generate gRPC classes from proto file:**
   ```bash
   mvn clean compile
   ```

2. **Run the application:**
   ```bash
   mvn spring-boot:run
   ```

   The gRPC server will start on port **9090**

3. **Verify it's running:**
   ```
   [INFO] Started GrpcServiceApplication in X.XXX seconds
   [INFO] gRPC Server started, listening on address: *, port: 9090
   ```

## Testing with Postman

### Setup Postman for gRPC

1. **Download Postman** (version 9.7+) - earlier versions don't support gRPC
2. **Create new request** → Select **gRPC** request type
3. **Enter server URL:** `localhost:9090`

### Method 1: SayHello (Simple Greeting)

1. **Select method:** `greeting.GreetingService/SayHello`
2. **Request body (JSON format):**
   ```json
   {
     "name": "John"
   }
   ```
3. **Click "Invoke"**
4. **Expected response:**
   ```json
   {
     "message": "Hello, John!",
     "timestamp": 1708065600
   }
   ```

### Method 2: SayHelloPersonalized

1. **Select method:** `greeting.GreetingService/SayHelloPersonalized`
2. **Request body:**
   ```json
   {
     "first_name": "John",
     "last_name": "Doe",
     "title": "Dr"
   }
   ```
3. **Click "Invoke"**
4. **Expected response:**
   ```json
   {
     "message": "Hello, Dr John Doe! Welcome to our gRPC service.",
     "timestamp": 1708065600
   }
   ```

### Method 3: SayHelloStream (Server Streaming)

1. **Select method:** `greeting.GreetingService/SayHelloStream`
2. **Request body:**
   ```json
   {
     "name": "John"
   }
   ```
3. **Click "Invoke"**
4. **Expected response (multiple messages):**
   ```json
   {
     "message": "Hello, John!",
     "timestamp": 1708065600
   }
   {
     "message": "Welcome, John!",
     "timestamp": 1708065601
   }
   {
     "message": "Greetings, John!",
     "timestamp": 1708065602
   }
   {
     "message": "Nice to meet you, John!",
     "timestamp": 1708065603
   }
   ```

## Alternative: Testing with grpcurl

If you prefer command-line testing:

### Install grpcurl
```bash
# macOS
brew install grpcurl

# Linux
wget https://github.com/fullstorydev/grpcurl/releases/download/v1.8.9/grpcurl_1.8.9_linux_x86_64.tar.gz
tar -xvf grpcurl_1.8.9_linux_x86_64.tar.gz
sudo mv grpcurl /usr/local/bin/
```

### Test Commands

```bash
# List all services
grpcurl -plaintext localhost:9090 list

# List methods in GreetingService
grpcurl -plaintext localhost:9090 list greeting.GreetingService

# Call SayHello
grpcurl -plaintext -d '{"name": "John"}' \
  localhost:9090 greeting.GreetingService/SayHello

# Call SayHelloPersonalized
grpcurl -plaintext -d '{"first_name": "John", "last_name": "Doe", "title": "Dr"}' \
  localhost:9090 greeting.GreetingService/SayHelloPersonalized

# Call SayHelloStream (streaming)
grpcurl -plaintext -d '{"name": "John"}' \
  localhost:9090 greeting.GreetingService/SayHelloStream
```

## Configuration

The service runs on port **9090** by default. To change:

Edit `src/main/resources/application.yml`:
```yaml
grpc:
  server:
    port: 9091  # Your custom port
```

## Protocol Buffer Definition

The service contract is defined in `src/main/proto/greeting.proto`:

```protobuf
service GreetingService {
  rpc SayHello (HelloRequest) returns (HelloResponse) {}
  rpc SayHelloPersonalized (PersonalizedRequest) returns (HelloResponse) {}
  rpc SayHelloStream (HelloRequest) returns (stream HelloResponse) {}
}
```

## Adding New Methods

1. **Update `greeting.proto`** with new message types and methods
2. **Run `mvn compile`** to regenerate Java classes
3. **Implement new methods** in `GreetingServiceImpl.java`
4. **Test with Postman** or grpcurl

## Troubleshooting

### Port 9090 already in use
```bash
# Find what's using the port
lsof -i :9090

# Kill the process or change the port in application.yml
```

### Postman can't connect
- Ensure the server is running (`mvn spring-boot:run`)
- Check logs for "gRPC Server started" message
- Verify URL is `localhost:9090` (no http://)
- Use reflection enabled if needed (already enabled)

### Proto compilation errors
```bash
# Clean and rebuild
mvn clean compile
```

### Java version mismatch
```bash
# Verify Java 21
java -version
```

## What's NOT Included

This is a **pure gRPC server** without:
- ❌ REST/HTTP endpoints
- ❌ gRPC client
- ❌ Web UI

Test using:
- ✅ Postman gRPC client
- ✅ grpcurl command-line tool
- ✅ Your own gRPC client application

## Next Steps

- Add authentication/authorization (gRPC interceptors)
- Add database integration
- Add more complex business logic
- Deploy to production (with TLS enabled)
- Create separate client applications

## License

This is a demo application for learning purposes.
# gRPC-Service
