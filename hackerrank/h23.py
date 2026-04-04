# Decision Making - Machine Settings Adjustment for Precision Manufacturing
class MachineSettings:
    def get_nth_term(self, n):
        if n % 2 != 0:     # Odd position
            return n - 1
        else:              # Even position
            return (n - 2) // 2

n = int(input())
ms = MachineSettings()
print(ms.get_nth_term(n))