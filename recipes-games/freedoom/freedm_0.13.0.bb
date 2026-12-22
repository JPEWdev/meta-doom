SUMMARY = "Free content first person shooter game (Multiplayer levels)"
HOMEPAGE = "https://freedoom.github.io/"
LICENSE = "BSD-3-Clause"
LIC_FILES_CHKSUM = "file://COPYING.txt;md5=8fc7d0c4df94d13fa3802cf4bc9da382"

INHIBIT_DEFAULT_DEPS = True

SRC_URI = "https://github.com/freedoom/freedoom/releases/download/v${PV}/${BPN}-${PV}.zip"
SRC_URI[sha256sum] = "b420f13508ef745d7b38e83d15e55e0fc0b09d9a503c96741cddd9773d43f7c9"

WADS = "freedm.wad"

inherit zdoom-wad

PACKAGES = "${PN}"
