#!/usr/bin/env bash

mvn install && \
cd server && \
mvn exec:java
