# Operators - Ship Rounds
import math

class ShipTransport:
    
    def calculate_rounds(self, capacity, people):
        rounds = math.ceil(people / capacity)
        print(rounds)


if __name__ == "__main__":
    capacity = int(input())
    people = int(input())

    ship = ShipTransport()         # Object creation
    ship.calculate_rounds(capacity, people)