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