# Input & Output - Character Analysis Tool
class CharacterAnalyzer:
    
    def get_ascii(self, ch):
        return ord(ch)


if __name__ == "__main__":
    ch = input().strip()
    analyzer = CharacterAnalyzer()        # Object creation
    print(analyzer.get_ascii(ch))         # Method call
