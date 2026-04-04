# Decision Making - Finding Numerological Reduction of a Transaction ID
class Numerology:
    def get_reduction(self, n):
        if n < 10:        # Base condition
            return n

        digit_sum = 0
        while n > 0:
            digit_sum += n % 10
            n //= 10

        return self.get_reduction(digit_sum)  # Recursive call


n = int(input())
num = Numerology()
print(num.get_reduction(n))