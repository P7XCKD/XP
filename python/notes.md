## cipher.py 
contains ciphers (main file)
```python
import random
import string

def caesar_cipher(text: str, shift: int) -> str:
    """
    Shifts each letter in the input text by a specified amount.
    
    - Works with both uppercase and lowercase letters.
    - Non-alphabetic characters remain unchanged.
    - Uses modular arithmetic to wrap around the alphabet.
    """
    result = ""
    for char in text:
        if char.isalpha():
            base = 65 if char.isupper() else 97
            result += chr((ord(char) - base + shift) % 26 + base)
        else:
            result += char
    return result

def rot13(text: str) -> str:
    """
    A specific implementation of the Caesar cipher with a fixed shift of 13.
    
    - Effectively reverses itself when applied twice.
    - Commonly used for simple text obfuscation.
    - Works for both uppercase and lowercase letters.
    """
    return caesar_cipher(text, 13)

def random_shift_cipher(text: str) -> tuple[str, int]:
    """
    Encrypts the text using a Caesar cipher with a randomly chosen shift value.
    
    - The shift value is randomly selected between 1 and 25.
    - Returns both the encrypted text and the shift used.
    """
    shift = random.randint(1, 25)
    return caesar_cipher(text, shift), shift

def keyword_cipher(text: str, keyword: str) -> str:
    """
    Implements a keyword-based substitution cipher.
    
    - Constructs a unique alphabet using the provided keyword.
    - Duplicates in the keyword are removed while preserving order.
    - The remaining letters of the alphabet are appended to form a complete mapping.
    - Works with both uppercase and lowercase text.
    """
    alphabet = string.ascii_lowercase  # Standard alphabet
    
    # Remove duplicates from keyword while preserving order
    seen = set()
    keyword_unique = "".join(ch for ch in keyword.lower() if not (ch in seen or seen.add(ch)))
    
    # Generate cipher alphabet
    remaining_letters = "".join(ch for ch in alphabet if ch not in keyword_unique)
    key = keyword_unique + remaining_letters  # Ensure 26 letters in total

    # Create translation table for both lowercase and uppercase
    table = str.maketrans(alphabet + alphabet.upper(), key + key.upper())

    return text.translate(table)

def atbash_cipher(text: str) -> str:
    """
    Implements the Atbash cipher, a simple monoalphabetic substitution cipher.
    
    - The alphabet is reversed (A ↔ Z, B ↔ Y, etc.).
    - Works with both uppercase and lowercase letters.
    - Non-alphabetic characters remain unchanged.
    """
    alphabet = string.ascii_lowercase
    reversed_alphabet = alphabet[::-1]
    table = str.maketrans(alphabet + alphabet.upper(), reversed_alphabet + reversed_alphabet.upper())
    return text.translate(table)

def atbash_caesar_cipher(text: str, shift: int) -> str:
    """
    Combines the Atbash cipher with the Caesar cipher.
    
    - First, applies the Atbash cipher (reversing the alphabet).
    - Then, applies a Caesar cipher shift to the reversed text.
    - The result is a double-encrypted message.
    """
    atbash_text = atbash_cipher(text)
    return caesar_cipher(atbash_text, shift)

def vigenere_cipher(text: str, key: str) -> str:
    """
    Implements the Vigenère cipher, a polyalphabetic substitution cipher.
    
    - Uses a repeating keyword to determine shifts for each letter.
    - Each letter is shifted by the corresponding letter in the key.
    - Works with both uppercase and lowercase letters.
    - Non-alphabetic characters remain unchanged.
    """
    key = key.lower()
    key_length = len(key)
    key_as_int = [ord(i) - 97 for i in key]
    text_as_int = [ord(i) - (65 if i.isupper() else 97) for i in text if i.isalpha()]
    ciphertext = ''
    index = 0
    for char in text:
        if char.isalpha():
            base = 65 if char.isupper() else 97
            value = (text_as_int[index] + key_as_int[index % key_length]) % 26
            ciphertext += chr(value + base)
            index += 1
        else:
            ciphertext += char
    return ciphertext
  ```
    

***
## main.py 
contains gui of the code and imports cipher.py 
```python
import tkinter as tk
from tkinter import ttk
import cipher
import string



def apply_all_ciphers():
    text = text_entry.get().upper()
    shift = int(shift_entry.get()) if shift_entry.get().isdigit() else 3
    keyword = keyword_entry.get().upper() or "KEYWORD"
    vigenere_key = vigenere_key_entry.get().upper() or "VIGENERE"

    # Generate a single random shift for this execution
    random_cipher, rand_shift = cipher.random_shift_cipher(text)

    # Update output fields
    caesar_output_var.set(cipher.caesar_cipher(text, shift))
    rot13_output_var.set(cipher.rot13(text))
    random_output_var.set(f"{random_cipher} (Shift {rand_shift})")  # Ensure single shift
    keyword_output_var.set(cipher.keyword_cipher(text, keyword))
    atbash_output_var.set(cipher.atbash_cipher(text))
    atbash_caesar_output_var.set(cipher.atbash_caesar_cipher(text, shift))
    vigenere_output_var.set(cipher.vigenere_cipher(text, vigenere_key))

    # Clear previous table data
    for row in cipher_table.get_children():
        cipher_table.delete(row)

    # Use the same random shift for all characters in the table
    for char in string.ascii_uppercase:
        caesar_mapping = cipher.caesar_cipher(char, shift)
        rot13_mapping = cipher.rot13(char)
        random_mapping = cipher.caesar_cipher(char, rand_shift)  # Apply same shift to all letters
        keyword_mapping = cipher.keyword_cipher(char, keyword)
        atbash_mapping = cipher.atbash_cipher(char)
        atbash_caesar_mapping = cipher.atbash_caesar_cipher(char, shift)
        vigenere_mapping = cipher.vigenere_cipher(char, vigenere_key)

        values = [char, caesar_mapping, rot13_mapping, random_mapping,
                  keyword_mapping, atbash_mapping, atbash_caesar_mapping, vigenere_mapping]
        item = cipher_table.insert("", "end", values=values)

        # Highlight characters that exist in the input
        if char in text:
            cipher_table.tag_configure("highlight", background="lightblue")
            cipher_table.item(item, tags=("highlight",))


# Create the main window
root = tk.Tk()
root.title("Cipher Toolkit By PR7BZ")

# Configure grid layout
root.columnconfigure(0, weight=1)
root.columnconfigure(1, weight=2)

# Left Frame: User Inputs & Output
left_frame = ttk.Frame(root, padding=10)
left_frame.grid(row=0, column=0, sticky="nsew")

# Right Frame: Cipher Mapping Table
right_frame = ttk.Frame(root, padding=10)
right_frame.grid(row=0, column=1, sticky="nsew")

# === LEFT SIDE === (User Input)
ttk.Label(left_frame, text="Text:").grid(column=0, row=0, sticky="w", pady=5)
text_entry = ttk.Entry(left_frame, width=50)
text_entry.grid(column=1, row=0, pady=5)

ttk.Label(left_frame, text="Shift:").grid(column=0, row=1, sticky="w", pady=5)
shift_entry = ttk.Entry(left_frame, width=10)
shift_entry.grid(column=1, row=1, pady=5)

ttk.Label(left_frame, text="Keyword:").grid(column=0, row=2, sticky="w", pady=5)
keyword_entry = ttk.Entry(left_frame, width=20)
keyword_entry.grid(column=1, row=2, pady=5)

ttk.Label(left_frame, text="Vigenere Key:").grid(column=0, row=3, sticky="w", pady=5)
vigenere_key_entry = ttk.Entry(left_frame, width=20)
vigenere_key_entry.grid(column=1, row=3, pady=5)

# Apply Button
ttk.Button(left_frame, text="Apply All", command=apply_all_ciphers).grid(column=0, row=4, columnspan=2, pady=10)

# === OUTPUT FIELDS ===
caesar_output_var = tk.StringVar()
rot13_output_var = tk.StringVar()
random_output_var = tk.StringVar()
keyword_output_var = tk.StringVar()
atbash_output_var = tk.StringVar()
atbash_caesar_output_var = tk.StringVar()
vigenere_output_var = tk.StringVar()

output_fields = [
    ("Caesar Cipher:", caesar_output_var),
    ("ROT13:", rot13_output_var),
    ("Random Shift Cipher:", random_output_var),
    ("Keyword Cipher:", keyword_output_var),
    ("Atbash Cipher:", atbash_output_var),
    ("Atbash + Caesar:", atbash_caesar_output_var),
    ("Vigenere Cipher:", vigenere_output_var),
]

# Create labels and read-only entry fields
for i, (label, var) in enumerate(output_fields, start=5):
    ttk.Label(left_frame, text=label).grid(column=0, row=i, sticky="w", pady=3)
    output_entry = ttk.Entry(left_frame, textvariable=var, state="readonly", width=50)
    output_entry.grid(column=1, row=i, pady=3)

# === RIGHT SIDE === (Cipher Mapping Table)
cipher_table = ttk.Treeview(right_frame, columns=("Letter", "Caesar", "ROT13", "Random", "Keyword", "Atbash", "Atbash+Caesar", "Vigenere"), show="headings", height=26)

# Define column headings
for col in ("Letter", "Caesar", "ROT13", "Random", "Keyword", "Atbash", "Atbash+Caesar", "Vigenere"):
    cipher_table.heading(col, text=col)
    cipher_table.column(col, width=100, anchor="center")

# Place the table in a scrollable frame
table_scroll = ttk.Scrollbar(right_frame, orient="vertical", command=cipher_table.yview)
cipher_table.configure(yscrollcommand=table_scroll.set)

cipher_table.grid(column=0, row=0, sticky="nsew")
table_scroll.grid(column=1, row=0, sticky="ns")

# Run the application
root.mainloop()



```

***
outputs:

![image](.attachments/42817bdcb7451da6a40654c9c27190cdf5adbbd1.png) 
![image](.attachments/f386c2ff71fd17dc6fd0bcc7b2ef7d07d7e89797.png) 

***
### everything working fine (100% done)
