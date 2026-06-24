# 2D-Shapes-Java
# GUI Shape Generator

## Overview

GUI Shape Generator is a Java AWT-based desktop application that allows users to generate graphical shapes with customizable dimensions, colors, and styles.

Users can create:

* Circle
* Rectangle
* Square

The application provides options to:

* Draw filled shapes
* Draw hollow shapes
* Select custom RGB colors
* Input dimensions through a graphical interface

The project demonstrates the use of:

* Java AWT Components
* Event Handling
* Graphics Class
* Anonymous Inner Classes
* Window Events
* Color Manipulation

---

## Features

### Shape Generation

The application supports three shapes:

#### Circle

* User enters radius.
* Circle is drawn using the specified radius.

#### Rectangle

* User enters:

  * Length
  * Breadth

#### Square

* User enters side length.

---

### Shape Styles

Two drawing modes are available:

#### Filled

Draws a solid colored shape.

#### Hollow

Draws only the outline of the shape.

---

### Color Selection

Users can create any RGB color combination.

Each RGB component can be selected from:

* 0 to 255

Components:

* Red
* Green
* Blue

Example:

| Red | Green | Blue | Result |
| --- | ----- | ---- | ------ |
| 255 | 0     | 0    | Red    |
| 0   | 255   | 0    | Green  |
| 0   | 0     | 255  | Blue   |
| 255 | 255   | 0    | Yellow |

---

## Technologies Used

| Technology     | Purpose                 |
| -------------- | ----------------------- |
| Java           | Programming Language    |
| AWT            | GUI Components          |
| Graphics API   | Shape Drawing           |
| Event Handling | User Interaction        |
| BlueJ          | Development Environment |

---

## GUI Components Used

### Frame

Main application window.

### Labels

Used to display user instructions.

### TextFields

Used to enter dimensions.

### Buttons

* Circle
* Rectangle
* Square

### Checkbox Group

Shape Style Selection:

* Filled
* Hollow

### Choice

RGB color selection.

---

## Project Structure

GUI_ShapeGenerator.java

Contains:

* GUI Creation
* Event Handling
* Shape Drawing Logic
* Color Selection Logic

---

## Shape Drawing Methods

### Circle

Filled:

```java
g.fillOval(100,100,2*x,2*x);
```

Hollow:

```java
g.drawOval(100,100,2*x,2*x);
```

---

### Rectangle

Filled:

```java
g.fillRect(100,100,x,y);
```

Hollow:

```java
g.drawRect(100,100,x,y);
```

---

### Square

Filled:

```java
g.fillRect(100,100,x,x);
```

Hollow:

```java
g.drawRect(100,100,x,x);
```

---

## Working Procedure

1. Launch application.
2. Enter dimensions.
3. Select:

   * Filled or Hollow.
4. Select RGB values.
5. Click:

   * Circle
   * Rectangle
   * Square
6. Shape appears in a new window.

---

## Event Handling

The application implements:

```java
ActionListener
```

and overrides:

```java
public void actionPerformed(ActionEvent e)
```

to handle button click events.

---

## Learning Concepts Covered

* Java AWT Programming
* GUI Design
* Event Driven Programming
* Graphics Class
* Shape Rendering
* Color Handling
* Anonymous Inner Classes
* Window Adapters

---

## Limitations

Current version:

* No validation for invalid inputs.
* Application closes completely when a shape window is closed.
* Shapes cannot be resized dynamically.
* Only one shape is displayed at a time.

---

## Future Enhancements

Possible improvements:

* Add Triangle Drawing
* Add Polygon Support
* Add Shape Animation
* Add Save as Image Feature
* Add Swing GUI Components
* Add Color Picker Dialog
* Add Multiple Shape Canvas
* Add Shape Movement

---

How to Run This Program in BlueJ
Step 1: Install BlueJ

Download and install BlueJ:

BlueJ Official Website

Install the version suitable for your operating system.

Step 2: Create a New Project
Open BlueJ.
Click: Project → New Project
Enter project name:
GUI_ShapeGenerator
Choose a folder.
Click Create.

Step 3: Create Java Class
Right-click inside the project area.
Click: New Class
Enter class name:
GUI_ShapeGenerator
Select: Class
Click OK.

Step 4: Paste the Code
Double-click the class.
BlueJ editor opens.
Remove any existing code.
Paste your complete program.
Save using:
Ctrl + S
Step 5: Compile the Program

Click:

Compile

or press:

Ctrl + K

If compilation is successful:

No error messages appear.
Class icon becomes normal (not striped).

Step 6: Run the Program

Since your program contains:

public static void main(String args[])
{
    GUI_ShapeGenerator obj = new GUI_ShapeGenerator();
}

Run it by:

Right-click the class icon.
Select:
void main(String[] args)
Click OK.

Step 7: Use the Application

The main window appears.

Draw a Circle
Enter radius.
Select RGB values.
Choose:
Filled
Hollow
Click:
Circle
Draw a Rectangle
Enter:
Length
Breadth
Select RGB values.
Choose style.
Click:
Rectangle
Draw a Square
Enter side length.
Select RGB values.
Choose style.
Click:
Square
Example Test Cases
Example 1

Input:

Radius = 50
Style = Filled
RGB = (255,0,0)

Output:

Filled Red Circle
Example 2

Input:

Length = 200
Breadth = 100
Style = Hollow
RGB = (0,255,0)

Output:

Green Rectangle Outline
Example 3

Input:

Side = 150
Style = Filled
RGB = (0,0,255)

Output:

Filled Blue Square
Note About Modern Java Versions

Your code uses:

import java.applet.*;

and AWT components. Modern Java versions (Java 11+) have deprecated Applets.

For best compatibility in BlueJ:

Use Java 8 (recommended), or
Remove extends Applet since the program actually runs as a standalone AWT application using Frame.

A cleaner class declaration would be:

public class GUI_ShapeGenerator implements ActionListener

## Author
Michelle Waugh.

Only made for educations purposes.
Java AWT Graphics Project

Version: 1.0
