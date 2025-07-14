# ✅ Planned FastAPI Features for Implementation (Later Phase)

## 1. Multi-file Upload Support
- Accept multiple files in a single request.
- Use FastAPI's built-in `List[UploadFile]` support.
- Save files to a designated upload directory on the backend.

## 2. Upload Progress Bar (Frontend)
- Show real-time progress like Google Drive.
- Use `XMLHttpRequest` or `fetch` API with `onprogress` event.
- Visual progress for:
  - Each file
  - Overall batch upload

## 3. Large File Stability
- Ensure site doesn’t freeze during large file uploads.
- Leverage FastAPI’s `async` and `await` (non-blocking).
- Stream large files in chunks to reduce memory pressure.

## 4. Responsive Frontend Behavior
- Keep UI responsive even during big uploads.
- Display:
  - Upload in progress
  - Completion status
  - Error messages (e.g., timeout, failure)
- Allow simultaneous uploads if needed.

## 5. Future Optional Enhancements
- Auto-cancel or retry failed uploads.
- Upload queue system for bulk files.
- Server-side:
  - File size limits
  - Type filtering
  - Upload timeouts