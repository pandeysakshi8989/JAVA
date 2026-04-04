#Operators - Optimizing Stock Profit from Two Trading Windows
class StockProfit:
    
    def max_product(self, l1, r1, l2, r2):
        return max(
            l1 * l2,
            l1 * r2,
            r1 * l2,
            r1 * r2
        )


if __name__ == "__main__":
    l1, r1, l2, r2 = map(int, input().split())

    sp = StockProfit()          # Object creation
    print(sp.max_product(l1, r1, l2, r2))