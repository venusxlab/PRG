# Chuleta de Java – Primer trimestre

## 0. Plan para esta noche
1. **Lee esta chuleta (30 min).**
2. **Haz los ejercicios de `Ejercicios_Java.java` SIN mirar las soluciones (2-3 h).** Programar se aprende escribiendo, no leyendo.
3. Repasa tus errores y los ejercicios/exámenes anteriores de clase.
4. **Duerme.** Un examen de 6 h se rinde mucho mejor descansada.

---

## 1. Estructura básica
```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hola");   // con salto de línea
        System.out.print("Sin salto");
    }
}
```
- Cada instrucción termina en `;`
- El nombre de la clase pública = nombre del archivo.
- Comentarios: `// una línea` y `/* varias líneas */`

## 2. Tipos y variables
| Tipo | Qué guarda | Ejemplo |
|---|---|---|
| `int` | entero | `int edad = 18;` |
| `double` | decimal | `double nota = 7.5;` |
| `boolean` | true/false | `boolean ok = true;` |
| `char` | un carácter | `char c = 'a';` |
| `String` | texto | `String s = "hola";` |

- `char` va con comillas simples, `String` con dobles.
- **Casting:** `int x = (int) 3.7;` → 3 (trunca, no redondea).
- **División entera:** `7 / 2 = 3`, pero `7 / 2.0 = 3.5`.
- `%` = resto: `7 % 2 = 1`. Par: `n % 2 == 0`.
- `final double PI = 3.14;` → constante.

## 3. Entrada por teclado (Scanner)
```java
Scanner sc = new Scanner(System.in);
int n = sc.nextInt();
double d = sc.nextDouble();
String palabra = sc.next();        // una palabra
sc.nextLine();                     // ¡limpia el salto de línea pendiente!
String frase = sc.nextLine();      // línea completa
```
**Error típico:** usar `nextLine()` justo después de `nextInt()` sin limpiar el buffer.

## 4. Operadores
- Aritméticos: `+ - * / %`
- Comparación: `== != < > <= >=`
- Lógicos: `&&` (y), `||` (o), `!` (no)
- Atajos: `i++`, `i--`, `x += 5`, `x *= 2`

## 5. Condicionales
```java
if (nota >= 5) {
    System.out.println("Aprobado");
} else if (nota >= 4) {
    System.out.println("Casi");
} else {
    System.out.println("Suspenso");
}

switch (opcion) {
    case 1: System.out.println("Uno"); break;
    case 2: System.out.println("Dos"); break;
    default: System.out.println("Otro");
}
```
- **Strings se comparan con `.equals()`**, NO con `==`:
  `if (s.equals("hola"))`

## 6. Bucles
```java
for (int i = 0; i < 10; i++) { ... }      // sabes cuántas vueltas
while (condicion) { ... }                  // 0 o más veces
do { ... } while (condicion);              // al menos 1 vez
```
- `break` → sale del bucle. `continue` → salta a la siguiente vuelta.
- **Patrones que caen siempre:**
  - Acumulador: `suma += i;`
  - Contador: `if (cond) cont++;`
  - Máximo: empieza con el primer valor, `if (x > max) max = x;`
  - Validar entrada: `do { leer } while (dato inválido);`
- Bucles anidados (tablas, patrones de asteriscos):
```java
for (int i = 1; i <= 4; i++) {
    for (int j = 1; j <= i; j++) System.out.print("*");
    System.out.println();
}
```

## 7. Arrays
```java
int[] a = new int[5];              // [0,0,0,0,0]
int[] b = {3, 1, 4, 1, 5};
a[0] = 10;
b.length                           // tamaño (sin paréntesis)

for (int i = 0; i < b.length; i++) System.out.println(b[i]);
for (int x : b) System.out.println(x);   // for-each
```
- Índices: de `0` a `length - 1`. Pasarte → `ArrayIndexOutOfBoundsException`.
- Matrices: `int[][] m = new int[3][4];` → `m[fila][col]`
  ```java
  for (int i = 0; i < m.length; i++)
      for (int j = 0; j < m[i].length; j++) ...
  ```
- Utilidades: `import java.util.Arrays;`
  `Arrays.sort(b)`, `Arrays.toString(b)`

## 8. Strings (métodos más usados)
```java
String s = "Hola Mundo";
s.length()               // 10
s.charAt(0)              // 'H'
s.substring(5)           // "Mundo"
s.substring(0, 4)        // "Hola" (fin NO incluido)
s.indexOf("o")           // 1 (-1 si no está)
s.toUpperCase() / s.toLowerCase()
s.equals("x") / s.equalsIgnoreCase("x")
s.contains("Mun")
s.replace("o", "0")
s.trim()
s.split(" ")             // array de Strings
```
- Los Strings son **inmutables**: `s.toUpperCase();` no cambia `s`, hay que asignar: `s = s.toUpperCase();`
- Recorrer: `for (int i = 0; i < s.length(); i++) { char c = s.charAt(i); }`
- Invertir: construir otro String recorriendo de atrás hacia delante.

## 9. Métodos (funciones)
```java
public static int suma(int a, int b) {
    return a + b;
}

public static void saludar(String nombre) {   // void = no devuelve nada
    System.out.println("Hola " + nombre);
}

// Llamada desde main:
int r = suma(3, 4);
saludar("Ana");
```
- Los parámetros de tipos primitivos se pasan **por valor** (no cambian fuera).
- Los arrays se pasan por referencia (si los modificas dentro, cambian fuera).
- Método que devuelve `boolean` suele llamarse `esPrimo`, `esPar`...

## 10. ArrayList
```java
import java.util.ArrayList;

ArrayList<Integer> lista = new ArrayList<>();
lista.add(5);
lista.get(0);
lista.set(0, 9);
lista.remove(0);         // por índice
lista.size();
lista.contains(9);
```
- Con tipos: `ArrayList<String>`, `ArrayList<Double>`... (nunca `int`, usar `Integer`).

## 11. Clases y objetos (si lo habéis dado)
```java
public class Persona {
    private String nombre;
    private int edad;

    public Persona(String nombre, int edad) {   // constructor
        this.nombre = nombre;
        this.edad = edad;
    }

    public String getNombre() { return nombre; }
    public void setEdad(int edad) { this.edad = edad; }

    @Override
    public String toString() { return nombre + " (" + edad + ")"; }
}

Persona p = new Persona("Ana", 20);
System.out.println(p);
```
- Atributos `private`, acceso con getters/setters.
- `this` = el propio objeto.

## 12. Errores típicos (revisa antes de entregar)
- Falta un `;` o una llave `}`.
- `=` (asignar) en lugar de `==` (comparar).
- Comparar Strings con `==`.
- Bucle infinito: olvidaste el `i++`.
- Off-by-one: `<` vs `<=`.
- División entera sin querer.
- Variable declarada dentro de un bloque y usada fuera.
- No inicializar un acumulador (`int suma = 0;`).
- `nextLine()` tras `nextInt()`.

## 13. Estrategia durante el examen
1. Lee **todo** el examen y empieza por lo más fácil.
2. Antes de programar, escribe en papel qué pide, qué entra y qué sale.
3. Haz que compile primero con lo básico y ve añadiendo.
4. Prueba con 2-3 casos (incluye un caso límite: 0, vacío, un solo elemento).
5. Si te atascas más de 15 min, pasa al siguiente y vuelve luego.
6. Una solución parcial que compila vale más que una perfecta a medias.
7. Descansa 5 min cada hora y bebe agua.
