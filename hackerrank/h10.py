# Input & Output - Mathematical Operations Calculator
import math

class MathCalculator:
    
    def calculate(self, a, b):
        print("Square Root of first number:", math.sqrt(a))
        print("First number raised to the power of second number:", math.pow(a, b))
        print("Absolute value of first number:", abs(a))
        print("Absolute value of second number:", abs(b))


if __name__ == "__main__":
    a = float(input())
    b = float(input())

    calculator = MathCalculator()    # Object creation
    calculator.calculate(a, b)       # Method call
