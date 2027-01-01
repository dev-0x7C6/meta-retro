LICENSE = "LicenseRef-MAME"
LIC_FILES_CHKSUM = "file://README.md;md5=a9c48e15fed578c670fd8e2d8d601b05"

require mame.inc

LIBRETRO_EXTRA_MAKEFLAGS = " LDFLAGSEMULATOR="${TARGET_LDFLAGS}""

LIBRETRO_GIT_REPO = "github.com/libretro/${BPN}.git"
