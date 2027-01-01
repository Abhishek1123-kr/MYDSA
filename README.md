<div align="center">

<!-- Replace the URL below with your own custom banner image (e.g., created on Canva or Excalidraw) -->
<img src="https://via.placeholder.com/1200x300/0d1117/58a6ff?text=Data+Structures+%26+Algorithms" alt="DSA Banner" width="100%" />

# 🚀 Data Structures & Algorithms (DSA)

**A comprehensive collection of DSA concepts, visual notes, diagrams, and clean code implementations.**

[![GitHub stars](https://img.shields.io/github/stars/yourusername/your-repo-name?style=for-the-badge&logo=github)](https://github.com/yourusername/your-repo-name/stargazers)
[![GitHub forks](https://img.shields.io/github/forks/yourusername/your-repo-name?style=for-the-badge&logo=github)](https://github.com/yourusername/your-repo-name/network)
[![PRs Welcome](https://img.shields.io/badge/PRs-welcome-brightgreen.svg?style=for-the-badge)](http://makeapullrequest.com)
[![License: MIT](https://img.shields.io/badge/License-MIT-blue.svg?style=for-the-badge)](https://opensource.org/licenses/MIT)

</div>

---

## 📌 Table of Contents
- [About This Repository](#-about-this-repository)
- [Visual DSA Roadmap](#-visual-dsa-roadmap)
- [Data Structures Covered](#-data-structures-covered)
- [Algorithms Covered](#-algorithms-covered)
- [Big-O Complexity Cheat Sheet](#-big-o-complexity-cheat-sheet)
- [Folder Structure](#-folder-structure)
- [How to Add Images & Diagrams](#-how-to-add-images--diagrams)
- [Contributing](#-contributing)

---

## 📖 About This Repository

This repository is designed to serve as a complete guide and personal reference for mastering **Data Structures and Algorithms**. Each topic includes:
- 📝 **Detailed Notes** explaining the core intuition.
- 🖼️ **Visual Diagrams & Dry Runs** for better understanding.
- 💻 **Optimized Code** with Time and Space Complexity analysis.

---

## 🗺️ Visual DSA Roadmap

GitHub natively renders **Mermaid diagrams**, which keeps your README looking clean without needing external images:

```mermaid
graph TD
    A[DSA Mastery] --> B[Data Structures]
    A --> C[Algorithms]
    
    B --> B1[Linear]
    B --> B2[Non-Linear]
    
    B1 --> B1a[Arrays & Strings]
    B1 --> B1b[Linked Lists]
    B1 --> B1c[Stacks & Queues]
    
    B2 --> B2a[Trees & BST]
    B2 --> B2b[Heaps / Priority Queues]
    B2 --> B2c[Graphs & Tries]
    B2 --> B2d[Hash Tables]
    
    C --> C1[Searching & Sorting]
    C --> C2[Recursion & Backtracking]
    C --> C3[Greedy Algorithms]
    C --> C4[Dynamic Programming]
    C --> C5[Graph Algorithms]
```

---

## 🧱 Data Structures Covered

Track your progress by checking off topics as you complete them:

### 1. Linear Data Structures
- [ ] **Arrays** (1D, 2D, Dynamic Arrays, Prefix Sum, Sliding Window, Two Pointers)
- [ ] **Strings** (Pattern Matching, KMP, Rabin-Karp, Anagrams, Palindromes)
- [ ] **Linked Lists** (Singly, Doubly, Circular, Fast & Slow Pointers)
- [ ] **Stacks** (Monotonic Stack, Expression Evaluation, Next Greater Element)
- [ ] **Queues** (Simple, Circular, Deque, Priority Queue)

### 2. Non-Linear Data Structures
- [ ] **Hash Tables / Hash Maps & Sets** (Collision Handling, Frequency Counting)
- [ ] **Trees** (Binary Trees, Binary Search Trees, Traversals: BFS/DFS)
- [ ] **Balanced Trees** (AVL Trees, Red-Black Trees, Segment Trees, Fenwick Trees / BIT)
- [ ] **Heaps** (Min-Heap, Max-Heap, Top-K Elements)
- [ ] **Tries** (Prefix Trees, Autocomplete, Word Search)
- [ ] **Graphs** (Adjacency Matrix/List, Directed, Undirected, Weighted, Disjoint Set Union / DSU)

---

## ⚙️ Algorithms Covered

- [ ] **Time & Space Complexity** (Big-O, Big-Omega, Big-Theta)
- [ ] **Bit Manipulation** (XOR tricks, Bitmasking, Power of 2)
- [ ] **Searching** (Linear Search, Binary Search, Binary Search on Answer)
- [ ] **Sorting** (Bubble, Selection, Insertion, Merge, Quick, Counting, Radix, Heap Sort)
- [ ] **Recursion & Backtracking** (Subsets, Permutations, N-Queens, Sudoku Solver)
- [ ] **Divide & Conquer** (Merge Sort, Quick Sort, Karatsuba)
- [ ] **Greedy Algorithms** (Activity Selection, Huffman Coding, Fractional Knapsack)
- [ ] **Dynamic Programming (DP)** (Memoization, Tabulation, 1D/2D DP, Knapsack, LCS, LIS, DP on Trees/Graphs)
- [ ] **Graph Algorithms** (BFS, DFS, Dijkstra, Bellman-Ford, Floyd-Warshall, Prim's, Kruskal's, Topological Sort, Tarjan's/Kosaraju's)
- [ ] **Mathematical Algorithms** (Sieve of Eratosthenes, GCD/LCM, Modular Arithmetic)

---

## 📊 Big-O Complexity Cheat Sheet

| Data Structure | Access | Search | Insertion | Deletion | Space |
| :--- | :---: | :---: | :---: | :---: | :---: |
| **Array** | $O(1)$ | $O(n)$ | $O(n)$ | $O(n)$ | $O(n)$ |
| **Stack / Queue** | $O(n)$ | $O(n)$ | $O(1)$ | $O(1)$ | $O(n)$ |
| **Linked List** | $O(n)$ | $O(n)$ | $O(1)$ | $O(1)$ | $O(n)$ |
| **Hash Table** | N/A | $O(1)^*$ | $O(1)^*$ | $O(1)^*$ | $O(n)$ |
| **Binary Search Tree** | $O(\log n)^*$ | $O(\log n)^*$ | $O(\log n)^*$ | $O(\log n)^*$ | $O(n)$ |
| **Heap** | $O(1)$ (Min/Max) | $O(n)$ | $O(\log n)$ | $O(\log n)$ | $O(n)$ |

*\*Average case complexity.*

---

## 📂 Folder Structure

```text
DSA-Repository/
├── assets/                  # Store all your diagrams, handwritten notes, and banners here
│   ├── banner.png
│   ├── array-diagram.png
│   └── tree-traversal.svg
├── 01-Arrays/
│   ├── README.md            # Topic notes + embedded images
│   └── two_sum.cpp
├── 02-Linked-Lists/
├── 03-Trees/
├── 04-Graphs/
├── 05-Dynamic-Programming/
└── README.md
```

---

## 🖼️ How to Add Images & Diagrams

To make your repository look even better, store your diagrams (from tools like **Excalidraw**, **draw.io**, or handwritten iPad notes) inside an `assets/` folder and embed them like this:

### 1. Standard Markdown Image
```markdown
![Binary Tree Diagram](./assets/tree-traversal.png)
```

### 2. Centered & Resized Image (Recommended for a cleaner look)
```html
<p align="center">
  <img src="./assets/tree-traversal.png" alt="Binary Tree Diagram" width="600"/>
  <br>
  <em>Figure 1: Visualizing Inorder, Preorder, and Postorder Traversals</em>
</p>
```

### 3. Side-by-Side Comparison Diagrams
```html
<p align="center">
  <img src="./assets/bfs.png" width="45%" alt="BFS" />
  <img src="./assets/dfs.png" width="45%" alt="DFS" />
</p>
```

> **💡 Pro Tip:** Use **Excalidraw** or **Mermaid.js** for crisp, dark-mode-friendly diagrams!

---

## 🤝 Contributing

Contributions, issues, and feature requests are welcome!
1. Fork the project.
2. Create your feature branch (`git checkout -b feature/AddNewAlgorithm`).
3. Commit your changes (`git commit -m 'Add Dijkstra algorithm with diagram'`).
4. Push to the branch (`git push origin feature/AddNewAlgorithm`).
5. Open a Pull Request.

---

<div align="center">
  <sub>Built with ❤️ for learning and sharing DSA. Don't forget to ⭐ this repo if you found it helpful!</sub>
</div>
