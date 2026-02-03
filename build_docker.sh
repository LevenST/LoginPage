#!/bin/bash
NAMESPACE="${1:-codebase_b1559_app}"
docker build -t "$NAMESPACE" .