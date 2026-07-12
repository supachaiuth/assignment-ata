# Assignment ATA — GoRest API Test Suite

API automation suite for the GoRest API (`https://gorest.co.in/public/v2`), built with **Java 17 + Maven + REST Assured + JUnit 5**.

10 scenarios covering CRUD operations, authentication, error handling and validation edge cases.

---

## How to run

### Prerequisites
- Java 17+
- Maven 3.8+

### 1. Get an API token
Register at https://gorest.co.in/, then copy the access token from your profile.

### 2. Create the `.env` file
```bash
cp .env.example .env
```
Then put your token in it:
```
GOREST_API_TOKEN=your_token_here
```
The token is read at runtime and `.env` is git-ignored — no credentials are ever committed.

### 3. Run the tests
```bash
mvn clean test
```
Expected result: `Tests run: 10, Failures: 0, Errors: 0`.

---

## Project structure

```
.
├── pom.xml
├── .env / .env.example
├── src/test/java/com/ata/
│   ├── BaseTest.java                       # base URL + token + shared API client
│   ├── api/UserApiClient.java              # reusable service layer
│   ├── models/User.java                    # request/response model
│   ├── data/UserDataFactory.java           # dynamic test data
│   ├── helpers/UserAssertions.java         # assertion helpers + failure logging
│   └── tests/TC01…TC10                     # one scenario per file
└── playwright-js/                          # earlier prototype (see note at the bottom)
```

---

## Test scenarios and why

| # | Scenario | Expected | Why this scenario |
|---|---|---|---|
| TC01 | `POST /users` with valid data | 201 | Core create path — also verifies the response echoes back what we sent |
| TC02 | `GET /users` | 200 | List endpoint + schema of every item in the collection |
| TC03 | `GET /users/{id}` | 200 | Read a single resource and confirm the id matches what we asked for |
| TC04 | `PUT /users/{id}` | 200 | Update path — verifies the change is actually reflected in the response |
| TC05 | `DELETE /users/{id}` | 204 | Delete path, including the "no content" status |
| TC06 | `POST /users` with `gender: "unknown"` | 422 | Field-level validation: the API must reject values outside the allowed enum |
| TC07 | `GET /users/{non-existent id}` | 404 | Missing resource must be a clean 404, not a 500 or an empty 200 |
| TC08 | `DELETE /users/{id}` with no token | 401 | Authentication: a write operation must never succeed unauthenticated |
| TC09 | `PUT /users/{non-existent id}` | 404 | Update on a missing resource must not silently create one |
| TC10 | `POST /users` without `email` | 422 | Missing required field must be rejected before it reaches the database |

TC01–TC05 cover the basic CRUD happy paths. TC06–TC10 cover the negative cases — invalid data (422), missing resource (404), and no auth (401). These are the failure modes that tend to cause real incidents if they're not handled properly.

Each response is checked on three levels: status code, schema (types + enum values via `validateUserSchema`), and actual data (what we sent = what we got back).

---

## Architectural decisions

**Layered structure (client / model / data / assertions / tests).**
Each layer does one thing. If an endpoint path changes, I only edit `UserApiClient`. If the schema changes, I only edit `User` + `validateUserSchema`. Test files don't deal with HTTP at all.

**One scenario per file.**
Each test is basically three lines: Arrange → Act → Assert. You can open any file and know what it does without context from other files. Tests don't depend on each other.

**Shared assertion helpers.**
`UserAssertions` has all the assertion logic so I don't repeat schema checks or status code checks in every test file.

**Failure logging (`withFailureLog`).**
When an assertion fails, it prints the actual status code and response body before rethrowing. This makes it easy to tell if a failure is a real bug or just GoRest being flaky.

**Generated test data.**
`UserDataFactory.generateUser()` creates a unique email every time (timestamp + random). GoRest rejects duplicate emails with 422, so hard-coded data would break after the first run.

**Using existing user ids instead of creating new ones.**
`getExistingUserId()` grabs a random id from `GET /users` for update/delete scenarios. I tried creating a user first and then acting on it, but GoRest has eventual consistency issues — a `GET` right after `POST 201` sometimes returns 404.

---

## Assumptions

- **GoRest is a shared public sandbox.** Every API token writes to the same dataset, so the tests cannot assume they are the only writer. That is why no test asserts on an exact total user count, and why data is generated fresh per run.
- **The sandbox is occasionally unstable.** It intermittently returns 500/503 (and, rarely, a spurious 401) regardless of the client. A failure that does not reproduce is almost always this — `withFailureLog` prints the body so it can be told apart from a real bug within seconds.
- `DELETE` is asserted on its 204 status rather than by reading the resource back, because a read-back would hit the same eventual-consistency lag described above.

---

## What I'd do differently with more time

- **Retry on transient server errors.** A small retry policy for 5xx (not 4xx) would absorb GoRest's instability instead of leaving it to the person reading the report.
- **JSON Schema contract validation.** `validateUserSchema` checks types and enums by hand; a real JSON Schema file would catch unexpected extra or missing fields too, and would double as living API documentation.
- **More edge cases.** Concurrent creates with the same email (does the unique constraint hold under a race?), IDOR — using token A to modify a user created with token B, and data integrity for unicode/emoji names.
- **Run the suite in CI** on every push, with the token supplied as a secret.
- **Parallel execution.** The suite currently runs single-threaded. Running it in parallel would need each test to own its data, which the shared-sandbox constraint makes non-trivial — worth doing properly rather than quickly.

---

## Note on `playwright-js/`

Before writing the Java suite I prototyped the same 10 scenarios in Playwright + JavaScript to explore the API's real behaviour — that is how the eventual-consistency lag and the sandbox's instability were found. It is kept in the repo as a record of that exploration; it is **not** part of the submission and is not run by `mvn clean test`. The Java suite is the deliverable.
