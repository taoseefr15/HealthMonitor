public class ResultNode {
    int index;
    ResultNode next;
    public ResultNode(int index){
        this.index = index;
        this.next = null;
    }
}

/*
# 🚀 Mini Search Engine (DSA Based Project)

## 🔥 Project Overview

This project is a **Mini Search Engine built using Java** that demonstrates core **Data Structures and Algorithms (DSA)** concepts in a real-world scenario.

It processes input text, builds an efficient **inverted index**, and allows fast word search similar to how search engines work internally.

---

## 🎯 Key Features

* 🔍 **Fast Word Search (O(1))** using HashMap indexing
* 🧠 **Inverted Index System** (word → positions)
* 🔗 **LinkedList Implementation** for storing word positions
* 📦 **Stack** for managing search history
* 📬 **Queue** for processing search requests
* 🧾 **Interactive Console Menu System**
* ⚡ Optimized search compared to linear scanning

---

## 🧠 How It Works

1. Input text is split into words
2. Each word is indexed with its positions
3. Data structure used:

```
word → linked list of positions
```

Example:

```
Input:
Java is powerful and Java is popular

Index:
java → 0 → 4
is → 1 → 5
powerful → 2
```

---

## 🏗️ Data Structures Used

| Data Structure | Purpose         |
| -------------- | --------------- |
| Array          | Store words     |
| String         | Text processing |
| HashMap        | Fast lookup     |
| LinkedList     | Store positions |
| Stack          | Search history  |
| Queue          | Search requests |

---

## ⚡ Time Complexity

| Operation      | Complexity |
| -------------- | ---------- |
| Index Creation | O(n)       |
| Search         | O(1)       |
| Traversal      | O(k)       |

---

## 🖥️ Sample Output

```
===== MINI SEARCH ENGINE =====

1 Search word
2 Show index
3 Show history
4 Process queue
5 Exit
```

---

## 📂 Project Structure

```
MiniSearchEngine
│
├── Main.java
├── ResultNode.java
```

---

## 💡 Key Learning Outcomes

* Practical implementation of **DSA concepts**
* Understanding of **inverted indexing**
* Efficient data retrieval using **HashMap**
* Real-world application of **Stack & Queue**
* Clean and modular code structure

---

## 🚀 Future Enhancements

* 📁 Multi-file indexing system
* 🔎 Prefix search using Trie
* 🧠 Word ranking (frequency-based search)
* 🌐 GUI / Web-based interface

---

## 👨‍💻 Author

**Taoseef Raza**
MCA Student | DSA & Backend Enthusiast

---

## ⭐ Why This Project Stands Out

This is not a basic CRUD or TODO app.
It demonstrates **problem-solving, DSA skills, and system design thinking**, making it highly valuable for technical interviews and internships.

---

⭐ If you like this project, give it a star!

 */