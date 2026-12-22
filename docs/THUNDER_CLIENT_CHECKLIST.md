# FixMate — Thunder Client API Testing Checklist

Base URL: `http://localhost:8080`

Use Thunder Client in VS Code. Select JSON as the body type for POST, PUT, and PATCH requests.

## 1. Customer Profile APIs

| # | Method | Endpoint | Expected result |
|---|---|---|---|
| 1 | POST | `/api/profiles` | 201 Created |
| 2 | GET | `/api/profiles` | 200 OK |
| 3 | GET | `/api/profiles/5` | 200 OK |
| 4 | PUT | `/api/profiles/5` | 200 OK |
| 5 | PATCH | `/api/profiles/5` | 200 OK |
| 6 | GET | `/api/profiles/search?tag=painting` | 200 OK |
| 7 | GET | `/api/profiles/search?tag=PAINTING` | 200 OK |
| 8 | GET | `/api/profiles/search?tag=unknown-tag` | 200 OK, empty array |
| 9 | GET | `/api/profiles/999` | 404 Not Found |
| 10 | POST | `/api/profiles` with duplicate email | 409 Conflict |
| 11 | POST | `/api/profiles` with invalid email | 400 Bad Request |

## 2. Repair Request APIs

| # | Method | Endpoint | Expected result |
|---|---|---|---|
| 1 | POST | `/api/listings` | 201 Created |
| 2 | GET | `/api/listings` | 200 OK |
| 3 | GET | `/api/listings/5` | 200 OK |
| 4 | PUT | `/api/listings/5` | 200 OK |
| 5 | PATCH | `/api/listings/5` | 200 OK |
| 6 | GET | `/api/listings/search?tag=plumbing` | 200 OK |
| 7 | GET | `/api/listings/search?tag=PLUMBING` | 200 OK |
| 8 | GET | `/api/listings/search?tag=unknown-tag` | 200 OK, empty array |
| 9 | GET | `/api/listings/by-owner/5` | 200 OK |
| 10 | GET | `/api/listings/999` | 404 Not Found |
| 11 | GET | `/api/listings/by-owner/999` | 404 Not Found |

## 3. Relationship Verification

Create a customer profile first:

```json
{
  "name": "Sam Patel",
  "email": "sam@example.test",
  "description": "Customer in North District",
  "serviceArea": "North District",
  "tags": ["north-district"]
}
```

Use the generated customer ID when creating the repair request:

```json
{
  "title": "Leaking kitchen tap",
  "problem": "Kitchen tap leaks at the base",
  "categoryTags": ["plumbing"],
  "customerId": 5
}
```

Verify:

- The repair request contains the correct customer ID.
- Searching by owner returns the associated repair request.
- An unknown customer ID returns 404.

## 4. Persistence Verification

1. Create a customer profile and repair request.
2. Stop the Spring Boot application.
3. Restart the application.
4. Retrieve both records using their IDs.
5. Retrieve the repair requests using the owner's ID.

Expected: All previously saved records remain available.

## 5. Important HTTP Status Codes

| Status | Meaning |
|---|---|
| 200 | Successful retrieval or update |
| 201 | Resource successfully created |
| 400 | Invalid request data |
| 404 | Requested resource or owner not found |
| 409 | Duplicate customer email |

## 6. PATCH Verification

When testing PATCH:

- Change only one field.
- Confirm the changed field is updated.
- Confirm all other fields remain unchanged.
- Confirm the generated ID remains unchanged.

Null or omitted fields are treated as unchanged by the current API implementation.