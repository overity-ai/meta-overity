SUMMARY = "Small overity image"

IMAGE_INSTALL = "packagegroup-core-boot ${CORE_IMAGE_EXTRA_INSTALL}"
IMAGE_INSTALL:append = " lmsensors"

IMAGE_LINGUAS = " "

LICENSE = "MIT"

inherit core-image

IMAGE_ROOTFS_SIZE  = "8192"


IMAGE_FEATURES += "package-management"
IMAGE_FEATURES += "ssh-server-openssh allow-root-login"

###

IMAGE_INSTALL += "onnxruntime onnxruntime-python-label-image-example"
IMAGE_INSTALL += "python3-pyzmq"
IMAGE_INSTALL += "python3-typing-extensions"
IMAGE_INSTALL += "python3-pure-protobuf"
IMAGE_INSTALL += "python3-pandas"
