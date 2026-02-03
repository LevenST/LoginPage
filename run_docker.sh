#!/bin/bash
NAMESPACE="${1:-codebase_b1559_app}"
shift 2>/dev/null || true

DETACH=""
RM_FLAG="--rm"

for arg in "$@"; do
    case "$arg" in
        -d|--detach) DETACH="-d" ;;
        -k|--keep) RM_FLAG="" ;;
    esac
done

# Enable X11 forwarding for GUI applications
docker run $DETACH -it $RM_FLAG \
    -e DISPLAY=$DISPLAY \
    -v /tmp/.X11-unix:/tmp/.X11-unix:rw \
    "$NAMESPACE"