Mini LMS Frontend - Standalone Angular 19 SPA

Quick start:
1. Extract this folder.
2. In PowerShell (Windows):
   rd -r -fo node_modules
   del package-lock.json
3. npm install
4. npm start
5. Open http://localhost:4200

API base expected: http://localhost:8080/api
If your backend runs on another host/port, edit src/app/services/api.service.ts
