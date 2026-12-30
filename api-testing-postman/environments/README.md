# environments/

Postman environment files are **not committed** to this repository.

The root `.gitignore` excludes `*postman_environment.json`, because an environment
file is where credentials and tokens end up once a collection has been run — the
`Login` request writes the bearer token straight into the active environment.

To run the collection, copy the example and fill in your own values:

```bash
cp environments/dummyjson-dev.postman_environment.example.json \
   environments/dummyjson-dev.postman_environment.json
```

`accessToken` is left empty on purpose. It is set at runtime by the test script
on the `Login` request and reused by the authenticated requests.

The test credentials for DummyJSON are published in its own documentation at
<https://dummyjson.com/docs/auth>.
