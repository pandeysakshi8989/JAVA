# Operators - Enciphering Secret Messages for a Security System
class Cipher:
    
    def encipher(self, ch, key):
        key = key % 26   # handle large keys
        
        if ch.isupper():
            return chr(ord('A') + (ord(ch) - ord('A') + key) % 26)
        else:
            return chr(ord('a') + (ord(ch) - ord('a') + key) % 26)


if __name__ == "__main__":
    ch = input().strip()
    key = int(input())

    cipher = Cipher()           # Object creation
    print(cipher.encipher(ch, key))