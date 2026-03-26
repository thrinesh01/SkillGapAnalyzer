# Multi-Role Resume Skill Gap Analyzer
### Java Console Application

---

## 📁 Project Folder Structure

```
SkillGapAnalyzer/
├── src/
│   └── skillgap/
│       ├── Main.java           ← Entry point, menu, user input loop
│       ├── RoleData.java       ← Role skill sets & priority orders
│       ├── UserProfile.java    ← User name + skills (ArrayList + HashSet)
│       └── SkillAnalyzer.java  ← Gap analysis engine + report printer
├── out/                        ← Compiled .class files (created by javac)
└── README.md
```

---

## ⚙️ How to Compile and Run

### Requirements
- Java JDK 8 or higher
- A terminal / command prompt

### Step 1 — Compile

```bash
# From the SkillGapAnalyzer/ directory:
mkdir -p out
javac -d out src/skillgap/*.java
```

### Step 2 — Run

```bash
java -cp out skillgap.Main
```

---

## 🎮 Sample Input / Output

```
  ╔═══════════════════════════════════════════════════════╗
  ║      MULTI-ROLE RESUME SKILL GAP ANALYZER             ║
  ║      Identify gaps • Plan your learning path          ║
  ╚═══════════════════════════════════════════════════════╝

  Enter your name: Ravi Sharma

  ┌─────────────────────────────────────┐
  │         SELECT A TARGET ROLE         │
  └─────────────────────────────────────┘
    [1]  Java Developer
    [2]  Cloud Engineer
    [3]  Cyber Security Analyst
    [4]  Data Analyst
    [5]  Backend Developer

  Enter choice (1–5): 1
  ✔  Role selected: Java Developer

  Enter your skills (comma-separated).
  Example: Java, SQL, Git, Docker
  > Java, OOP, SQL, Git, Spring Boot

=======================================================
  SKILL GAP ANALYSIS REPORT
  Candidate : Ravi Sharma
  Target Role: Java Developer
=======================================================

  ✅  MATCHING SKILLS (5)
-------------------------------------------------------
   1. Java
   2. OOP
   3. SQL
   4. Spring Boot
   5. Git

  ❌  MISSING SKILLS (3)
-------------------------------------------------------
   1. Collections
   2. Exception Handling
   3. JDBC

  📊  SKILL MATCH PERCENTAGE
-------------------------------------------------------
  5 / 8 skills matched  →  62.5%
  [████████████░░░░░░░░]
  🟡 Moderate Match — Some learning needed.

  🎯  RECOMMENDED LEARNING PATH (by priority)
-------------------------------------------------------
  Learn these skills in the following order:

  Step 1  ▶  Collections           → Java Docs + LeetCode practice
  Step 2  ▶  Exception Handling    → Java Docs — try/catch/finally
  Step 3  ▶  JDBC                  → JDBC Tutorial — Baeldung

=======================================================

  Analyze another role? (yes / no): no

  ────────────────────────────────────────────────────────
  Thanks for using the Skill Gap Analyzer. Good luck! 🚀
  ────────────────────────────────────────────────────────
```

---

## 🏗️ Class Responsibilities

| Class | Responsibility |
|---|---|
| `Main` | Entry point. Banner, user input, loop, exception handling |
| `RoleData` | Static data store for role skills, priority order, display names |
| `UserProfile` | Stores user name + skills (ArrayList raw, HashSet normalized) |
| `SkillAnalyzer` | Computes intersection/difference, match %, learning path, prints report |

---

## 🔑 Key Design Decisions

- **HashSet** used for O(1) skill lookup during intersection/difference
- **ArrayList** preserves insertion order for user-provided skills
- **Case-insensitive** comparison via `.toLowerCase()` normalization
- **Priority-sorted** missing skills driven by `getSkillPriorityOrder()`
- **Exception handling** covers blank input, invalid menu choices, unexpected errors
- All role data is centralized in `RoleData` — easy to extend with new roles
