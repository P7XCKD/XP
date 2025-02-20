```python
import random

def caesar_cipher(text, shift):
    """Applies a basic Caesar cipher shift."""
    result = ""
    for char in text:
        if char.isupper():
            result += chr((ord(char) - 65 + shift) % 26 + 65)
        elif char.islower():
            result += chr((ord(char) - 97 + shift) % 26 + 97)
        else:
            result += char
    return result

def rot13(text):
    """Applies ROT13 cipher."""
    return caesar_cipher(text, 13)

def random_shift(text):
    """Applies a random shift between 1 and 25."""
    shift = random.randint(1, 25)
    return caesar_cipher(text, shift), shift

def keyword_cipher(text, keyword):
    """Applies a keyword-based substitution cipher."""
    alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
    key = "".join(sorted(set(keyword.upper()), key=keyword.index))
    shifted_alphabet = key + ''.join([c for c in alphabet if c not in key])
    mapping = str.maketrans(alphabet + alphabet.lower(), shifted_alphabet + shifted_alphabet.lower())
    return text.translate(mapping)

def multi_level_cipher(text, shifts):
    """Applies multiple shifts in sequence."""
    for shift in shifts:
        text = caesar_cipher(text, shift)
    return text

def atbash_cipher(text):
    """Applies Atbash cipher (reverse alphabet)."""
    alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
    reversed_alphabet = alphabet[::-1]
    mapping = str.maketrans(alphabet + alphabet.lower(), reversed_alphabet + reversed_alphabet.lower())
    return text.translate(mapping)

def atbash_caesar(text, shift):
    """Applies Atbash followed by a Caesar shift."""
    return caesar_cipher(atbash_cipher(text), shift)

def polygraphic_cipher(text, key):
    """Simple polygraphic cipher based on key mapping."""
    key_map = {chr(65 + i): key[i] for i in range(len(key))}
    return "".join(key_map.get(c, c) for c in text.upper())

def monographic_cipher(text, key):
    """A variant of polygraphic cipher."""
    return polygraphic_cipher(text, key)

def fibonacci_shift(text):
    """Shifts letters based on Fibonacci sequence."""
    fibs = [0, 1]
    while len(fibs) < len(text):
        fibs.append(fibs[-1] + fibs[-2])

    return "".join(
        chr((ord(c) - 65 + fibs[i]) % 26 + 65) if c.isupper() 
        else chr((ord(c) - 97 + fibs[i]) % 26 + 97) if c.islower() 
        else c 
        for i, c in enumerate(text)
    )

def vignere_cipher(text, key):
    """Applies Vigenère cipher."""
    key = key.upper()
    key_length = len(key)
    result = ""

    for i, char in enumerate(text):
        if char.isalpha():
            shift = ord(key[i % key_length]) - 65
            result += caesar_cipher(char, shift)
        else:
            result += char

    return result


```