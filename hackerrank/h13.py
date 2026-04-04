# Operators - Canopy Area
class Canopy:
    
    def calculate_area(self, d):
        area = 3.14 * d * d
        print(round(area))


if __name__ == "__main__":
    d = int(input())

    canopy = Canopy()      # Object creation
    canopy.calculate_area(d)
