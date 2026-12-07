# BP-01 — Front-end and back-end integration review

Baselines: BlogPessoal 2510ff908ea198b3ccce0a1606b65e899f8c3e8a; FrontBlogPessoal 56f17cde21a2323c5a2c94dbdf5623c721bee40b.

The back end is a Java 11/Spring Boot 2.6.0 application with JPA, Spring Security and REST controllers for posts, topics and users. The front end is Angular 13.2 with login and registration routes. Its inspected component implementations have no API calls, and neither environment file defines an API base URL. Thus intended conceptual pairing is plausible, but working integration is not established.

| UI capability | Back-end contract | Integration state |
| --- | --- | --- |
| Sign in | POST /usuarios/logar | Not wired in inspected component |
| Register | POST /usuarios/cadastrar | Not wired in inspected component |
| Posts | /postagens | No corresponding API service found in source inventory |
| Topics | /temas | No corresponding API service found in source inventory |

If modernized, first define the API/authentication contract, update supported runtime/dependency versions, use synthetic fixtures and an isolated database, and validate client/server contracts without accessing any old deployment. No live endpoints or databases were contacted. Build and integration tests are not claimed as executed. Recommend retaining as historical learning material or archiving both together after human decision, rather than investing before the five prioritized portfolio projects. No archival is performed here.
