# API Endpoint Examples (Markdown)

## Base Path

```
/api/test
```

---

#  Insert Default Test Data

**POST `/api/test/admin/insert-default`**

Seeds DB with `DatabaseSeeder`.

```bash
curl -X POST http://localhost:8080/api/test/admin/insert-default
``` 

HTTP Example

```http
POST /api/test/admin/insert-default HTTP/1.1
Host: localhost:8080
```

Response

```
200 OK
(no body)
```

---

# Get addresses by state

**GET `/api/test/address/{state}`**

Returns a list of `AddressView`.

Example Request

```
GET /api/test/address/CA
```

cURL

```bash
curl http://localhost:8080/api/test/address/CA
```

Example Response (JSON)

```json
[
  {
    "street": "123 Sunset Blvd",
    "city": "Los Angeles",
    "state": "CA"
  },
  {
    "street": "555 Ocean Drive",
    "city": "San Diego",
    "state": "CA"
  }
]
```

---

# Get person by last name

**GET `/api/test/person/lastname/{name}`**

Returns a **projection**: `PersonView`.

Example Request

```
GET /api/test/person/lastname/Anderson
```

cURL

```bash
curl http://localhost:8080/api/test/person/lastname/Anderson
```

Example Response (JSON)

```json
{
  "firstName": "John",
  "lastName": "Anderson",
  "age": 32
}
```

---

# Get person by first name

**GET `/api/test/person/firstname/{name}`**

Returns DTO: `PersonDto`.

Example Request

```
GET /api/test/person/firstname/John
```

cURL

```bash
curl http://localhost:8080/api/test/person/firstname/John
```

Example Response (JSON)

```json
{
  "id": 4,
  "firstName": "John",
  "lastName": "Anderson",
  "address": {
    "street": "123 Sunset Blvd",
    "city": "Los Angeles",
    "state": "CA"
  }
}
```
