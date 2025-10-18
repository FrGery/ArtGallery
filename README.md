# Angular-Spring exam practice: Art gallery

### Preparation

- Clone the repository to your computer
- Commit your changes frequently!
- Go through the whole description before starting it

### What are the rules?

- please work individually
- ChatGPT and Phind usages are allowed
- Be careful when copy-pasting parts from previous projects
- Take your time to plan your software (domain objects, software layers, urls, components etc.)
- Always check the acceptance criteria before finishing a user story
- You can complete the user stories in any order you want

### Technical requirements

- Use a Maven project
- Use SpringBoot with JPA
- Use MySQL to store the data
- Use Bootstrap to make it cool looking, create a navigation bar
- Use Logback to log what is happening
- Use Angular for frontend

### Brief description

### User stories

#### _0\. Backlog item: Config (2 point)_

- Create the project layout (necessary folders and packages)
- Create the database
- Create the angular app
- Add required css and js files (for example: Bootstrap)

#### _1\. US: Create new techinque (11 points)_

As a user, I want to create a new Technique that is stored in a persistent database (MySQL), so I can store my art techique in long term.

Category properties/fields:

- technique (String, mandatory) - cannot have the same content twice

**Acceptance criteria:**

- There is a link on the navigation bar that navigates to the "Add new technique" page
- The form has all necessary fields and a Save button
- If there is NO validation error, the technique data is stored in the database (use DTOs)
- The input is validated and validation errors displayed under the input fields
- Server logging: "new technique is created" is logged to the console

#### _2\. US: Create new Artwork (22 points)_

As a user, I want to add new screenings that are stored in a persistent database (like Mysql)

Screening properties/fields:

- Artist (String, mandatory)
- Art title (String, optional)
- Picture URL (String, mandatory)
- Technique, that is chosen from a select list (type: Technique, mandatory)
- TimeStamp (LocalDateTime, not given by user, but server sets it)

**Acceptance criteria:**

- There is a link on the navigation bar that navigates to the "New Artwork" page
- The form has all necessary fields and a Save button
- The available technique are displayed as options (in the select input field) - one Artwork can involve several techniques!
- If there is NO validation error, the screening data is stored in the database (use DTOs)
- The input is validated and validation errors are shown under the input fields
- Server logging: "New artwork added" is logged to the console

#### _3\. US: Artwork list (10 points)_

As a user, I want to see all artwork in a list sorted in descending order by timeStamp. So I can see recent Artworks.

Artwork's fields to display in the list:

- artist
- technique's name
- title, if it’s not empty
- PictureUrl

**Acceptance criteria:**

- There is a link on the navigation bar that navigates to the "Gallery" page
- The order of artworks is correct
- The artworks are displayed with all fields, use Bootsrap card
- Hint: use this basic structure (and more template from Bootstrap documentation)

```html
<div class="container">
  <div class="d-flex flex-wrap gap-3">
    <div class="card" style="width: 18rem;">
      ...
    </div>
  </div>
</div>
```
- After saving a techinque, the user is redirected here to the Gallery page
- Server logging: "Gallery page is requested" is logged to the console

**NOT list:**
- there is no "modify artworks" and "delete artworks" function
