# Operators - Printing Job
class PrintingJob:
    
    def calculate_waiting_time(self, n, x):
        printing_time = (n - 1) * 10
        arrival_time = (n - 1) * x
        waiting_time = printing_time - arrival_time

        return max(waiting_time, 0)


if __name__ == "__main__":
    n = int(input())
    x = int(input())

    job = PrintingJob()              # Object creation
    print(job.calculate_waiting_time(n, x))