#!/usr/bin/env bash

mvn install && \
cd client && \
mvn exec:java
