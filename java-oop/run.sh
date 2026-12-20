#!/bin/bash
# Helper script to compile and run Java demo files
# Usage: ./run.sh <demo-name>
# Example: ./run.sh EncapsulationDemo

export PATH=/opt/homebrew/opt/openjdk@17/bin:$PATH
PROJECT_DIR="$(cd "$(dirname "$0")" && pwd)"
SRC_DIR="$PROJECT_DIR/src"
OUT_DIR="$PROJECT_DIR/out"

mkdir -p "$OUT_DIR"

# Map demo names to their fully-qualified class names
get_class() {
    case "$1" in
        EncapsulationDemo)     echo "com.example.app.oops.EncapsulationDemo" ;;
        InheritanceDemo)       echo "com.example.app.oops.InheritanceDemo" ;;
        PolymorphismDemo)      echo "com.example.app.oops.PolymorphismDemo" ;;
        AbstractionDemo)       echo "com.example.app.oops.AbstractionDemo" ;;
        ClassesAndObjectsDemo) echo "com.example.app.oops.ClassesAndObjectsDemo" ;;
        CollectionsDemo)       echo "com.example.app.collections.CollectionsDemo" ;;
        ExceptionDemo)         echo "com.example.app.exception.ExceptionDemo" ;;
        UserManagementDemo)    echo "com.example.app.service.UserManagementDemo" ;;
        Exercise1)             echo "com.example.app.exercises.Exercise1_BankAccount" ;;
        Exercise2)             echo "com.example.app.exercises.Exercise2_Polymorphism" ;;
        Exercise3)             echo "com.example.app.exercises.Exercise3_Collections" ;;
        Exercise4)             echo "com.example.app.exercises.Exercise4_CustomException" ;;
        Exercise5)             echo "com.example.app.exercises.Exercise5_MiniSystem" ;;
        *)                     echo "" ;;
    esac
}

if [ -z "$1" ]; then
    echo "Available demos:"
    echo ""
    echo "  OOP Concepts:"
    echo "    ./run.sh EncapsulationDemo"
    echo "    ./run.sh InheritanceDemo"
    echo "    ./run.sh PolymorphismDemo"
    echo "    ./run.sh AbstractionDemo"
    echo "    ./run.sh ClassesAndObjectsDemo"
    echo ""
    echo "  Other Topics:"
    echo "    ./run.sh CollectionsDemo"
    echo "    ./run.sh ExceptionDemo"
    echo "    ./run.sh UserManagementDemo"
    echo ""
    echo "  Exercises:"
    echo "    ./run.sh Exercise1  (BankAccount - Encapsulation)"
    echo "    ./run.sh Exercise2  (PaymentMethod - Polymorphism)"
    echo "    ./run.sh Exercise3  (Collections)"
    echo "    ./run.sh Exercise4  (Custom Exceptions)"
    echo "    ./run.sh Exercise5  (Mini Order System - Capstone)"
    exit 0
fi

CLASS="$(get_class "$1")"
if [ -z "$CLASS" ]; then
    echo "Unknown demo: $1"
    echo "Run './run.sh' with no arguments to see available demos."
    exit 1
fi

echo "Compiling all sources..."
find "$SRC_DIR" -name "*.java" | xargs javac -d "$OUT_DIR" 2>&1
if [ $? -ne 0 ]; then
    echo "Compilation failed!"
    exit 1
fi

echo "Running: $CLASS"
echo "---"
java -cp "$OUT_DIR" "$CLASS"
