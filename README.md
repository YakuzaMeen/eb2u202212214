# BulkFlow Supply Platform

## Authorship

- **Repository:** https://github.com/YakuzaMeen/eb2u202212214
- **Author:** Oskar Sosa (u202212214)

## Overview

RESTful API built with Java 27, Spring Boot 4.2.0 and MySQL, following Domain-Driven Design. It lets the supply team list raw material silos (`GET /api/v1/material-silos`) and register dispatch orders (`POST /api/v1/dispatch-orders`) without exceeding the available quantity.

## Configuration

Set these environment variables before running (defaults: `localhost`, `3306`, `root`, `root`):

| Variable | Description |
|----------|-------------|
| `DATABASE_USER` | MySQL user |
| `DATABASE_PASSWORD` | MySQL password |

```bash
DATABASE_USER=root DATABASE_PASSWORD=your_password mvn spring-boot:run
```

The `bulkflow_supply_os` schema is created automatically. API docs: `http://localhost:8080/swagger-ui/index.html`
