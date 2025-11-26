#!/bin/bash
echo "Users:"
curl http://localhost:8080/api/users
echo -e "\n\nProfessionals:"
curl http://localhost:8080/api/professionals
echo -e "\n\nAppointments:"
curl http://localhost:8080/api/appointments
echo