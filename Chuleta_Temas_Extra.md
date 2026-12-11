# Chuleta – Temas extra del examen
Regex · Fechas · Epoch · Format · Enums · StringBuilder · (+ repaso POO de tus apuntes)

---

## 1. EXPRESIONES REGULARES

### Comprobar un patrón
```java
"12345678Z".matches("\\d{8}[A-Z]");   // true  (matches compara TODO el String)
```
⚠️ En Java hay que **doblar la barra**: `\d` se escribe `"\\d"`.

### Tabla de símbolos (¡apréndetela!)
| Símbolo | Significa | Ejemplo |
|---|---|---|
| `.` | cualquier carácter | `a.c` → abc, a5c |
| `\\d` | un dígito (0-9) | `\\d\\d` → 42 |
| `\\w` | letra, dígito o `_` | |
| `\\s` | espacio en blanco | |
| `[abc]` | a, b o c | `[aeiou]` vocal |
| `[^abc]` | NI a, NI b, NI c | |
| `[a-z]` `[A-Z]` `[0-9]` | rangos | |
| `[a-x&&[^cde]]` | resta (a-x menos c,d,e) | |
| `?` | 0 o 1 vez | `colou?r` |
| `*` | 0 o más veces | |
| `+` | 1 o más veces | |
| `{n}` | exactamente n veces | `\\d{7}` |
| `{n,}` | al menos n | `\\d{7,}` |
| `{n,m}` | entre n y m | `\\d{7,10}` |
| `a\|b` | a **o** b | `(si\|no)` |
| `( )` | grupo | |
| `^` `$` | inicio / fin (en `matches` ya está implícito) | |

### Patrones típicos de examen
| Qué | Regex en Java |
|---|---|
| DNI | `"\\d{8}[A-Z]"` |
| Móvil español | `"[67]\\d{8}"` |
| Matrícula (4 núm + 3 consonantes) | `"\\d{4}[BCDFGHJKLMNPRSTVWXYZ]{3}"` |
| Email simple | `"[\\w.]+@\\w+\\.[a-z]{2,}"` |
| Fecha dd/MM/yyyy | `"(0[1-9]\|[12]\\d\|3[01])/(0[1-9]\|1[0-2])/\\d{4}"` |
| Hora HH:mm | `"([01]\\d\|2[0-3]):[0-5]\\d"` |
| Código postal | `"\\d{5}"` |
| Solo letras | `"[a-zA-Z]+"` |
| Contraseña (8+, mayús, minús, dígito) | `"(?=.*[A-Z])(?=.*[a-z])(?=.*\\d).{8,}"` |

**Cómo CREAR un patrón (método):** divide el formato en trozos y traduce cada uno:
`"1234BCD"` → `4 dígitos` + `3 letras de un conjunto` → `\\d{4}` + `[BCD...]{3}`.

### Pattern y Matcher (buscar / extraer)
```java
import java.util.regex.*;

Pattern p = Pattern.compile("\\d+");
Matcher m = p.matcher("Tengo 3 gatos y 12 peces");
while (m.find()) {                 // find() = busca la siguiente coincidencia
    System.out.println(m.group()); // 3, luego 12
}

// Grupos con paréntesis
Matcher m2 = Pattern.compile("(\\d{2}):(\\d{2})").matcher("14:35");
if (m2.matches()) {                // matches() = todo el texto debe cumplirlo
    m2.group(1);  // "14"
    m2.group(2);  // "35"
}
```
Otros: `replaceAll("\\s+", " ")`, `split("[,;]")`.

---

## 2. FECHAS Y HORAS (`java.time`)
```java
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
```

### Crear
```java
LocalDate f = LocalDate.of(2026, 12, 25);   // año, mes, día
LocalDate hoy = LocalDate.now();
LocalTime h = LocalTime.of(9, 30);           // hora, minuto
LocalDateTime dt = LocalDateTime.of(2026, 12, 25, 9, 30);
LocalDateTime ahora = LocalDateTime.now();
```
Las clases son **inmutables**: `f.plusDays(1)` **devuelve** una nueva, no modifica `f`.

### Obtener datos
```java
f.getYear()  f.getMonthValue()  f.getDayOfMonth()
f.getDayOfWeek()     // enum DayOfWeek (FRIDAY...)
f.getMonth()         // enum Month
f.isLeapYear()
```

### Operar
```java
f.plusDays(5)  f.plusMonths(2)  f.plusYears(1)
f.minusWeeks(1)
dt.plusHours(3)  dt.minusMinutes(15)
f.isBefore(otra)  f.isAfter(otra)  f.isEqual(otra)
```

### Diferencias
```java
ChronoUnit.DAYS.between(f1, f2);     // días (long)
ChronoUnit.MONTHS.between(f1, f2);
Period p = Period.between(f1, f2);   // p.getYears(), p.getMonths(), p.getDays()
Duration d = Duration.between(h1, h2); // d.toMinutes(), d.toHours(), d.getSeconds()
```
- `Period` → fechas (años/meses/días). `Duration` → horas (h/min/seg).

### Formatear y parsear (String ↔ fecha)
```java
DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
String s = f.format(fmt);                   // fecha → String "25/12/2026"
LocalDate g = LocalDate.parse("25/12/2026", fmt); // String → fecha
LocalDate h2 = LocalDate.parse("2026-12-25");     // formato ISO: sin formatter
```
| Letra | Significa |
|---|---|
| `yyyy` | año (2026) |
| `MM` | mes **(M mayúscula)** |
| `dd` | día |
| `HH` | hora 0-23 |
| `mm` | minutos **(m minúscula)** |
| `ss` | segundos |

⚠️ `MM` = mes, `mm` = minutos. Error muy típico.
⚠️ Si el String no encaja con el patrón → `DateTimeParseException`.
⚠️ `LocalDate.of(2026, 2, 30)` → `DateTimeException` (fecha inexistente).

---

## 3. EPOCH (segundos desde 01/01/1970 00:00 UTC)

```java
// Ahora
long seg = Instant.now().getEpochSecond();   // segundos
long ms  = System.currentTimeMillis();       // milisegundos

// LocalDateTime → epoch (hay que indicar la zona/offset)
long e = LocalDateTime.of(2026,12,11,12,0).toEpochSecond(ZoneOffset.UTC);

// epoch → LocalDateTime
LocalDateTime dt = LocalDateTime.ofEpochSecond(e, 0, ZoneOffset.UTC);
// (el 0 son los nanosegundos)

// epoch → con zona horaria (ej. España)
LocalDateTime es = LocalDateTime.ofInstant(Instant.ofEpochSecond(e), ZoneId.of("Europe/Madrid"));

// LocalDate → epoch (medianoche UTC)
long dia = LocalDate.of(2026,12,11).atStartOfDay().toEpochSecond(ZoneOffset.UTC);
```
Útil: 1 día = 86 400 s · 1 hora = 3 600 s · epoch 0 = `1970-01-01T00:00`.

---

## 4. FORMAT / PRINTF
```java
String s = String.format("%.2f", 3.14159);    // "3.14"
System.out.printf("%s tiene %d años%n", "Ana", 20);  // %n = salto de línea
```
| Código | Tipo | Ejemplo → resultado |
|---|---|---|
| `%d` | entero | `%d` con 7 → 7 |
| `%f` | decimal | `%f` → 3.141590 |
| `%.2f` | 2 decimales | → 3.14 |
| `%s` | String (o cualquier objeto) | |
| `%c` | char | |
| `%b` | boolean | |
| `%x` | hexadecimal | 255 → ff |
| `%e` | notación científica | |
| `%%` | el símbolo % | |
| `%n` | salto de línea | |

**Anchura y relleno:**
| Formato | Resultado con 7 / "Ana" |
|---|---|
| `%5d` | `"    7"` (derecha) |
| `%-5d` | `"7    "` (izquierda) |
| `%05d` | `"00007"` |
| `%10s` | `"       Ana"` |
| `%-10s` | `"Ana       "` |
| `%8.2f` | `"    3.14"` |
| `%,d` | separador de miles → `1,234,567` |
| `%+d` | muestra el signo → `+7` |

⚠️ `%d` solo con enteros; `%f` solo con decimales → si no, `IllegalFormatConversionException`.
⚠️ Dependiendo del idioma del sistema, el decimal puede salir con coma (3,14).

---

## 5. ENUMS
```java
enum Dia { LUNES, MARTES, MIERCOLES, JUEVES, VIERNES, SABADO, DOMINGO }

Dia d = Dia.VIERNES;
```
| Método | Qué hace |
|---|---|
| `Dia.values()` | array con todos los valores |
| `Dia.valueOf("LUNES")` | String → enum (si no existe: `IllegalArgumentException`) |
| `d.name()` | nombre como String |
| `d.ordinal()` | posición (empieza en 0) |
| `d.compareTo(otro)` | diferencia de ordinales |
| `d == Dia.LUNES` | se comparan con `==` |
| `d.toString()` | por defecto, igual que `name()` |

### Recorrer y usar en switch
```java
for (Dia x : Dia.values()) System.out.println(x);

switch (d) {
    case SABADO:           // ¡sin escribir Dia.SABADO!
    case DOMINGO:
        System.out.println("Finde"); break;
    default:
        System.out.println("Laborable");
}
```

### Enum con atributos, constructor y métodos
```java
enum Nivel {
    BAJO(1), MEDIO(5), ALTO(10);          // ← los valores van PRIMERO y acaban en ;

    private final int valor;

    Nivel(int valor) {                     // constructor (implícitamente private)
        this.valor = valor;
    }

    public int getValor() { return valor; }
}

Nivel.ALTO.getValor();   // 10
```
- Un enum **no se instancia** con `new`.
- Puede ir dentro de una clase o en su propio archivo (`Nivel.java`).
- Puede tener métodos normales e incluso implementar interfaces.
- Pueden declararse atributos de tipo enum en una clase: `private Dia dia;`

---

## 6. STRINGBUILDER
`String` es **inmutable**: cada `+` crea un objeto nuevo. `StringBuilder` es **mutable** y eficiente para construir textos en bucles.

```java
StringBuilder sb = new StringBuilder();          // vacío
StringBuilder sb2 = new StringBuilder("Hola");   // con texto inicial
```
| Método | Qué hace |
|---|---|
| `append(x)` | añade al final (acepta cualquier tipo) — devuelve el propio sb |
| `insert(pos, x)` | inserta en la posición |
| `reverse()` | invierte |
| `deleteCharAt(i)` | borra el carácter i |
| `delete(ini, fin)` | borra de ini a fin (fin **no** incluido) |
| `replace(ini, fin, "txt")` | reemplaza ese tramo |
| `setCharAt(i, c)` | cambia un carácter |
| `charAt(i)` | lee un carácter |
| `length()` | longitud |
| `indexOf("x")` | posición |
| `toString()` | **convierte a String** |

```java
// Invertir
String inv = new StringBuilder("hola").reverse().toString();   // "aloh"

// Encadenar
sb.append("a").append(5).append('c');

// Lista sin coma final
StringBuilder sb = new StringBuilder();
for (int i = 1; i <= 5; i++) {
    sb.append(i);
    if (i < 5) sb.append(", ");
}
```
⚠️ No se compara con `==` ni se asigna a un `String` sin `.toString()`.
⚠️ `sb1.equals(sb2)` **no** compara contenido → usa `sb1.toString().equals(sb2.toString())`.

---

## 7. REPASO POO (de tus apuntes UD3)

### Herencia
```java
public class Persona {
    private String nombre;
    public Persona(String nombre) { this.nombre = nombre; }
    public void mostrar() { System.out.println("Nombre: " + nombre); }
}

public class Alumno extends Persona {
    private int exp;
    public Alumno(String nombre, int exp) {
        super(nombre);                 // 1ª línea: llama al constructor del padre
        this.exp = exp;
    }
    @Override
    public void mostrar() {            // sobrescritura
        super.mostrar();               // reutiliza el método del padre
        System.out.println("Exp: " + exp);
    }
}
```
- Si el padre **no** tiene constructor sin parámetros y no llamas a `super(...)` → **error de compilación**.
- `final class` → no se puede heredar. `final` método → no se puede sobrescribir.
- `protected` → accesible por la clase y las subclases.

### Polimorfismo
```java
Persona p = new Alumno("Ana", 1);   // variable del padre, objeto del hijo
p.mostrar();                         // ejecuta mostrar() de ALUMNO
```
👉 **Lo que decide qué método se ejecuta es el tipo del OBJETO, no el de la variable.**

### Clases abstractas
```java
public abstract class Figura {
    public abstract double area();           // sin cuerpo
    public void saludar() { ... }            // método normal permitido
}
```
- **No se pueden instanciar** (`new Figura()` → error).
- Las subclases **deben** implementar los métodos abstractos (o ser abstractas también).
- Una clase no puede ser `abstract` y `final` a la vez.
- No existen constructores ni métodos `static` abstractos.

### Interfaces
```java
public interface Figura {
    float PI = 3.1416f;       // constante (public static final)
    float area();             // método (public abstract)
}

public class Circulo implements Figura {
    public float area() { ... }    // ¡obligatorio y public!
}
```
- Una clase puede implementar **varias** interfaces: `implements A, B`.
- No se instancian, pero sí se usan como tipo: `Figura f = new Circulo();`
- Hereda de una sola clase (`extends`) pero puede implementar muchas interfaces.

### Otros conceptos de POO (UD3.1)
- `this` → referencia al objeto actual.
- Constructor por defecto: solo existe si **no** defines ninguno. Pone 0 / false / null.
- `static` → pertenece a la clase, no al objeto. `final` → constante.
- Asignar objetos copia la **referencia**, no el objeto: `Cubo c2 = c1;` → ambos apuntan al mismo.
- Array de objetos: `Persona[] v = new Persona[3];` crea 3 referencias `null`; hay que hacer `v[0] = new Persona(...)`.
- Visibilidad: `public` (todos) · `protected` (clase+subclases+paquete) · `private` (solo la clase).

---

## 8. ERRORES / EXCEPCIONES TÍPICAS
| Excepción | Cuándo |
|---|---|
| `ArrayIndexOutOfBoundsException` | índice fuera del array |
| `StringIndexOutOfBoundsException` | charAt/substring fuera de rango |
| `NullPointerException` | usar un objeto que es `null` |
| `NumberFormatException` | `Integer.parseInt("abc")` |
| `InputMismatchException` | `nextInt()` y el usuario escribe texto |
| `DateTimeParseException` | `LocalDate.parse` con formato incorrecto |
| `IllegalArgumentException` | `Enum.valueOf("NOEXISTE")` |
| `ArithmeticException` | dividir enteros entre 0 |
