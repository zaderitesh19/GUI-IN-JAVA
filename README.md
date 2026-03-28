# Greeting App

A simple Java Swing desktop application that asks for the user's name and displays a personalized greeting.

## Overview

This project creates a small graphical user interface using Java Swing. The app opens a window titled **"Project 1 - Greeting App"** where the user can:

- Enter their name
- Click the **Say Hello** button
- Receive a personalized greeting message

If the name field is left empty, the app shows a warning dialog and asks the user to enter a name first.

## Features

- Clean Java Swing GUI
- Personalized greeting message
- Input validation for empty names
- Warning popup using `JOptionPane`
- Uses the system look and feel for a more native appearance

## Technologies Used

- Java
- Java Swing
- AWT

## Project File

- `main.java` - contains the full source code for the GUI application

## How It Works

1. The application starts and opens a Swing window.
2. The user types their name into the text field.
3. The user presses **Say Hello** or hits **Enter**.
4. The app displays:

```text
Hello, [name]! Nice to meet you.
```

5. If no name is entered, the app shows a warning message instead.

## Requirements

- Java JDK 8 or later

## How to Compile and Run

### Compile

```bash
javac main.java
```

### Run

```bash
java main
```

## Example

If the user enters:

```text
Alex
```

The app will display:

```text
Hello, Alex! Nice to meet you.
```

## Purpose

This project is a beginner-friendly example of building a desktop GUI application in Java using Swing components such as:

- `JFrame`
- `JPanel`
- `JLabel`
- `JTextField`
- `JButton`
- `JOptionPane`



Created as a simple Java GUI project.
