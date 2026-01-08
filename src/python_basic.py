# Python Basics - Compare with Java!

# ========================================
# VARIABLES (No type declarations needed!)
# ========================================

# Python figures out types automatically
small_number = 127
regular_number = 2147483647
big_number = 9223372036854775807  # No L needed like Java

decimal1 = 3.14  # No f needed like Java
decimal2 = 3.14159265

is_python_fun = True  # Capital T (different from Java's lowercase)

letter = 'D'

name = "Daniel"
school = "NAIT"

# ========================================
# PRINTING (Much simpler than Java!)
# ========================================

print("=== Python Variables ===")
print(f"byte equivalent: {small_number}")
print(f"int equivalent: {regular_number}")
print(f"double equivalent: {decimal2}")
print(f"boolean equivalent: {is_python_fun}")
print(f"char equivalent: {letter}")

print("\n=== String Formatting ===")
# Method 1: f-strings (most common, cleanest)
print(f"My name is {name} and I study at {school}")

# Method 2: .format()
print("My name is {} and I study at {}".format(name, school))

# Method 3: % formatting (old style, like Java's printf)
print("My name is %s and I study at %s" % (name, school))

# ========================================
# BASIC OPERATIONS
# ========================================

a = 10
b = 3

print("\n=== Math Operations ===")
print(f"Addition: {a + b}")
print(f"Subtraction: {a - b}")
print(f"Multiplication: {a * b}")
print(f"Division: {a / b}")  # Returns float! (different from Java)
print(f"Integer Division: {a // b}")  # Floor division
print(f"Modulus: {a % b}")
print(f"Exponent: {a ** b}")  # 10^3 = 1000 (Java doesn't have this operator!)

# ========================================
# CONTROL FLOW
# ========================================

print("\n=== IF STATEMENTS ===")

age = 20

if age >= 18:
    print("You are an adult")
else:
    print("You are a minor")

# Multiple conditions
grade = 85

if grade >= 90:
    print("Grade: A")
elif grade >= 80:  # "elif" instead of "else if"
    print("Grade: B")
elif grade >= 70:
    print("Grade: C")
else:
    print("Grade: F")

print("\n=== FOR LOOPS ===")

# Range-based for loop (most common)
print("Counting 1 to 5:")
for i in range(1, 6):  # range(start, stop) - stop is exclusive!
    print(f"i = {i}")

# Counting down
print("\nCountdown:")
for i in range(5, 0, -1):  # range(start, stop, step)
    print(i)
print("Blast off!")

# Loop through a list
print("\nLoop through list:")
fruits = ["apple", "banana", "orange"]
for fruit in fruits:
    print(f"I like {fruit}")

print("\n=== WHILE LOOPS ===")

count = 1
while count <= 5:
    print(f"Count: {count}")
    count += 1  # Same as count = count + 1

# ========================================
# LISTS (Like Java's ArrayList)
# ========================================

print("\n=== LISTS ===")

# Create a list
numbers = [1, 2, 3, 4, 5]
print(f"Original list: {numbers}")

# Add items
numbers.append(6)  # Add to end
print(f"After append: {numbers}")

# Access by index
print(f"First item: {numbers[0]}")
print(f"Last item: {numbers[-1]}")  # Negative indexing!

# Slice (get a range)
print(f"First 3 items: {numbers[0:3]}")
print(f"Last 2 items: {numbers[-2:]}")

# List comprehension (powerful Python feature!)
squares = [x**2 for x in range(1, 6)]
print(f"Squares: {squares}")

# ========================================
# FUNCTIONS (Like Java methods)
# ========================================

print("\n=== FUNCTIONS ===")

def greet(name):
    """This is a docstring - describes what the function does"""
    return f"Hello, {name}!"

def add_numbers(a, b):
    return a + b

def calculate_grade(score):
    if score >= 90:
        return "A"
    elif score >= 80:
        return "B"
    elif score >= 70:
        return "C"
    elif score >= 60:
        return "D"
    else:
        return "F"

# Call functions
print(greet("Daniel"))
print(f"Sum: {add_numbers(10, 5)}")
print(f"Grade for 85: {calculate_grade(85)}")

# ========================================
# PYTHON VS JAVA DIFFERENCES
# ========================================

print("\n=== KEY DIFFERENCES ===")
print("1. No semicolons needed!")
print("2. Indentation matters (no curly braces)")
print("3. No type declarations")
print("4. 'elif' instead of 'else if'")
print("5. 'True/False' capitalized")
print("6. Division always returns float")
print("7. Negative indexing in lists")
print("8. List comprehensions")
print("9. 'def' for functions, not type declarations")
print("10. Much less verbose!")