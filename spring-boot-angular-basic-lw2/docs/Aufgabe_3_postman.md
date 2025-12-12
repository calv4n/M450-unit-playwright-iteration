## Aufgabe 3 – (Postman Lasttest)

Ich habe das Backend lokal auf `http://localhost:8081` laufen lassen. In Postman habe ich eine Environment mit `baseUrl=http://localhost:8081` angelegt und eine Collection mit zwei Requests erstellt:

- GET `{{baseUrl}}/students`  
  - Test: Status 200, Body hat Einträge.
- POST `{{baseUrl}}/students`  
  - Header: `Content-Type: application/json`  
  - Body: `{"name":"Load User {{timestamp}}","email":"load{{timestamp}}@tbz.ch"}`  
  - Test: Status 200/201.

Für Last habe ich den Collection Runner benutzt (z.B. 100 Iterationen, optional 10–50 ms Delay). Beide Requests liefen pro Iteration, keine Fehler, Zeiten pro Request kamen aus dem Runner.
