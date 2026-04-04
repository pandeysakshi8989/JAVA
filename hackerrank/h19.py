# Operators - Distributed Packaging in a Warehouse
class Warehouse:
    
    def calculate_leftover_sum(self, n, div):
        total = 0
        for i in range(1, n + 1):
            total += i % div
        return total


if __name__ == "__main__":
    n = int(input())
    div = int(input())

    w = Warehouse()                 # Object creation
    print(w.calculate_leftover_sum(n, div))