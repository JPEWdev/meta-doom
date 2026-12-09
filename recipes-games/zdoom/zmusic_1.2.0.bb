SUMMARY = "GZDoom Music Library"
HOMEPAGE = "https://github.com/ZDoom/ZMusic"
SECTION = "games"
LICENSE = "GPL-3.0-only"
LIC_FILES_CHKSUM = "file://licenses/gplv3.txt;md5=1ebbd3e34237af26da5dc08a4e440464"

DEPENDS = "\
    alsa-lib \
    glib-2.0 \
    zlib \
"

SRC_URI = "git://github.com/ZDoom/ZMusic.git;protocol=https;branch=${BRANCH}"
SRCREV = "ac3e232b001129c740b7b65196ae0e1b13b82513"
BRANCH = "master"

STAGING_NATIVE_BUILDDIR = "${TMPDIR}/work-shared/native/${BPN}"

B:class-native = "${STAGING_NATIVE_BUILDDIR}"


inherit cmake pkgconfig

EXTRA_OECMAKE:append:class-target = " -DIMPORT_EXECUTABLES=${STAGING_NATIVE_BUILDDIR}/ImportExecutables.cmake"

CONFIGURE_DEPS = "${BPN}-native:do_compile"
CONFIGURE_DEPS:class-native = ""
do_configure[depends] = "${CONFIGURE_DEPS}"

BBCLASSEXTEND += "native"
