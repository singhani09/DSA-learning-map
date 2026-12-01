<div align="center">

# 🧠 DSA Learning Map

### Learn Data Structures & Algorithms the hands-on way — one Java program at a time.

![Java](https://img.shields.io/badge/Java-22-orange?style=for-the-badge&logo=openjdk&logoColor=white)
![Programs](https://img.shields.io/badge/Programs-84-blue?style=for-the-badge&logo=code&logoColor=white)
![Topics](https://img.shields.io/badge/Topics-5-purple?style=for-the-badge&logo=bookstack&logoColor=white)
![PRs](https://img.shields.io/badge/PRs-Welcome-brightgreen?style=for-the-badge&logo=git&logoColor=white)

A curated collection of **84 beginner-friendly Java programs** covering arrays, strings,
frequency counting with maps, and classic interview-style problems.

*No frameworks. No build tools. Just clean, readable Java you can run in seconds.*

</div>

---

## 📚 What's Inside

| Folder | Programs | What you'll practice |
|:-------|:--------:|:---------------------|
| 🗂️ [`Arrays`](Arrays) | **22** | Two Sum, rotations, min/max, missing number, move zeroes, anagrams, Fibonacci |
| 🔤 [`String`](String) | **47** | Reversal, palindromes, vowels & consonants, swapping, substrings, anagrams |
| 🧮 [`ArrayMap`](ArrayMap) | **5** | Frequency counting, duplicates, uniques, max occurring element |
| 🔡 [`CharMap`](CharMap) | **5** | Character frequency, duplicate removal, most frequent character |
| 📝 [`StringMap`](StringMap) | **5** | Word frequency, duplicates, and uniques using maps |
| | **84** | |

---

## 🗺️ Topic Roadmap

```
Arrays ──────────► searching, reversing, rotating, sums & products
   │               two pointers, sliding window, prefix logic
   ▼
Strings ─────────► reversal, palindromes, case conversion
   │               vowels/consonants, substrings, longest unique run
   ▼
Hashing ─────────► frequency maps, duplicates, uniques
   (Maps)           group anagrams, first non-repeating element
```

---

## 🚀 Getting Started

**Prerequisites:** JDK 11+ installed (`java -version` to check). This repo was built and tested with **JDK 22**.

```bash
# 1. Clone
git clone https://github.com/<your-username>/DSA-learning-map.git
cd DSA-learning-map

# 2. Compile & run any program
cd Arrays
javac TwoSum.java
java TwoSum
```

### Example — `Arrays/TwoSum.java`

```java
int[] arr = {1,2,3,4,5,6,7,8,9,10};
int target = 10;
// prints every pair that sums to target
```

```bash
$ java TwoSum
1 + 9
2 + 8
3 + 7
4 + 6
```

> 💡 Each file is a standalone `main` class — pick one, compile it, run it, tweak the inputs, and watch the output change. That's the whole learning model.

---

## ✨ Highlights

<table>
<tr>
<td width="50%" valign="top">

**🧩 Pattern-first**
Every folder maps to a pattern you'll meet in interviews: frequency counting,
two pointers, palindrome checks, and hash-based lookups.

**📖 Readable by design**
Small files, meaningful names, and comments where the logic isn't obvious.

</td>
<td width="50%" valign="top">

**⚡ Zero setup**
No Maven, no Gradle, no dependencies — plain `javac` and `java`.

**🌱 Built to grow**
New problems slot neatly into an existing folder or a new one.

</td>
</tr>
</table>

---

## 🧭 Suggested Learning Path

1. **Warm up** in `Arrays/` — min, max, sum, reverse.
2. **Two pointers** — `ArrayPalindrome`, `TwoSum`, `MoveZeroesBack`.
3. **Strings** — `Reverse`, `Palindrome`, then the `Reverse string/` set.
4. **Hashing** — `ArrayMap/`, `CharMap/`, `StringMap/` frequency programs.
5. **Challenge yourself** — `LongestPalindrome`, `LongestNonRepeatingSubstring`, `Group Anagrams`.

---

## 🤝 Contributing

Contributions are welcome and encouraged!

1. Fork the repository 🍴
2. Create a branch: `git checkout -b feature/my-problem`
3. Add a clean, commented Java file in the matching folder
4. Commit, push, and open a Pull Request 🚀

Please keep programs self-contained, readable, and focused on a single concept.

---

<div align="center">

### ⭐ If this helped you learn something, consider starring the repo!

*Made with ☕ and Java.*

</div>
