# Operators - Efficient Task Scheduling for a Delivery System
class TaskScheduler:
    
    def calculate_sum(self, n, k):
        total_sum = n * (n + 1) // 2
        count = n // k
        excluded_sum = k * count * (count + 1) // 2
        return total_sum - excluded_sum


if __name__ == "__main__":
    n = int(input())
    k = int(input())

    ts = TaskScheduler()          # Object creation
    print(ts.calculate_sum(n, k))