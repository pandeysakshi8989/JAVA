# Input & Output - Financial Application for Rounding Values
import math

class FinancialCalculator:
    
    def process_amount(self, amount):
        truncated = int(amount)
        rounded_up = math.ceil(amount)
        rounded_down = math.floor(amount)

        print(truncated)
        print(rounded_up)
        print(rounded_down)


if __name__ == "__main__":
    amount = float(input())
    calculator = FinancialCalculator()    # Object creation
    calculator.process_amount(amount)     # Method call