void main() {
    // PRIMITIVE DATA TYPES
    byte smallNumber = 127;
    int regularNumber = 2147483647;
    long bigNumber = 9223372036854775807L;

    float decimal1 = 3.14f;
    double decimal2 = 3.14159265;

    boolean isJavaFun = true;
    char letter = 'D';

    String name = "Daniel";
    String school = "NAIT";

    // PRINTING
    IO.println("=== Primitive Types ===");
    IO.println("byte: " + smallNumber);
    IO.println("int: " + regularNumber);
    IO.println("double: " + decimal2);
    IO.println("boolean: " + isJavaFun);
    IO.println("char: " + letter);

    IO.println("\n=== String Concatenation ===");
    IO.println("My name is " + name + " and I study at " + school);

    String formatted = String.format("My name is %s and I study at %s", name, school);
    IO.println(formatted);

    // BASIC OPERATIONS
    int a = 10;
    int b = 3;

    IO.println("\n=== Math Operations ===");
    IO.println("Addition: " + (a + b));
    IO.println("Subtraction: " + (a - b));
    IO.println("Multiplication: " + (a * b));
    IO.println("Division: " + (a / b));
    IO.println("Modulus: " + (a % b));
    IO.println("Division (double): " + ((double)a / b));
}