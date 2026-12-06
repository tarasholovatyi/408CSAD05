#!/usr/bin/env sh
set -eu

mvn -B -ntp clean package
java -jar target/hello.jar
