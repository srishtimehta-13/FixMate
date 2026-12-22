# FixMate — Smart Home Services & Repair Marketplace

A Spring Boot REST API project for managing customer profiles and home repair requests. Customers can maintain their profiles and create repair requests associated with their accounts.

## 1. Technology Stack

- Java 21
- Spring Boot 4.2.0
- Spring Data JPA
- Hibernate
- PostgreSQL
- Maven
- REST APIs
- Jakarta Bean Validation

## 2. Project Structure

Base package: `edu.sst.homerepairservicehub`

The application contains two main modules:

### CustomerProfile
Manages customer information:
- Customer name
- Unique contact email
- Description
- Service area
- Area tags

### RepairRequest
Manages home repair requests:
- Request title
- Problem description
- Category tags
- Associated customer ID

Each repair request belongs to an existing customer profile.

## 3. Database Configuration

Create a PostgreSQL database:

```sql
CREATE DATABASE homerepairservicehub;
```

Configure the database connection in `src/main/resources/application.properties`.

The database password is read from the `DB_PASSWORD` environment variable. Do not commit database credentials to Git.

### Set the password in PowerShell

```powershell
$securePassword = Read-Host "Enter your existing PostgreSQL password" -AsSecureString
$env:DB_PASSWORD = [System.Net.NetworkCredential]::new("", $securePassword).Password
```

### Run the application

```powershell
.\mvnw.cmd spring-boot:run
```

Application base URL:

`http://localhost:8080`

## 4. API Endpoints

### Customer Profile APIs

Base path: `/api/profiles`

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/profiles` | Create a customer profile |
| GET | `/api/profiles` | Retrieve all profiles |
| GET | `/api/profiles/{id}` | Retrieve a profile by ID |
| PUT | `/api/profiles/{id}` | Replace a profile |
| PATCH | `/api/profiles/{id}` | Partially update a profile |
| GET | `/api/profiles/search?tag={tag}` | Search profiles by tag |

Example create request:

```json
{
  "name": "Sam Patel",
  "email": "sam@example.test",
  "description": "Customer in North District",
  "serviceArea": "North District",
  "tags": ["north-district"]
}
```

### Repair Request APIs

Base path: `/api/listings`

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/listings` | Create a repair request |
| GET | `/api/listings` | Retrieve all repair requests |
| GET | `/api/listings/{id}` | Retrieve a request by ID |
| PUT | `/api/listings/{id}` | Replace a repair request |
| PATCH | `/api/listings/{id}` | Partially update a request |
| GET | `/api/listings/search?tag={tag}` | Search requests by category tag |
| GET | `/api/listings/by-owner/{ownerId}` | Retrieve requests belonging to a customer |

Example create request:

```json
{
  "title": "Leaking kitchen tap",
  "problem": "Kitchen tap leaks at the base",
  "categoryTags": ["plumbing"],
  "customerId": 5
}
```

## 5. DTO Design

The application uses separate Data Transfer Objects for each module.

Each module has:

- CreateRequest DTO
- ReplaceRequest DTO
- PatchRequest DTO
- Response DTO

Entities are used for persistence, while controllers accept request DTOs and return response DTOs.

This keeps the API layer separate from the database entity layer.

## 6. Update Behavior

### PUT
Replaces the complete editable state of an existing resource. All required fields must be supplied.

### PATCH
Updates only the supplied fields. Fields omitted or supplied as `null` remain unchanged.

An empty description or problem string can be used to clear that text field where validation permits it. An empty tag list clears the corresponding tags.

Generated IDs and the existing customer relationship are preserved during updates unless the request explicitly changes the supported relationship field.

## 7. Search Behavior

- Searches match complete tags rather than partial words.
- Tag matching is case-insensitive.
- Duplicate results are eliminated.
- An empty search result returns an empty JSON array.
- Customer profile search searches profile tags, not the service-area field.

## 8. Relationship and Validation

- Each customer profile has a generated database ID.
- Customer email addresses must be unique.
- Each repair request must reference an existing customer profile.
- Repair requests are retrieved using their associated customer ID.
- Invalid request data returns HTTP 400.
- Missing profiles, requests, or owners return HTTP 404.
- Duplicate customer email returns HTTP 409.
- Successful creation returns HTTP 201.
- Successful reads and updates return HTTP 200.

## 9. Verification

The following scenarios were tested using Thunder Client:

- Customer profile creation and retrieval.
- Repair request creation and retrieval.
- Profile and repair request PUT updates.
- Profile and repair request PATCH updates.
- Profile tag search.
- Repair request category tag search.
- Case-insensitive tag matching.
- Empty search results.
- Retrieval of repair requests by owner.
- Duplicate email handling.
- Invalid email validation.
- Missing profile and repair request handling.
- Unknown owner handling.
- PostgreSQL persistence after application restart.

### Assignment demonstration data

Customer:
- Name: Sam Patel
- Email: sam@example.test
- Description: Customer in North District
- Tag: north-district

Repair request:
- Title: Leaking kitchen tap
- Problem: Kitchen tap leaks at the base
- Category tag: plumbing
- Customer ID: 5

The customer profile and repair request were successfully retrieved after restarting the application, confirming database persistence.

## 10. Running Tests and Compilation

Compile the project:

```powershell
.\mvnw.cmd clean compile
```

Run the application:

```powershell
.\mvnw.cmd spring-boot:run
```

Use Thunder Client or another REST API client to execute the endpoint checklist.

## 11. Repository

GitHub repository:

https://github.com/srishtimehta-13/FixMate

