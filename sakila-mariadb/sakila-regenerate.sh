#/bin/bash

docker compose -f mariadb-for-codegen.yml up -d

mvn -Pcodegen clean install

docker compose -f mariadb-for-codegen.yml down
