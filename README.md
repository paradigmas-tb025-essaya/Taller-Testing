# Taller de Testing con JUnit 5

Proyecto tutorial para aprender testing unitario con JUnit 5 en Java, usando polimorfismo como caso de estudio.

## Requisitos previos

- **Java 17** o superior ([descargar](https://adoptium.net/))
- **Maven 3.8+** ([descargar](https://maven.apache.org/download.cgi))
- Un IDE: IntelliJ IDEA, Eclipse o VS Code con Extension Pack for Java

Verificar instalacion:

```bash
java --version
mvn --version
```

## Estructura del proyecto

```
taller-testing/
├── pom.xml                                    # Configuracion Maven + dependencia JUnit 5
├── src/
│   ├── main/java/com/taller/
│   │   ├── modelo/
│   │   │   ├── Figura.java                    # Interfaz (polimorfismo)
│   │   │   ├── Circulo.java                   # Implementacion
│   │   │   ├── Rectangulo.java                # Implementacion
│   │   │   └── Triangulo.java                 # Implementacion
│   │   └── servicio/
│   │       └── CalculadoraFiguras.java        # Servicio que usa polimorfismo
│   └── test/java/com/taller/
│       ├── modelo/
│       │   ├── CirculoTest.java               # Tests del Circulo
│       │   ├── RectanguloTest.java            # Tests del Rectangulo
│       │   └── TrianguloTest.java             # Tests del Triangulo
│       └── servicio/
│           └── CalculadoraFigurasTest.java    # Tests del servicio
```

## Como ejecutar los tests

```bash
# Ejecutar todos los tests
mvn test

# Ejecutar tests de una clase especifica
mvn test -Dtest=CirculoTest

# Ejecutar un test especifico
mvn test -Dtest=CirculoTest#deberiaRetornarNombreCorrecto
```

---

## Guia del Taller: Testing Unitario con JUnit 5

### 1. Que es un test unitario?

Un **test unitario** verifica el comportamiento de una unidad pequena de codigo (generalmente un metodo) de forma aislada. El objetivo es asegurar que cada pieza funcione correctamente por separado.

### 2. Configuracion de JUnit 5 en Maven

Para usar JUnit 5 en un proyecto Maven, se agrega la dependencia en el `pom.xml`:

```xml
<dependencies>
    <dependency>
        <groupId>org.junit.jupiter</groupId>
        <artifactId>junit-jupiter</artifactId>
        <version>5.10.2</version>
        <scope>test</scope>
    </dependency>
</dependencies>

<build>
    <plugins>
        <plugin>
            <groupId>org.apache.maven.plugins</groupId>
            <artifactId>maven-surefire-plugin</artifactId>
            <version>3.2.5</version>
        </plugin>
    </plugins>
</build>
```

> **Nota:** El `scope` es `test` porque JUnit solo se necesita para compilar y ejecutar tests, no en produccion.

### 3. Anatomia de un test

Cada test sigue el patron **AAA (Arrange-Act-Assert)**:

```java
@Test
@DisplayName("deberia calcular el area correctamente")
void deberiaCalcularArea() {
    // Arrange - preparar los datos
    Rectangulo rectangulo = new Rectangulo(4.0, 6.0);

    // Act - ejecutar la accion
    double area = rectangulo.calcularArea();

    // Assert - verificar el resultado
    assertEquals(24.0, area);
}
```

### 4. Anotaciones principales de JUnit 5

| Anotacion | Descripcion |
|---|---|
| `@Test` | Marca un metodo como test |
| `@DisplayName("...")` | Nombre descriptivo para el reporte |
| `@BeforeEach` | Se ejecuta antes de **cada** test |
| `@AfterEach` | Se ejecuta despues de **cada** test |
| `@BeforeAll` | Se ejecuta una vez antes de **todos** los tests (debe ser `static`) |
| `@Nested` | Agrupa tests relacionados en clases internas |
| `@ParameterizedTest` | Test que se ejecuta multiples veces con diferentes datos |
| `@CsvSource` | Provee datos para tests parametrizados |
| `@Disabled` | Desactiva un test temporalmente |

### 5. Assertions mas usadas

```java
// Verificar igualdad
assertEquals(esperado, actual);
assertEquals(esperado, actual, delta);  // para doubles con tolerancia

// Verificar condiciones booleanas
assertTrue(condicion);
assertFalse(condicion);

// Verificar nulidad
assertNull(objeto);
assertNotNull(objeto);

// Verificar identidad de referencia (mismo objeto)
assertSame(esperado, actual);

// Verificar que se lanza una excepcion
assertThrows(TipoExcepcion.class, () -> {
    codigoQueLanzaExcepcion();
});
```

### 6. Buenas practicas aplicadas en este proyecto

1. **Nombres descriptivos**: Los metodos de test explican que se esta verificando
   ```java
   void deberiaLanzarExcepcionConRadioNegativo()
   ```

2. **Un assert por concepto**: Cada test verifica un solo comportamiento

3. **Tests independientes**: Ningun test depende de otro. Usamos `@BeforeEach` para estado limpio

4. **Patron AAA**: Arrange (preparar), Act (ejecutar), Assert (verificar)

5. **Tests de casos limite**: Probamos valores invalidos (cero, negativo, nulo, lista vacia)

6. **`@Nested` para organizar**: Agrupamos tests por metodo o funcionalidad

7. **Tests parametrizados**: Reutilizamos logica con `@ParameterizedTest` y `@CsvSource`

### 7. Polimorfismo en los tests

El servicio `CalculadoraFiguras` trabaja con la interfaz `Figura`, sin conocer las clases concretas. Esto permite:

```java
// La lista acepta CUALQUIER implementacion de Figura
List<Figura> figuras = Arrays.asList(
    new Circulo(1.0),
    new Rectangulo(3.0, 4.0),
    new Triangulo(3.0, 4.0, 5.0)
);

double total = calculadora.sumarAreas(figuras);
```

En los tests, verificamos que el polimorfismo funciona correctamente: el servicio calcula areas y perimetros sin importar el tipo concreto de figura.

### 8. Como crear tu propio proyecto de tests desde cero

```bash
# 1. Crear proyecto Maven
mvn archetype:generate \
  -DgroupId=com.miproyecto \
  -DartifactId=mi-proyecto-testing \
  -DarchetypeArtifactId=maven-archetype-quickstart \
  -DarchetypeVersion=1.4 \
  -DinteractiveMode=false

# 2. Entrar al proyecto
cd mi-proyecto-testing

# 3. Editar pom.xml: agregar JUnit 5 (ver seccion 2)

# 4. Crear tu clase en src/main/java/com/miproyecto/
# 5. Crear tu test en src/test/java/com/miproyecto/ con sufijo "Test"
# 6. Ejecutar los tests
mvn test
```

> **Convencion importante**: Maven busca tests en `src/test/java/` y las clases deben terminar en `Test` (ej: `CirculoTest.java`).

### 9. Ejercicios sugeridos

1. **Agregar una nueva figura**: Crear la clase `Pentagono` que implemente `Figura` y escribir sus tests
2. **Nuevo metodo en el servicio**: Agregar `contarFigurasPorTipo(List<Figura> figuras, String nombre)` y testearlo
3. **Test de excepcion personalizada**: Crear `FiguraInvalidaException` y usarla en vez de `IllegalArgumentException`
4. **Tests parametrizados**: Agregar `@ParameterizedTest` a `CirculoTest` para probar multiples radios
