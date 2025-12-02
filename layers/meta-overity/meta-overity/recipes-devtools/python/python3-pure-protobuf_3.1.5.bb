SUMMARY = "Python implementation of Protocol Buffers with dataclass-based schemaʼs"
HOMEPAGE = "https://eigenein.github.io/protobuf/"
LICENSE = "MIT"
LIC_FILES_CHKSUM="file://LICENSE;md5=f51234f41e6ad6a8a62041b523152f5d"

SRC_URI[sha256sum] = "2e33554cbe2e664a099546f6fd1d6130e409df2d7a8c68b6ee9ce56f4c5d6dfc"

PYPI_PACKAGE = "pure_protobuf"
UPSTREAM_CHECK_PYPI_PACKAGE="${PYPI_PACKAGE}"


inherit pypi python_poetry_core

BBCLASSEXTEND = "native nativesdk"

DEPENDS += "python3-poetry-dynamic-versioning-native"

RDEPENDS:${PN} += "python3-typing-extensions"
DEPENDS += "python3-typing-extensions"
