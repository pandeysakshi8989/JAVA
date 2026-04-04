# Input & Output - User Registration System
class User:
    
    def __init__(self, age, name):
        self.age = age
        self.name = name
    
    def display_details(self):
        print("User Details:")
        print("Name:", self.name)
        print("Age:", self.age)


if __name__ == "__main__":
    age = int(input())
    name = input().strip()

    user = User(age, name)   # Object creation
    user.display_details()   # Method call