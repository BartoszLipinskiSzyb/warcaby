#!/usr/bin/env bash

mvn install && \
cd client && \
mvn javafx:run
