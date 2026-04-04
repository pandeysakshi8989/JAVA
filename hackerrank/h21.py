# Decision Making - Identifying Mango Trees in a Garden
class MangoTree:
    
    def check_mango(self, rows, cols, tree_number):

        row = (tree_number - 1) // cols + 1
        col = (tree_number - 1) % cols + 1

        if row == 1 or col == 1 or col == cols:
            print("Yes")
        else:
            print("No")


if __name__ == "__main__":
    rows = int(input())
    cols = int(input())
    tree_number = int(input())

    mt = MangoTree()        # Object creation
    mt.check_mango(rows, cols, tree_number)  # Method call