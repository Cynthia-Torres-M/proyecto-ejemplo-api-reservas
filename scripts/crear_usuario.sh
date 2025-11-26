#!/bin/bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Cynthia",
    "email": "cynthia@example.com"
  }'
echo