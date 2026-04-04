# Decision Making - Product Demand Forecasting in a Warehouse
class DemandForecast:
    def get_nth_term(self, n):
        if n % 2 != 0:   # Odd position
            return 2 ** (n // 2)
        else:            # Even position
            return 3 ** ((n // 2) - 1)

n = int(input())
df = DemandForecast()
print(df.get_nth_term(n))