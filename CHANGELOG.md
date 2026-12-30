# rimfrost-adapter-referensdata changelog

Changelog of rimfrost-adapter-referensdata.

## 1.2.0 (2026-12-29)

### Features

-  lägg till dep-check workflow för interna beroenden ([fe3ad](https://github.com/Forsakringskassan/rimfrost-adapter-referensdata/commit/fe3ad097116a0d5) Ulf Slunga)  

## 1.1.6 (2026-12-28)

### Bug Fixes

-  **deps**  update dependency com.fasterxml.jackson.datatype:jackson-datatype-jsr310 to v2.23.1 ([6e077](https://github.com/Forsakringskassan/rimfrost-adapter-referensdata/commit/6e077e10b4e7fac) renovate[bot])  
-  revert Referensdata.id and adapter methods from UUID to String ([5d53b](https://github.com/Forsakringskassan/rimfrost-adapter-referensdata/commit/5d53bc3a697b873) Ulf Slunga)  

## 1.1.5 (2026-12-21)

### Bug Fixes

-  add server.verify() to assert each adapter method calls the correct URL ([b16c9](https://github.com/Forsakringskassan/rimfrost-adapter-referensdata/commit/b16c9110bc40445) Ulf Slunga)  
-  update to rimfrost-service-referensdata-openapi 1.1.4 ([1374d](https://github.com/Forsakringskassan/rimfrost-adapter-referensdata/commit/1374de531d81495) Ulf Slunga)  
-  **deps**  update dependency io.quarkus:quarkus-bom to v3.40.2 ([c84c3](https://github.com/Forsakringskassan/rimfrost-adapter-referensdata/commit/c84c318ec4ac764) renovate[bot])  
-  **deps**  update dependency io.quarkus:quarkus-bom to v3.40.1.2 ([1df41](https://github.com/Forsakringskassan/rimfrost-adapter-referensdata/commit/1df411c184ab8e7) renovate[bot])  

### Dependency updates

- update dependency org.wiremock:wiremock to v3.13.3 ([1caf1](https://github.com/Forsakringskassan/rimfrost-adapter-referensdata/commit/1caf19fa723a309) renovate[bot])  
- update forsakringskassan/.github digest to 28e041c ([e38eb](https://github.com/Forsakringskassan/rimfrost-adapter-referensdata/commit/e38ebc6aea3fe80) renovate[bot])  
- update forsakringskassan/.github digest to 1c8b290 ([903fe](https://github.com/Forsakringskassan/rimfrost-adapter-referensdata/commit/903feaef73f3c95) renovate[bot])  
## rimfrost-1_3 (2026-11-11)

## 1.1.4 (2026-11-11)

### Bug Fixes

-  Add support for ignoring unknown json properties ([c741d](https://github.com/Forsakringskassan/rimfrost-adapter-referensdata/commit/c741d988db717d9) Lars Persson)  
-  **deps**  update dependency io.quarkus:quarkus-bom to v3.40.1.1 ([5eee1](https://github.com/Forsakringskassan/rimfrost-adapter-referensdata/commit/5eee159ca05e071) renovate[bot])  

### Dependency updates

- update forsakringskassan/.github digest to cbc0db8 ([c3921](https://github.com/Forsakringskassan/rimfrost-adapter-referensdata/commit/c3921794807aeb6) renovate[bot])  
## 1.1.3 (2026-10-28)

### Bug Fixes

-  consolidate workflows and bump openapi spec to 1.1.2 ([b6861](https://github.com/Forsakringskassan/rimfrost-adapter-referensdata/commit/b68612b0cfaddb3) Ulf Slunga)  
-  **deps**  update dependency org.immutables:bom to v2.12.3 ([51976](https://github.com/Forsakringskassan/rimfrost-adapter-referensdata/commit/519769a3719c7f8) renovate[bot])  
-  **deps**  update dependency se.fk.maven:fk-maven-parent to v1.12.0 ([48ab0](https://github.com/Forsakringskassan/rimfrost-adapter-referensdata/commit/48ab0cd2b6bdcef) renovate[bot])  
-  **deps**  update dependency io.quarkus:quarkus-bom to v3.40.1 ([2268b](https://github.com/Forsakringskassan/rimfrost-adapter-referensdata/commit/2268b3fac9ef342) renovate[bot])  

### Dependency updates

- update forsakringskassan/.github digest to cbd74f1 ([8deff](https://github.com/Forsakringskassan/rimfrost-adapter-referensdata/commit/8deffb93107f943) renovate[bot])  
- update dependency org.apache.maven.plugins:maven-compiler-plugin to v3.16.0 ([0bfd7](https://github.com/Forsakringskassan/rimfrost-adapter-referensdata/commit/0bfd725b56ff80e) renovate[bot])  
- pin forsakringskassan/.github action to bfb01f7 ([c2559](https://github.com/Forsakringskassan/rimfrost-adapter-referensdata/commit/c25592bcf2a898b) renovate[bot])  
## 1.1.2 (2026-09-21)

### Bug Fixes

-  Bump rimfrost-service-referensdata-openapi version ([abcd0](https://github.com/Forsakringskassan/rimfrost-adapter-referensdata/commit/abcd098ba259f3d) Lars Persson)  

### Dependency updates

- add renovate.json ([ee47d](https://github.com/Forsakringskassan/rimfrost-adapter-referensdata/commit/ee47da9c9a0bd61) renovate[bot])  
## 1.1.1 (2026-06-24)

### Bug Fixes

-  Close client instance ([c8a3d](https://github.com/Forsakringskassan/rimfrost-adapter-referensdata/commit/c8a3d95eaa51a92) Lars Persson)  

## rimfrost-1.1 (2026-06-03)

### Bug Fixes

-  bump rimfrost-service-referensdata-openapi-jaxrs-spec to 1.0.1 ([5fbea](https://github.com/Forsakringskassan/rimfrost-adapter-referensdata/commit/5fbea4d270aab60) Ulf Slunga)  

## 1.0.2 (2026-05-06)

### Bug Fixes

-  Add support for responding with NOT_FOUND error code ([ed447](https://github.com/Forsakringskassan/rimfrost-adapter-referensdata/commit/ed447db41f90321) Lars Persson)  

## 1.0.1 (2026-05-04)

### Bug Fixes

-  tester av custom exceptions ([9f55c](https://github.com/Forsakringskassan/rimfrost-adapter-referensdata/commit/9f55c172a3d2f8b) Ulf Slunga)  
-  throwing ReferensdataException. ([f1039](https://github.com/Forsakringskassan/rimfrost-adapter-referensdata/commit/f1039c68340ad5a) Ulf Slunga)  

## 1.0.0 (2026-04-29)

### Breaking changes

-  release 1.0 ([989df](https://github.com/Forsakringskassan/rimfrost-adapter-referensdata/commit/989df18dbc454d3) Lars Persson)  

### Features

-  release 1.0 ([989df](https://github.com/Forsakringskassan/rimfrost-adapter-referensdata/commit/989df18dbc454d3) Lars Persson)  

### Bug Fixes

-  Bump rimfrost-service-referensdata-openapi to released version ([ef604](https://github.com/Forsakringskassan/rimfrost-adapter-referensdata/commit/ef604da710795af) Lars Persson)  

## 0.0.1 (2026-04-10)

### Bug Fixes

-  Add initial version of referensdata adapter ([cafe6](https://github.com/Forsakringskassan/rimfrost-adapter-referensdata/commit/cafe6cf15d77e3d) Lars Persson)  

### Other changes

**Initial commit**


[d47f4](https://github.com/Forsakringskassan/rimfrost-adapter-referensdata/commit/d47f4500c6666dc) larpersso *2026-04-10 06:08:49*


