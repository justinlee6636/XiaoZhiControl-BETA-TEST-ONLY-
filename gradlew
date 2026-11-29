#!/bin/sh
# Minimal Gradle launcher. GitHub Actions downloads Gradle through this wrapper.
exec gradle "$@"
