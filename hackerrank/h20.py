# Decision Making - Emma's Travel Scheduler
class MonthDays:
    
    def print_days(self, year, month):

        if year < 1900 or year > 9999:
            print(0)
            return

        leap = False
        if (year % 400 == 0) or (year % 4 == 0 and year % 100 != 0):
            leap = True

        if month == 2:
            days = 29 if leap else 28
        elif month in [1, 3, 5, 7, 8, 10, 12]:
            days = 31
        elif month in [4, 6, 9, 11]:
            days = 30
        else:
            print(0)
            return

        print(f"{days} Days")


if __name__ == "__main__":
    year = int(input())
    month = int(input())

    md = MonthDays()       # Object creation
    md.print_days(year, month)