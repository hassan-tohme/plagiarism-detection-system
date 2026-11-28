# plagiarism-detection-system

A Java application that compares text files and ranks pairs of documents by how similar they are. It was built as a team project for an Algorithms and Data Structures course.

## Features
- Compares all the `.txt` files in a folder
- Ranks results from most to least similar
- Labels similarity as high, moderate or low
- Has a console version and a desktop window (Java Swing)
- Lets you change the shingle size (k) in the desktop window

## How it works
1. Reads the text files.
2. Converts the text to lowercase, keeps only the letters a-z and removes some common words.
3. Splits the text into shingles (groups of consecutive words, 3 by default).
4. Compares the shingle hash values using Jaccard similarity.
5. Ranks the results using merge sort.

## How to run
You need JDK 14 or newer. Open a terminal in the folder containing the `.java` files.

Compile:

```
javac -d out *.java
```

Run the desktop window:

```
java -cp out reading_files.PlagiarismGUI
```

Or run the console version:

```
java -cp out reading_files.PlagiarismDemo
```

Choose or enter a folder containing at least two `.txt` files.

## Limitations
- Designed for English text. Accented and non-Latin letters are not supported.
- Hash collisions can affect scores.
- A high score shows overlapping text. It does not prove plagiarism.
