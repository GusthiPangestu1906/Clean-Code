# Clean Code & OOP Java

Kumpulan proyek pembelajaran **Object-Oriented Programming (OOP)** dan **Clean Code Refactoring** menggunakan Java.

## 1. Fundamental OOP (`OOP_Review/`)
Proyek review konsep dasar OOP di Java (Encapsulation, Inheritance, Polymorphism) menggunakan studi kasus akun bank (`AkunBank`, `AkunTabungan`, `AkunGiro`).

## 2. Studi Kasus Sistem Kasir (`belajar-oop-kasir/`)
Penerapan *clean code refactoring* pada sistem kasir berbasis OOP:
- `01-sebelum-refactoring/` — kode awal sebelum refactoring
- `02-sesudah-refactoring/` — hasil refactoring (pemisahan interface pembayaran, kalkulasi, dan item)

## 3. Latihan Refactoring 5 Kategori Code Smell

1. **Bloaters** (`Latihan_Bloaters_Java/`)
   - *Long Method*, *Primitive Obsession*, *Long Parameter List*, *Data Clumps*
   - Class diagram: [diagrams/bloaters-class-diagram.png](diagrams/bloaters-class-diagram.png)
2. **Object-Orientation Abusers (OOA)** (`Latihan_OOA_Java/`)
   - *Refused Bequest*, *Switch Statements*, *Alternative Classes with Different Interfaces*, *Temporary Field*
   - Class diagram: [diagrams/ooa-class-diagram.png](diagrams/ooa-class-diagram.png)
3. **Change Preventers** (`Latihan_Change_Preventers_Java/`)
   - *Divergent Change*, *Shotgun Surgery*, *Parallel Inheritance Hierarchies*
   - Class diagram: [diagrams/change-preventers-class-diagram.png](diagrams/change-preventers-class-diagram.png)
4. **Couplers** (`Latihan_Couplers_Java/`)
   - *Feature Envy*, *Inappropriate Intimacy*, *Message Chains*, *Middle Man*
   - Class diagram: [diagrams/couplers-class-diagram.png](diagrams/couplers-class-diagram.png)
5. **Dispensables** (`Latihan_Dispensables_Java/`)
   - *Comments*, *Duplicate Code*, *Lazy Class*, *Data Class*, *Dead Code*, *Speculative Generality*
   - Class diagram: [diagrams/dispensables-class-diagram.png](diagrams/dispensables-class-diagram.png)

## Cara Menjalankan (Latihan Code Smells)

Kompilasi dan jalankan salah satu modul (membutuhkan Java 17+):

```bash
cd Latihan_Bloaters_Java
javac -d out src/*.java
java -cp out Main
```
