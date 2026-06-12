# API End to End

## Requirements

- An API key from [freecurrencyapi.com](https://freecurrencyapi.com)

Add your key to `exchange/src/main/resources/local-config.yml`:

```yaml
EXCHANGE_API_KEY: your_key_here
```

## Run the server

```bash
cd exchange
mvn spring-boot:run -Dspring-boot.run.profiles=sql,local -Dspring-boot.run.jvmArguments="-Dspring.cloud.config.enabled=false"
```

Server starts on `http://localhost:8080`.  
UI available at `http://localhost:8080/api/index.html`.  

## Run the tests

Unit tests only:
```bash
cd exchange && mvn test
```

All tests:
```bash
cd exchange && mvn verify
```

## Endpoints

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/api/v1/exchange/convert` | Convert one currency to another (persisted) |
| `GET`  | `/api/v1/exchange/conversions` | List all persisted conversions |
