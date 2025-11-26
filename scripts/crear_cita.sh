#!/bin/bash
curl -X POST http://localhost:8080/api/appointments \
  -H "Content-Type: application/json" \
  -d '{
    "date": "2025-11-30",
    "time": "10:00",
    "user": { "id": 1 },
    "professional": { "id": 1 }
  }'
echo
