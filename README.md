# ToDo CLI

A simple command-line todo list application built in Java.

## Features

- Add tasks with descriptions
- List all tasks with their status
- Update task details
- Delete tasks
- Update task status (to-do, in-progress, done)
- Persistent storage using JSON

## Prerequisites

- Java 17 or higher
- Maven 3.6+

## Installation

1. Clone the repository:
```bash
git clone <your-repo-url>
cd ToDo_CLI
```

2. Build the project:
```bash
mvn clean package
```

3. Make the wrapper script executable:
```bash
chmod +x todo.sh
```

## Usage

### Using the wrapper script (recommended):
```bash
./todo.sh <command> [arguments]
```

### Using Java directly:
```bash
java -jar target/ToDo_CLI-1.0-SNAPSHOT.jar <command> [arguments]
```

## Commands

### Add a new task
```bash
./todo.sh add "Task description"
```

### List all tasks
```bash
./todo.sh list
```

### Update a task
```bash
./todo.sh update <task-id> "New description"
```

### Delete a task
```bash
./todo.sh delete <task-id>
```

### Update task status
```bash
./todo.sh status-update <task-id> <status>
```
Valid statuses: `to-do`, `in-progress`, `done`

### Help
```bash
./todo.sh help
```

## Data Storage

Tasks are stored in `~/.todo-cli/todo_list.json`. This file is automatically created when you add your first task.

## Example Workflow

```bash
# Add a new task
./todo.sh add "Create New CodeReviewer In Java"
# Output: 1    Create New CodeReviewer In Java    to-do

# Update status to in-progress
./todo.sh status-update 1 in-progress

# List all tasks
./todo.sh list

# Mark as done
./todo.sh status-update 1 done

# Delete the task
./todo.sh delete 1
```

## Development

### Project Structure
```
ToDo_CLI/
├── src/
│   └── main/
│       ├── java/
│       │   └── org/cli/todo/
│       │       ├── Constants.java
│       │       ├── Task.java
│       │       ├── ToDo.java (Main class)
│       │       ├── CommandParser.java
│       │       └── command/
│       │           ├── Command.java
│       │           ├── AddCommand.java
│       │           ├── ListCommand.java
│       │           ├── UpdateCommand.java
│       │           ├── DeleteCommand.java
│       │           ├── StatusUpdateCommand.java
│       │           └── HelpCommand.java
│       └── resources/
├── pom.xml
└── todo.sh (wrapper script)
```

### Building from source
```bash
mvn clean compile
mvn package
```

## License

This project is open source and available for personal use.

## Project URL

[ToDo_CLI](https://github.com/dudejaabhinav/ToDo_CLI)<br>
[Roadmap.sh Task Tracker](https://roadmap.sh/projects/task-tracker)