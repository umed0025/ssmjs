# ssmjs
json japanese string request response check.

requires JDK 17 or later, and Tomcat 11 (Servlet 6.1).

how to use.

```
git clone https://github.com/umed0025/ssmjs
cd ssmjs
mvn package
```

deploy /target/ssmjs.war tomcat server
access to http://localhost:8080/ssmjs/

press both buttons on the page to compare the two APIs below. both return the request JSON as is, and the only difference is `produces`.

| API | `produces` | response to `Accept: */*` |
|---|---|---|
| `POST /test/ng` | none | garbled (`???`, ISO-8859-1) |
| `POST /test/ok` | `application/json;charset=UTF-8` | japanese string as sent |
