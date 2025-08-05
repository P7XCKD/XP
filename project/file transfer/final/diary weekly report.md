### ✅ Week-01 (06-07-25 to 12-07-25)

**Expected Task to be completed:**  
Initial planning, documentation, and setup of resources.

**Details of discussion with the Guide:**

1. Finalized project scope and core features for LAN-based file transfer.  
2. Outlined overall roadmap and milestone breakdown.  
3. Reviewed the synopsis draft and suggested minor revisions.  
4. Selected Flask as the initial backend for core setup.  
5. Finalized UI theme direction and icon ideas.  
6. Listed required libraries, tools, and dependencies.  
7. Planned installation environment for Termux + Python setup.  
8. Approved initial setup timeline and Phase 1 deliverables.

**Signature:**  
_(Leave blank)_

---

### ✅ Week-02 (13-07-25 to 19-07-25)

**Expected Task to be completed:**  
Develop core Flask app with basic working upload/download features.

**Details of discussion with the Guide:**

1. Demonstrated working prototype of basic Flask backend.  
2. Implemented basic web interface for file uploads.  
3. Integrated file download functionality with testing.  
4. Walked through upload/download logic and tested routes.  
5. Discussed improvements to request/response structure.  
6. Explored adding multiple file upload support.  
7. Started planning history management & download-all feature.  
8. Received feedback on code modularity and folder structure.

**Signature:**  
_(Leave blank)_

---

### ✅ Week-03 (20-07-25 to 26-07-25)

**Expected Task to be completed:**  
Backend optimizations, history clear/download-all, and Termux integration.

**Details of discussion with the Guide:**

1. Integrated clear history and download-all features.  
2. Reviewed performance of existing Flask backend.  
3. Added simple backend logging and error handling.  
4. Set up project on Termux with Flask + Python.  
5. Discussed challenges with mobile-based backend use.  
6. Started testing upload/download on Android via Termux.  
7. Realized Flask limitations for future scaling and stability.  
8. Planned switch to better backend like FastAPI next week.

**Signature:**  
_(Leave blank)_

---

### ✅ Week-04 (27-07-25 to 03-08-25)

**Expected Task to be completed:**  
Switch backend to FastAPI, automate testing, and finalize core structure.

**Details of discussion with the Guide:**

1. Discontinued Flask build due to technical limitations.  
2. Migrated backend logic from Flask to FastAPI.  
3. Refactored upload/download endpoints in FastAPI.  
4. Optimized FastAPI code for performance and error handling.  
5. Ran scenario-based testing for file transfers.  
6. Discussed automation options for performance testing.  
7. Created scripts for testing via Android interface.  
8. Final review of Phase 1: Core Setup & testing status.

**Signature:**  
_(Leave blank)_

***
### ✅ Week-05 (04-08-25 to 10-08-25)

**Expected Task to be completed:**  
Begin dual mode setup, performance optimization, and start encryption design.

**Details of discussion with the Guide:**

1. Discussed plan for HTTP and HTTPS dual mode setup.  
2. Successfully implemented initial dual mode switching logic.  
3. Identified potential issues in ChaCha20 HTTPS encryption.  
4. Began integration planning for AES-256-CBC fallback.  
5. Reviewed performance tuning goals and initial benchmarks.  
6. Planned profiling methods for backend optimizations.  
7. Discussed phase structure and parallel task delegation.  
8. Approved task breakdown for Week 6 encryption and GUI work.

**Signature:**  
_(Leave blank)_

---

### ✅ Week-06 (11-08-25 to 17-08-25)

**Expected Task to be completed:**  
Implement AES-256 encryption, toast notifications, and GUI fixes.

**Details of discussion with the Guide:**

1. Completed AES-256-CBC encryption flow for secure transfer.  
2. Demonstrated working notification system using toasts.  
3. Fixed early issues in GUI rendering for mobile browsers.  
4. Reviewed updated UI with minimal design changes.  
5. Discussed GUI feedback from prior testing sessions.  
6. Reviewed encryption fallback mechanism switching.  
7. Logged and documented notification-related testing.  
8. Finalized items for next week: resume upload & chunking.

**Signature:**  
_(Leave blank)_

---

### ✅ Week-07 (18-08-25 to 24-08-25)

**Expected Task to be completed:**  
Implement upload chunking and resume support + backend time optimizations.

**Details of discussion with the Guide:**

1. Implemented chunked upload architecture with chunk merging.  
2. Added preliminary support for paused/resume upload flow.  
3. Fixed small errors in chunk reassembly logic.  
4. Applied caching strategies to reduce processing time.  
5. Identified bottlenecks during parallel uploads.  
6. Optimized backend loop performance with profiling tools.  
7. Suggested retries on failed chunk uploads.  
8. Planned next task: testing + complete error handling.

**Signature:**  
_(Leave blank)_

---

### ✅ Week-08 (25-08-25 to 31-08-25)

**Expected Task to be completed:**  
Enhance error handling, security checks, and begin full scenario testing.

**Details of discussion with the Guide:**

1. Added error-handling for incomplete/failed transfers.  
2. Implemented status reporting for every transfer stage.  
3. Added request validation for all upload/download endpoints.  
4. Conducted detailed scenario-based testing and logging.  
5. Discussed security patches and input sanitization.  
6. Reviewed logging for audit and security traceability.  
7. Resolved minor bugs in resume and chunk systems.  
8. Prepared list of remaining GUI and bug fixes for Week 9.

**Signature:**  
_(Leave blank)_

---

### ✅ Week-09 (01-09-25 to 07-09-25)

**Expected Task to be completed:**  
Wrap up major GUI + bug fixes, logs, and finalize QR + reporting.

**Details of discussion with the Guide:**

1. Completed QR generation and integration in GUI.  
2. Refactored major sections of the frontend interface.  
3. Fixed major bugs from scenario testing reports.  
4. Finalized implementation of logs system (basic + error logs).  
5. Reviewed consistency of toast/QR/log components across flows.  
6. Validated system across multiple devices and platforms.  
7. Discussed deployment preparation and documentation.  
8. Signed off Phase 2 milestone with stable version ready.

**Signature:**  
_(Leave blank)_