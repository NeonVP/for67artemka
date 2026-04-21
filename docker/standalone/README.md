# Standalone binary

You have to create a multi-platform image from the [main.c](./main.c) file

The image must support these platforms:
* x86_64
* arm64
* PowerPC 64-bit little-endian

Each platform image size must be less than 0.5 MB.

Upload your image to the GitLab Container Registry.
The image name is expected to be `registry.gitlab.com/atpd/progtech/2026-spring/YOUR_REPO:latest`


---
* How to build a standalone binary for C/C++ code?
* How can multi-platform images be built?
* How can an image be uploaded to a registry?
