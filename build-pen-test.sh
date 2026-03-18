#!/bin/bash

echo "Budowanie Core Microservice"
mvn initialize
mvn clean package -P pen-test -DskipTests=true
docker build --tag core:latest --file ".\Dockerfile" .
docker save -o ./core.tar core

echo "Koniec budowania"
read