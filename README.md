# 🏋️‍♂️ BMI Calculator

A simple, user-friendly **Body Mass Index (BMI)** calculator built with **Java** and **JavaFX**, designed using **Scene Builder**. Supports both **Metric** (cm/kg) and **Imperial** (in/lbs) units, with real-time result display, progress bar visualization, and category coloring.

---

## 🖼️ Preview

![BMI Calculator Screenshot](/screenshots/bmi-screenshot.png)  
*(Add your actual screenshot here later – e.g. upload to repo and update the link)*

Dark-themed interface showing BMI result, category progress bar, and unit selection.

---

## 🛠️ Prerequisites

Before running the application, make sure you have:

- **JDK 25** (or a compatible recent version — tested on 25)
- **IDE** (recommended: IntelliJ IDEA, Eclipse, or VS Code)
- **JavaFX SDK** ([Download here](https://gluonhq.com/products/javafx/) — extract to a folder like `C:\javafx-sdk` or `/home/user/javafx-sdk`)
- **Scene Builder** (optional — for editing the `.fxml` UI)

---

## 🚀 Setup & Installation

### 1. Clone the Repository

```bash
git clone https://github.com/bray-hiramis/bmi-calculator.git
cd BMI-Calculator
```

### 2. Open in Your IDE

- IntelliJ IDEA (easiest):
	- Open → select the project folder
	- It should detect the JavaFX nature automatically if modules are set up

- Eclipse or VS Code:
	- Import as existing project
	- Make sure JavaFX is on the module path (see below)


### 3. Configure JavaFX (important!)

Add these VM arguments to your run configuration:
```
text--module-path "/path/to/javafx-sdk/lib" --add-modules javafx.controls,javafx.fxml
```

Example (Linux/macOS):
```
--module-path "/home/user/javafx-sdk/lib" --add-modules javafx.controls,javafx.fxml
```
Example (Windows):
```
--module-path "C:\javafx-sdk\lib" --add-modules javafx.controls,javafx.fxml
```

If you see native access warnings (Java 17+), also add:
```
--enable-native-access=javafx.graphics
```

Tip: In IntelliJ → Edit Configurations → Application → VM options field → paste the line above.

### 4. Run the Application

- Main class: application.Main (or whatever your launcher class is named)
- Right-click → Run 'Main.main()'
- The window should launch with the calculator ready!


## ✨ Features

- Metric (cm & kg) and Imperial (in & lbs) support
- Real-time BMI calculation on button click
- Visual progress bar with color-coded categories:
	- Underweight (< 18.5) → red
	- Normal (18.5–24.9) → green
	- Overweight (25–29.9) → yellow
	- Obese (≥ 30) → red

- Input validation (shows message for invalid numbers)
- Clean dark-themed UI designed in Scene Builder


## Author
**Bray Hiramis**
GitHub Profile → https://github.com/bray-hiramis

## About
A beginner-friendly JavaFX project to calculate and visualize BMI — built while following BroCode's JavaFX tutorial.
Feel free to fork, improve, or use it as a reference for your own JavaFX apps!
Happy coding! 🚀