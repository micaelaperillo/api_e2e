# API End to End

1. Open API con una nueva API para retornar todas las single conversions que se hicieron (persistidas)
2. Código en Controller, Use case, repository, etc.
3. Un Integration test de la API (con @SpringBootTest) y wiremock que solo mockee la API externa y valide e2e todo el código.