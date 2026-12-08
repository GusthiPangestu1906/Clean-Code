# Clean Code & OOP Java

Kumpulan proyek pembelajaran **Object-Oriented Programming (OOP)** dan **Clean Code Refactoring** menggunakan Java.

## 1. Fundamental OOP (`01-oop-review/`)
Proyek review konsep dasar OOP di Java (Encapsulation, Inheritance, Polymorphism) menggunakan studi kasus akun bank (`AkunBank`, `AkunTabungan`, `AkunGiro`).

## 2. Studi Kasus Sistem Kasir (`02-oop-kasir/`)
Penerapan *clean code refactoring* pada sistem kasir berbasis OOP:
- `01-sebelum-refactoring/` — kode awal sebelum refactoring
- `02-sesudah-refactoring/` — hasil refactoring (pemisahan interface pembayaran, kalkulasi, dan item)

## 3. Latihan Refactoring 5 Kategori Code Smell

1. **Bloaters** (`03-bloaters/`)
   - *Long Method*, *Primitive Obsession*, *Long Parameter List*, *Data Clumps*
   - Class diagram: [diagrams/bloaters-class-diagram.png](diagrams/bloaters-class-diagram.png)
2. **Object-Orientation Abusers (OOA)** (`04-ooa/`)
   - *Refused Bequest*, *Switch Statements*, *Alternative Classes with Different Interfaces*, *Temporary Field*
   - Class diagram: [diagrams/ooa-class-diagram.png](diagrams/ooa-class-diagram.png)
3. **Change Preventers** (`05-change-preventers/`)
   - *Divergent Change*, *Shotgun Surgery*, *Parallel Inheritance Hierarchies*
   - Class diagram: [diagrams/change-preventers-class-diagram.png](diagrams/change-preventers-class-diagram.png)
4. **Couplers** (`06-couplers/`)
   - *Feature Envy*, *Inappropriate Intimacy*, *Message Chains*, *Middle Man*
   - Class diagram: [diagrams/couplers-class-diagram.png](diagrams/couplers-class-diagram.png)
5. **Dispensables** (`07-dispensables/`)
   - *Comments*, *Duplicate Code*, *Lazy Class*, *Data Class*, *Dead Code*, *Speculative Generality*
   - Class diagram: [diagrams/dispensables-class-diagram.png](diagrams/dispensables-class-diagram.png)

## Cara Menjalankan (Latihan Code Smells)

Kompilasi dan jalankan salah satu modul (membutuhkan Java 17+):

```bash
cd 03-bloaters
javac -d out src/*.java
java -cp out Main
```
