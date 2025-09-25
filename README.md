# Guide

## How to Run Tests

To run the tests, execute:

```bash
mvn test
```

### Default Configuration

* Default URL: `http://3.68.165.45`
* Default number of threads: `3`

### Overriding Parameters

You can override the default URL and number of threads by passing properties to Maven:

```bash
mvn test -DtestUrl=http://your-url.com -Dthreads=5
```

* `-Durl` → specify a custom URL
* `-Dthreads` → specify the number of threads for parallel execution