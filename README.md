# Netflix Movies Analyzer

A Java application for loading, processing, and analyzing Netflix movie data from a CSV dataset.

## Description

This project reads and analyzes a Netflix movies dataset (`movies.csv`), enabling data exploration and querying of information about movies and TV shows available on Netflix. The project is built with Java and developed in IntelliJ IDEA.

## Project Structure

```
Netflix/
├── .idea/              # IntelliJ IDEA project settings
├── src/                # Java source files
├── movies.csv          # Netflix movies dataset
├── Netflix.iml         # IntelliJ IDEA module file
└── .gitignore
```

## Dataset

The `movies.csv` file contains information about Netflix content, including:

| Column | Description |
|--------|-------------|
| `show_id` | Unique identifier |
| `type` | Movie or TV Show |
| `title` | Title of the content |
| `director` | Director's name |
| `cast` | Main cast members |
| `country` | Country of production |
| `date_added` | Date added to Netflix |
| `release_year` | Original release year |
| `duration` | Duration (minutes or seasons) |
| `description` | Brief description |
| `listed_in` | Genre(s) |

## Getting Started

### Prerequisites

- Java JDK 8 or higher
- IntelliJ IDEA (recommended) or any other Java IDE

### Installation

1. Clone the repository:
   ```bash
   git clone https://github.com/Simvoli/Netflix.git
   cd Netflix
   ```

2. Open the project in IntelliJ IDEA:
   - Go to **File → Open** and select the project folder
   - IntelliJ will automatically detect the `.iml` configuration

3. Build and run:
   - Find the main class in `src/`
   - Click **Run** or press `Shift + F10`

## Built With

- **Java** — main programming language
- **IntelliJ IDEA** — IDE
- **CSV** — data format for the Netflix dataset

## License

This project is open source and available under the [MIT License](LICENSE).

## Author

**Simvoli** — [GitHub Profile](https://github.com/Simvoli)
