# Java Code Smells & Refactoring

Kumpulan studi kasus dan implementasi refactoring di Java untuk 5 kategori *code smell*:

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

## Cara Menjalankan

Kompilasi dan jalankan salah satu modul (membutuhkan Java 17+):

```bash
cd Latihan_Bloaters_Java
javac -d out src/*.java
java -cp out Main
```
