# Input & Output - Automated Coffee Machine Startup with Repeated Humorous Message
class CoffeeMachine:
    
    def print_message(self):
        for _ in range(3):
            print("I need coffee too!!")


# Main execution
if __name__ == "__main__":
    machine = CoffeeMachine()   # Object creation
    machine.print_message()     # Method call
