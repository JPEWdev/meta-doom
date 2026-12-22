SUMMARY = "Free content first person shooter game"
HOMEPAGE = "https://freedoom.github.io/"
LICENSE = "BSD-3-Clause"
LIC_FILES_CHKSUM = "file://COPYING.txt;md5=8fc7d0c4df94d13fa3802cf4bc9da382"

INHIBIT_DEFAULT_DEPS = True

SRC_URI = "https://github.com/freedoom/freedoom/releases/download/v${PV}/${BPN}-${PV}.zip"
SRC_URI[sha256sum] = "3f9b264f3e3ce503b4fb7f6bdcb1f419d93c7b546f4df3e874dd878db9688f59"

WADS = "freedoom1.wad freedoom2.wad"

inherit zdoom-wad

PACKAGES = "${PN}-1 ${PN}-2"

FILES:${PN}-1 = "${WAD_DIR}/freedoom1.wad"
FILES:${PN}-2 = "${WAD_DIR}/freedoom2.wad"

RDEPENDS:${PN}-1 = "zdoom"
RDEPENDS:${PN}-2 = "zdoom"
