# Operators - Calculating the Paint Coverage Area for Circular Objects
class Circle:
    def __init__(self, diameter):
        self.diameter = diameter

    def calculate_area(self):
        radius = self.diameter / 2
        return 3.14 * radius * radius


d = int(input())
circle = Circle(d)
area = circle.calculate_area()
print(f"{area:.2f}")