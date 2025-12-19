# Smart Pet Manager UI

A simple **Angular frontend application** for managing **Pets and Owners**. 
This project connects to a Spring Boot backend (currently running locally on `http://localhost:8080`) and can later be configured with an **AWS-hosted backend URL**.


## **Project Overview**

- **Owners Section**
  - Add a new owner with Name, Phone, Address.
  - View all owners in a table.

- **Pets Section**
  - Add a new pet with Name, Type, Age, and select an owner.
  - View all pets in a table with their owner info.

- **Frontend Framework**: Angular  
- **Styling**: Bootstrap  
- **Backend**: Spring Boot REST API  
- **HTTP Client**: Angular HttpClient  

---

## **Folder Structure**
src/
├── app/
│ ├── app.ts
│ ├── app.html
│ ├── app.css
│ ├── owners/
│ │ ├── owners.ts
│ │ ├── owners.html
│ │ ├── owners.css
│ ├── pets/
│ │ ├── pets.ts
│ │ ├── pets.html
│ │ ├── pets.css
│ └── services/
│ ├── owner.service.ts
│ └── pet.service.ts

## **Installation**

1. Clone the repository:

git clone <your-repo-url>
cd smart-pet-manager-ui

2. Install dependencies:

npm install


3. Run the development server:

ng serve


4. Open your browser at http://localhost:4200.

5. 
### Configuration for AWS Backend

1. The application points to the local backend:

// owner.service.ts
private apiUrl = 'http://localhost:8080/api/owners';

// pet.service.ts
private apiUrl = 'http://localhost:8080/api/pets';

2. When your backend is deployed on AWS, replace the URLs with your AWS endpoint:

private apiUrl = 'https://<your-aws-url>/api/owners';
private apiUrl = 'https://<your-aws-url>/api/pets';
### Dependencies

Angular 16+

Bootstrap 5+

RxJS

Angular FormsModule & HttpClientModule

### How to Use

Start the backend API (Spring Boot or AWS endpoint).

Run ng serve for the frontend.

Use the UI to add owners and pets, and see the tables update dynamically.
