curl -X POST http://localhost:8080/api/admin/system/settings \
  -H "Authorization: Bearer <ADMIN_ACCESS_TOKEN>" \
  -H "Content-Type: application/json" \
  -d '{"maintenanceMode": false, "maxSessionsPerUser": 5}'

  curl -X POST http://localhost:8080/api/admin/system/settings \
  -H "Authorization: Bearer <DEV_ACCESS_TOKEN>" \
  -H "Content-Type: application/json" \
  -d '{"maintenanceMode": false}'