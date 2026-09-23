# Autism Aware — Demo Project

A small, original educational demo with two independent parts:

- **`java/AutismScreeningTest.java`** — a console program that asks a few
  behavior-based questions and prints a score + short report.
- **`web/`** — a static 3-page HTML/CSS mockup of the same idea (home page,
  a test question screen, a sample report screen).

This is a simplified learning project, not a medical tool.

## Running the Java program

You need a JDK installed (not just a JRE) so that `javac` is available.

```bash
cd java
javac AutismScreeningTest.java
java AutismScreeningTest
```

Answer each question with a number from 1–4 when prompted.

## Viewing the web pages

No server or build step needed — just open the file in a browser:

```
web/index.html
```

or double-click `index.html` in your file explorer.

## Project structure

```
autism-awareness-app/
├── README.md
├── java/
│   └── AutismScreeningTest.java
└── web/
    ├── index.html
    ├── test.html
    ├── report.html
    └── style.css
```

## Suggested next commits (for a real commit history)

- Add a 4th HTML page listing "common symptoms" content
- Make the web test page interactive with JavaScript and wire it to real scoring
- Add unit tests for `scoreAnswer()` in the Java program
- Add screenshots to this README
