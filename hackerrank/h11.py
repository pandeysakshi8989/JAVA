# Operators - Geometric progression
class GeometricProgression:
    
    def find_nth_term(self, g2, g3, n):
        r = g3 / g2
        g1 = g2 / r
        gn = g1 * (r ** (n - 1))
        print("{:.3f}".format(gn))


if __name__ == "__main__":
    g2 = float(input())
    g3 = float(input())
    n = int(input())

    gp = GeometricProgression()     # Object creation
    gp.find_nth_term(g2, g3, n)     # Method call