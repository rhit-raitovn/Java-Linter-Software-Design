# Project: Linter

## Dependencies
Specified in pom.xml

## Contributors
Gaurav Gajavelli, Ryan Kim, Henry Morin, Noah Shuler, Naziia Raitova

## Team Member's Engineering Notebooks (one per person)
- Gaurav Gajavelli: [Notebook Link](https://docs.google.com/document/d/1t-iqbe4mGHZ8bx4TaUjxqjp4FbHhmPEoXUe6C8FbJoI/edit?usp=drive_link)
- Ryan Kim: [Notebook Link](https://github.com/rhit-csse374/project202520-s2-team04-202520/wiki/Ryan-Kim's-Engineering-Notebook)
- Henry Morin: [Notebook Link](https://github.com/rhit-csse374/project202520-s2-team04-202520/wiki/Henry-Morin's-Engineering-Notebook)
- Noah Shuler: [Notebook Link](https://github.com/rhit-csse374/project202520-s2-team04-202520/wiki/Noah-Shuler's-Engineering-Notebook)
- Naziia Raitova: [Notebook Link](https://github.com/rhit-csse374/project202520-s2-team04-202520/wiki/Naziia-Raitova's-Engineering-Notebook)

## Features
| Developer        | Style Check                         | Principle Check                         | Pattern Check     |
|:-----------------|:------------------------------------|:----------------------------------------|:------------------|
| Gaurav Gajavelli | Bad Method/Field Naming Conventions | Hollywood Principle                     | Observer Pattern  |
| Ryan Kim         | Unused Methods                      | Principle of Least Knowledge            | Decorator Pattern |
| Henry Morin      | Missing Implementation of Abstracts | Program to Interface not Implementation | Adapter Pattern   |
| Noah Shuler      | Identifying Data Classes            | Favor Composition over Inheritance      | Strategy Pattern  |
| Naziia Raitova   | Unused Fields                       | Single Responsibility Principle         | Template Pattern  |

## A-Level Feature: Combined Checks with Composite Pattern
Our Checks have two basic varieties: PatternCheck and InternalCheck.
Additionally, we have two classes that combine AndCheck and OrCheck that allow us to combine basic Checks.
More details can be found here: [A-Level Feature Explanation](https://github.com/rhit-csse374/project202520-s2-team04-202520/wiki/A%E2%80%90Level-Feature-Explanation)

## Link to Demo Video
[LINK](https://github.com/rhit-csse374/project202520-s2-team04-202520/raw/refs/heads/main/DemoVideo.mp4)

## Instruction Manual
1. Clone repo, preferably using IntelliJ to access the [run configurations](https://github.com/rhit-csse374/project202520-s2-team04-202520/blob/main/.idea/runConfigurations/)
2. Run presentation.Main by specifying the directory of the .class files to test
* This will run all tests, to run a specific one, [add one of the following test names in quotes](https://github.com/rhit-csse374/project202520-s2-team04-202520/blob/main/.idea/runConfigurations/SimpleGameTestOne.xml): 
Missing Implementation Of Abstract Class Check, 
Data Class Check, 
Single Responsibility Check, 
Unused Fields Check, 
Program to Interface, Not Implementation Check, 
Unused Methods Check, 
Principle of Least Knowledge Check, 
Favor Composition over Inheritance Principle Check, 
Bad Naming Check, 
Hollywood Principle Check, 
Strategy Pattern Check, 
Adapter Pattern Check, 
Template Pattern Check, 
Observer Pattern Check, 
Decorator Pattern Check
