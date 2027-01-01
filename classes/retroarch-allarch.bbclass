inherit allarch libretro-version retroarch-paths

do_configure[noexec] = True
do_compile[noexec] = True

SRCREV ?= "${AUTOREV}"
