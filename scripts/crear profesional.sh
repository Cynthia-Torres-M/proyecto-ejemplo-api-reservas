#!/bin/bash
curl -X POST http://localhost:8080/api/professionals \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Dr. Marcos",
    "specialty": "Dentista"
  }'
echo