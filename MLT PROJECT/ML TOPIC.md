# Smart File Type Prediction 

### Problem: 
Just checking a file’s name or extension isn’t safe, because someone can rename a harmful file (like a program .exe) to look like a picture .jpg.

### ML Solution
The model looks inside the file’s raw data (its first bytes), learns the hidden patterns of each file type, and predicts what the file really is. If that doesn’t match the given extension, it’s flagged as suspicious.



---

## Objectives
- Build a lightweight ML model to classify file types.
- Use early byte signatures of files as input features.
- Compare predicted type with extension/MIME.
- Flag mismatches as suspicious for secure transfers.

---

## Dataset
1. **Custom Dataset (Assignment-Ready):**
   - Collect ~200–500 files of common types:
     - `.jpg`, `.png`, `.pdf`, `.mp3`, `.exe`, `.zip`, `.txt`
   - Extract first **512–1024 bytes** from each file.
   - Label each file with its true type.

2. **Optional Public Sources:**

   - Kaggle datasets for binary file classification.

---

## Features
- **Raw byte values (0–255)** as vectors.
- **Byte frequency histograms** (distribution of values).
- **Magic number patterns** as categorical indicators.

---

## Model
- Baseline: **Logistic Regression / Random Forest** (simple, fast).
- Extension: **Small CNN** on byte sequences for better accuracy.

---

## Workflow
 Flow Diagram Explanation
```
User Uploads File
        |
        v
Extract First Bytes (512–1024)
        |
        v
Feature Extraction (byte vector / histogram)
        |
        v
ML Classifier → Predict File Type
        |
        v
Compare Prediction with Extension/MIME
        |
   -------------------------
   |                       |
Match                    Mismatch
   |                       |
Allow Transfer       Flag Suspicious File

````

1. **Data Collection** – Gather sample files and extract byte sequences.
2. **Preprocessing** – Convert bytes to vectors / histograms.
3. **Model Training** – Train classifier to learn file type patterns.
4. **Evaluation** – Measure accuracy and F1-score on test data.
5. **Integration in Lanvan**:
   - When file is uploaded:
     - Run ML prediction.
     - Compare predicted type vs extension/MIME.
     - If mismatch → flag warning in UI.

---
### Step-wise Explanation
1. **User Uploads File** – The process begins when a file is selected for transfer.  
2. **Extract Bytes** – Only the first 512–1024 bytes are read to capture file signatures quickly.  
3. **Feature Extraction** – Convert raw byte sequences into numeric vectors or histograms.  
4. **ML Classifier** – The trained model predicts the actual file type based on learned patterns.  
5. **Comparison** – The predicted type is compared with the provided extension/MIME.  
6. **Decision** –  
   - If **Match** → Transfer proceeds safely.  
   - If **Mismatch** → File is flagged as suspicious for security review.

