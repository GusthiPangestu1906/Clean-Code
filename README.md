# Java Code Smells & Refactoring

Kumpulan studi kasus dan implementasi refactoring di Java untuk 5 kategori *code smell*:

1. **Bloaters** (`Latihan_Bloaters_Java/`)
   - *Long Method*, *Primitive Obsession*, *Long Parameter List*, *Data Clumps*
   - Class diagram: `Bloaters.png`
2. **Object-Orientation Abusers (OOA)** (`Latihan_OOA_Java/`)
   - *Refused Bequest*, *Switch Statements*, *Alternative Classes with Different Interfaces*, *Temporary Field*
   - Class diagram: `OOA.png`
3. **Change Preventers** (`Latihan_Change_Preventers_Java/`)
   - *Divergent Change*, *Shotgun Surgery*, *Parallel Inheritance Hierarchies*
   - Class diagram: `Change Preventers.png`
4. **Couplers** (`Latihan_Couplers_Java/`)
   - *Feature Envy*, *Inappropriate Intimacy*, *Message Chains*, *Middle Man*
   - Class diagram: `Couplers.png`
5. **Dispensables** (`Latihan_Dispensables_Java/`)
   - *Comments*, *Duplicate Code*, *Lazy Class*, *Data Class*, *Dead Code*, *Speculative Generality*
   - Class diagram: `Dispensables.png`

## Cara Menjalankan

Kompilasi dan jalankan salah satu modul (membutuhkan Java 17+):

```bash
cd Latihan_Bloaters_Java
javac -d out src/*.java
java -cp out Main
```
