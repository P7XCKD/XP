```python
import tkinter as tk
from tkinter import messagebox
import ciphers  # Ensure this matches the filename `ciphers.py`

selected_cipher = None  # Store the last used cipher type
highlighted_labels = []  # Store references to highlighted table cells

def encrypt_text(cipher_type):
    global selected_cipher
    selected_cipher = cipher_type  # Store cipher type for decryption
    text = entry_text.get().upper()
    keyword = entry_keyword.get()
    shift = entry_shift.get()

    if not text:
        messagebox.showerror("Error", "Please enter text to encrypt")
        return

    if cipher_type in ["Caesar", "Multi-Shift", "Atbash+Caesar", "Random Shift"]:
        if cipher_type == "Random Shift":
            encrypted_text, shift_used = ciphers.random_shift(text)
            entry_shift.delete(0, tk.END)
            entry_shift.insert(0, str(shift_used))
            entry_shift.config(bg="yellow")  # Highlight shift box
        else:
            if not shift.isdigit():
                messagebox.showerror("Error", "Shift value must be a number")
                return
            shift = int(shift)
            encrypted_text, shift_used = cipher_functions[cipher_type](text, shift)
    else:
        shift_used = None
        encrypted_text, _ = cipher_functions[cipher_type](text, None)

    output_text.delete(0, tk.END)
    output_text.insert(0, encrypted_text)
    update_cipher_table(cipher_type, shift_used, text, encrypted_text)



  

def update_cipher_table(cipher_type, shift, input_text="", encrypted_text=""):
    global highlighted_labels
    for widget in table_frame.winfo_children():
        widget.destroy()
    highlighted_labels.clear()

    alphabet = [chr(i) for i in range(65, 91)]  # A-Z
    transformed_alphabet = []

    if cipher_type == "Caesar":
        transformed_alphabet = [ciphers.caesar_cipher(c, shift) for c in alphabet]
    elif cipher_type == "ROT13":
        transformed_alphabet = [ciphers.rot13(c) for c in alphabet]
    elif cipher_type == "Atbash":
        transformed_alphabet = [ciphers.atbash_cipher(c) for c in alphabet]
    elif cipher_type == "Atbash+Caesar":
        transformed_alphabet = [ciphers.atbash_caesar(c, shift) for c in alphabet]
    elif cipher_type == "Random Shift" and shift is not None:
        transformed_alphabet = [ciphers.caesar_cipher(c, shift) for c in alphabet]

    letter_map = dict(zip(alphabet, transformed_alphabet))

    for row, (letter, transformed) in enumerate(zip(alphabet, transformed_alphabet)):
        letter_label = tk.Label(table_frame, text=letter, width=4, borderwidth=1, relief="solid", bg="lightgray")
        letter_label.grid(row=row, column=0, padx=5, pady=2)

        transformed_label = tk.Label(table_frame, text=transformed, width=4, borderwidth=1, relief="solid", bg="white")
        transformed_label.grid(row=row, column=1, padx=5, pady=2)

        if letter in input_text and letter_map.get(letter, '') in encrypted_text:
            transformed_label.config(bg="yellow")
            highlighted_labels.append(transformed_label)

# Cipher function mapping
cipher_functions = {
    "Caesar": lambda t, s: (ciphers.caesar_cipher(t, s), s),
    "ROT13": lambda t, _: (ciphers.rot13(t), 13),
    "Keyword": lambda t, _: (ciphers.keyword_cipher(t, entry_keyword.get()), None),
    "Multi-Shift": lambda t, s: (ciphers.multi_level_cipher(t, [s, s+1]), s),
    "Atbash": lambda t, _: (ciphers.atbash_cipher(t), None),
    "Atbash+Caesar": lambda t, s: (ciphers.atbash_caesar(t, s), s),
    "Polygraphic": lambda t, _: (ciphers.polygraphic_cipher(t, entry_keyword.get()), None),
    "Monographic": lambda t, _: (ciphers.monographic_cipher(t, entry_keyword.get()), None),
    "Fibonacci": lambda t, _: (ciphers.fibonacci_shift(t), None),
    "Vigenère": lambda t, _: (ciphers.vigenere_cipher(t, entry_keyword.get()), None)
}

# Create main window
root = tk.Tk()
root.title("Cipher Encryptor")
root.state("zoomed")

# Main Layout Frames
frame_left = tk.Frame(root)
frame_left.pack(side="left", padx=20, pady=20, anchor="nw")

frame_right = tk.Frame(root)
frame_right.pack(side="right", padx=20, pady=20, anchor="ne")

# Cipher Buttons
tk.Label(frame_left, text="Select Cipher:").pack()
cipher_list = [
    "Caesar", "ROT13", "Random Shift", "Keyword", "Multi-Shift",
    "Atbash", "Atbash+Caesar", "Polygraphic", "Monographic",
    "Fibonacci", "Vigenère"
]

cipher_frame = tk.Frame(frame_left)
cipher_frame.pack(pady=10)

for i, cipher in enumerate(cipher_list):
    tk.Button(cipher_frame, text=cipher, width=15, command=lambda c=cipher: encrypt_text(c)).grid(row=i // 3, column=i % 3, padx=5, pady=5)

# Input Fields
tk.Label(frame_left, text="Enter Text:").pack(anchor="w")
entry_text = tk.Entry(frame_left, width=40)
entry_text.pack(anchor="w")

tk.Label(frame_left, text="Enter Shift (if applicable):").pack(anchor="w")
entry_shift = tk.Entry(frame_left, width=10)
entry_shift.pack(anchor="w")

tk.Label(frame_left, text="Enter Keyword (if applicable):").pack(anchor="w")
entry_keyword = tk.Entry(frame_left, width=20)
entry_keyword.pack(anchor="w")

# Output Field
output_frame = tk.Frame(frame_right)
output_frame.pack(anchor="e")

tk.Label(output_frame, text="Encrypted Text:").grid(row=0, column=0, sticky="e")
output_text = tk.Entry(output_frame, width=40, fg="blue")
output_text.grid(row=0, column=1, padx=5)


# Cipher Table
table_frame = tk.Frame(frame_right)
table_frame.pack(anchor="e", pady=10)

root.mainloop()


```