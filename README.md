# security-demo

Quarkus application that logs users in with the Keycloak of the `claude-keycloak` docker compose project.

## Keycloak side

- Realm `school`, realm roles `pupil` and `teacher`, users `alice` (pupil) and `bob` (teacher)
- Client `quarkus-app`: client authentication **On**, Standard flow, Direct access grants **Off**
- Valid redirect URIs `http://localhost:8080/*`, Web origins `http://localhost:8080`
- Copy the client secret from the Credentials tab

## Run

```bash
export KEYCLOAK_CLIENT_SECRET=<secret from the Credentials tab>
export KEYCLOAK_CERT_FILE=/path/to/claude-keycloak/certs/tls.crt.pem
./mvnw quarkus:dev
```

## Try

| URL | Needs |
| --- | --- |
| `http://localhost:8080/public` | nothing |
| `http://localhost:8080/me` | any logged-in user |
| `http://localhost:8080/pupil` | role `pupil` |
| `http://localhost:8080/teacher` | role `teacher` |
| `http://localhost:8080/tokens` | any logged-in user, returns the tokens as JSON |
| `http://localhost:8080/logout` | ends the session |
| `http://localhost:8080/q/dev-ui` | Dev UI, extension OpenID Connect, "Keycloak provider" |
