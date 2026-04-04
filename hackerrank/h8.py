# Input & Output - ASCII Decoder Tool
class ASCIIDecoder:
    
    def get_character(self, value):
        return chr(value)


if __name__ == "__main__":
    value = int(input())
    decoder = ASCIIDecoder()          # Object creation
    print(decoder.get_character(value))
