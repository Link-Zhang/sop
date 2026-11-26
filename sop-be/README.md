# sop-be

## API

### Todo

|   Method   |        URI        |                 Success                 |                Failure                 |
|:----------:|:-----------------:|:---------------------------------------:|:--------------------------------------:|
|  **POST**  |   `/api/todos`    | ✔**201 Created** + `Location` + `{...}` |          ✔**400 Bad Request**          |
|  **GET**   |   `/api/todos`    |     ✔✔**200 OK** + `[]` / `[{...}]`     |                ✔**N/A**                |
|  **GET**   | `/api/todos/{id}` |          ✔**200 OK** + `{...}`          |           ✔**404 Not Found**           |
| **PATCH**  | `/api/todos/{id}` |          ✔**200 OK** + `{...}`          | ✔**400 Bad Request**/**404 Not Found** |
| **DELETE** | `/api/todos/{id}` |           ✔**204 No Content**           |           ✔**404 Not Found**           |

### BP

|   Method   |       URI       |                 Success                 |                Failure                 |
|:----------:|:---------------:|:---------------------------------------:|:--------------------------------------:|
|  **POST**  |   `/api/bps`    | ✔**201 Created** + `Location` + `{...}` |          ✔**400 Bad Request**          |
|  **GET**   |   `/api/bps`    |     ✔✔**200 OK** + `[]` / `[{...}]`     |                ✔**N/A**                |
|  **GET**   | `/api/bps/{id}` |          ✔**200 OK** + `{...}`          |           ✔**404 Not Found**           |
| **PATCH**  | `/api/bps/{id}` |          ✔**200 OK** + `{...}`          | ✔**400 Bad Request**/**404 Not Found** |
| **DELETE** | `/api/bps/{id}` |           ✔**204 No Content**           |           ✔**404 Not Found**           |

