# Input & Output - Student Information Management System
class Student:
    
    def __init__(self, name, age, cgpa, grade):
        self.name = name
        self.age = age
        self.cgpa = cgpa
        self.grade = grade
    
    def display_details(self):
        truncated = int(self.cgpa * 100) / 100   # Truncate, not round
        print("Name:", self.name)
        print("Age:", self.age)
        print("CGPA: {:.2f}".format(truncated))
        print("Grade:", self.grade)


if __name__ == "__main__":
    name = input().strip()
    age = int(input())
    cgpa = float(input())
    grade = input().strip()

    student = Student(name, age, cgpa, grade)
    student.display_details()