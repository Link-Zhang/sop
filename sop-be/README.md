# sop-be

## API

### Todo

|   Method   |      URI      |                 Success                 |                Failure                 |
|:----------:|:-------------:|:---------------------------------------:|:--------------------------------------:|
|  **POST**  |   `/todos`    | ✔**201 Created** + `Location` + `{...}` |          ✔**400 Bad Request**          |
|  **GET**   |   `/todos`    |     ✔✔**200 OK** + `[]` / `[{...}]`     |                ✔**N/A**                |
|  **GET**   | `/todos/{id}` |          ✔**200 OK** + `{...}`          |           ✔**404 Not Found**           |
| **PATCH**  | `/todos/{id}` |          ✔**200 OK** + `{...}`          | ✔**400 Bad Request**/**404 Not Found** |
| **DELETE** | `/todos/{id}` |           ✔**204 No Content**           |           ✔**404 Not Found**           |
