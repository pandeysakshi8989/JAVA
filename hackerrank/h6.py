# Input & Output - Gym Membership Registration System
class GymMember:
    
    def __init__(self, name, membership):
        self.name = name
        self.membership = membership
    
    def display_details(self):
        print("Member Name:", self.name)
        print("Selected Membership:", self.membership)


if __name__ == "__main__":
    name = input().strip()
    membership = input().strip()

    member = GymMember(name, membership)   # Object creation
    member.display_details()               # Method call