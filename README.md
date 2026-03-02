# Employee Onboarding System

A simple employee onboarding tracker built with Jmix and Kotlin. This was my first dive into Jmix framework, so expect some rough edges here and there.

## What's This About?

Basically, I needed a way to track new employee onboarding steps. You know the drill - when someone joins, there's always a bunch of stuff they need to complete: setup accounts, read policies, attend training sessions, etc. This app helps keep track of all that.

## Features

- **User Management** - Add employees with their basic info (name, email, department, joining date)
- **Onboarding Steps** - Define reusable onboarding tasks with durations
- **Step Tracking** - Auto-generate onboarding steps for new employees based on their joining date
- **Progress Monitoring** - Check off completed steps and see onboarding status (Not Started, In Progress, Completed)
- **Department Organization** - Group employees by departments

## Tech Stack

- **Jmix 2.7.4** - The main framework (pretty cool once you get the hang of it)
- **Kotlin** - Because Java felt too verbose
- **Spring Boot** - Under the hood
- **Vaadin Flow** - For the UI
- **HSQLDB** - In-memory database (good enough for testing)

## Getting Started

### Prerequisites

- JDK 17 or higher
- That's pretty much it

### Running the App

```bash
./gradlew bootRun
```

Then open your browser and go to `http://localhost:8080`

Default credentials (you'll probably want to change these):
- Username: `admin`
- Password: `admin`

## Project Structure

```
src/main/kotlin/com/company/jmixcrashcourse/
├── entity/              # Data models (User, Step, Department, etc.)
├── security/            # Security config and roles
└── view/                # UI views for different screens
```

## How It Works

1. **Create Departments** - Set up your company departments first
2. **Define Steps** - Create onboarding steps (e.g., "Setup Email" - 1 day, "Security Training" - 3 days)
3. **Add Users** - Create employee records with joining dates
4. **Generate Steps** - Hit the "Generate" button to auto-create onboarding tasks based on joining date
5. **Track Progress** - Check off steps as employees complete them

The system automatically updates the onboarding status based on completed steps.

## Known Issues

- Had some fun converting Java snippets to Kotlin (turns out mixing them doesn't work well)
- The UI could use some polish
- No real authentication beyond the basics

## What I Learned

- Jmix Studio is actually pretty helpful for scaffolding
- Kotlin properties vs Java getters/setters can be tricky in JPA entities
- Vaadin's component model takes some getting used to
- The `@Supply` annotation is picky about matching XML IDs

## Future Ideas

Maybe add:
- Email notifications when steps are due
- File attachments for onboarding documents
- Better reporting/analytics
- Multi-tenant support

## License

Do whatever you want with this. MIT License.

## Contributing

Found a bug? Have a suggestion? Feel free to open an issue or PR. No formal process here - just trying to keep it simple.

---

Built while learning Jmix. Mistakes were made, lessons were learned.
