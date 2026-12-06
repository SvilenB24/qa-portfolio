# API Testing Portfolio — Postman + Newman

REST API testing with a Postman collection, run both in the Postman GUI and
headless through the Newman CLI, with a GitHub Actions pipeline configured for it.

## What's Inside

- **Postman collection** — 6 requests: authentication, three read endpoints,
  one resource creation, and one negative test
- **Assertions** in JavaScript — status codes, response format, returned data,
  and one response-time check
- **Environment** — `baseUrl`, `username`, `password` and `accessToken`, with a
  committed example file (see `environments/README.md`)
- **Newman CLI** for execution outside the GUI
- **CI pipeline** — `.github/workflows/newman.yml`, which runs the collection and
  uploads the JSON report as a build artifact

## API Under Test

[DummyJSON](https://dummyjson.com) — a public REST API for learning and prototyping.

## Test Coverage

| Request | Method | What It Tests |
|---|---|---|
| Login | POST | Authentication, token retrieval, token saved to the environment |
| Get My Profile | GET | Authenticated request with a Bearer token |
| Get All Products | GET | List endpoint, response schema, response time under 3s |
| Get Product 1 | GET | Single resource retrieval |
| Add Product | POST | Resource creation, status 201, echo of the sent data |
| Get My Profile - Invalid Token | GET | Negative test, expected 401 |

Create and Read are covered. There is no Update or Delete request — DummyJSON
simulates writes rather than persisting them, so a delete could not be verified
by reading the resource back afterwards.

## Environment Variables

The collection resolves everything through `{{baseUrl}}`, so no host is hard-coded
in any request.

| Variable | Set by | Notes |
|---|---|---|
| `baseUrl` | you | `https://dummyjson.com` |
| `username` | you | test user, see the DummyJSON docs |
| `password` | you | test user, see the DummyJSON docs |
| `accessToken` | the `Login` test script | starts empty, filled at runtime |

Environment files are **not committed** — the root `.gitignore` excludes
`*postman_environment.json`, because once the collection has run, the environment
holds a live bearer token. `environments/dummyjson-dev.postman_environment.example.json`
is the template to copy.

## How to Run

### Prerequisites
- Node.js v18+
- `npm install -g newman`

### Locally, with an environment file

```bash
cp environments/dummyjson-dev.postman_environment.example.json \
   environments/dummyjson-dev.postman_environment.json
# fill in username and password, then:
newman run collections/dummyjson.postman_collection.json \
  -e environments/dummyjson-dev.postman_environment.json
```

### Locally, without a file

```bash
newman run collections/dummyjson.postman_collection.json \
  --env-var baseUrl=https://dummyjson.com \
  --env-var username=YOUR_USER \
  --env-var password=YOUR_PASS
```

### In CI

`.github/workflows/newman.yml` does the same thing, taking `username` and
`password` from the repository secrets `DUMMYJSON_USERNAME` and
`DUMMYJSON_PASSWORD`.

**Note:** inside this portfolio repository the workflow is configuration only —
GitHub Actions executes workflows from `.github/workflows/` at the repository
root, not from a subdirectory.

## Documentation

- `docs/test-strategy.md` — scope, risks and what was deliberately left out
- `docs/bug-reports/BUG-001-no-auth-returns-200.md` — a finding on `/auth/me`

## Tech Stack

Postman · Newman · GitHub Actions

## Author

Svilen — QA Automation Engineer in training
