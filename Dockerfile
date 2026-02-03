# Java development environment for GUI application
FROM eclipse-temurin:17-jdk

# Install X11 dependencies for GUI support
RUN apt-get update && apt-get install -y \
    libx11-6 \
    libxext6 \
    libxrender1 \
    libxtst6 \
    libxi6 \
    fonts-dejavu-core \
    && rm -rf /var/lib/apt/lists/*

# Set working directory
WORKDIR /app

# Copy source files
COPY . .

# Default to bash shell for development
CMD ["/bin/bash"]