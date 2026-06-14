#!/bin/bash
# Maven wrapper for personal projects - uses Maven Central instead of SAP repositories
mvn --settings ~/.m2/settings-personal.xml "$@"
