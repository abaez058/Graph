# Graph Representation Programs (Java)

This repository contains three Java programs demonstrating different ways to represent graphs using adjacency structures. Each task uses user input to construct and display a graph using a different representation: a 2D adjacency matrix, a ragged matrix (irregular 2D array), and an adjacency list.

## Overview

Graphs can be represented in multiple ways depending on the requirements of an algorithm or system. These programs illustrate:

* **Task 1:** Adjacency Matrix (2D Array)
* **Task 2:** Ragged Matrix (Jagged Array)
* **Task 3:** Adjacency List (HashMap of Lists)

Each program prompts the user for:

1. Number of vertices
2. Names/labels of the vertices
3. Edges or neighbors based on the representation method

---

## Task 1 — Adjacency Matrix (2D Array)

**File:** `Task1_AdjMatrix2D.java`

### Description

This program constructs a **V × V adjacency matrix**, where `V` is the number of vertices. For every pair of vertices `(i, j)`, the user specifies whether an edge exists.

### Input Process

1. User enters number of vertices.
2. User enters vertex labels (space-separated).
3. For every pair of vertices, the program asks:

   ```
   Is there an edge from A to B? Enter 1 for Yes, 0 for No
   ```

### Output

A full 2D adjacency matrix of `0`s and `1`s.

---

## Task 2 — Ragged Matrix (Jagged Array)

**File:** `Task2_RaggedMatrix.java`

### Description

This program constructs a **ragged adjacency matrix**, where each row can have a different length based on how many outgoing edges a vertex has.

### Input Process

1. User enters number of vertices.
2. User enters vertex labels.
3. For each vertex:

   * Enter the number of adjacent vertices.
   * Enter the list of adjacent vertices.

The program converts vertex labels to integer indices to populate the ragged array.

### Output

A jagged adjacency matrix where each row contains integer indices representing adjacent vertices.

---

## Task 3 — Adjacency List

**File:** `Task3_AdjacencyList.java`

### Description

This program uses a **HashMap<String, List<String>>** to store adjacency lists. Each vertex maps to a list of its neighbors.

### Input Process

1. User enters number of vertices.
2. User enters vertex names.
3. For each vertex, the user enters its list of neighbors.

### Output

A complete adjacency list in the form:

```
A: B C D
B: C
...
```

---

## How to Compile and Run

Compile each task separately:

```bash
javac Task1_AdjMatrix2D.java
javac Task2_RaggedMatrix.java
javac Task3_AdjacencyList.java
```

Run the desired program:

```bash
java Task1_AdjMatrix2D
java Task2_RaggedMatrix
java Task3_AdjacencyList
```

---

## Summary of Representations

| Representation   | Structure        | Best For                                 |
| ---------------- | ---------------- | ---------------------------------------- |
| Adjacency Matrix | 2D array (V×V)   | Dense graphs; fast edge lookup           |
| Ragged Matrix    | Jagged 2D array  | Graphs where vertices have varying edges |
| Adjacency List   | HashMap of lists | Sparse graphs; memory-efficient          |

---

If you'd like to merge all tasks into one menu-driven program or need diagrams for the README, I can add those as well.
