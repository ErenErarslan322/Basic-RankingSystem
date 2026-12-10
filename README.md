# Basic Ranking System

A Java command-line program that sorts numbers from highest to lowest and reports the position of a number you enter.

## Run

Install JDK 21 or newer. From the repository root, run:

```powershell
java src/RankingSystem.java
```

Enter how many numbers you have, each number, and the number to look up. For example, entering `4`, then `80`, `55`, `93`, `72`, and finally `80` reports `80 is at: 2. order`.

The program exits after one lookup. It reports `cannot be found` when the number is absent.

[Browse the Java source](src/RankingSystem.java)
