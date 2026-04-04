# Input & Output - Customer Service System Welcome Screen
class CustomerService:
    
    def greet_user(self, name):
        print("Welcome\t" + name)


if __name__ == "__main__":
    name = input().strip()
    service = CustomerService()      # Object creation
    service.greet_user(name)         # Method call
