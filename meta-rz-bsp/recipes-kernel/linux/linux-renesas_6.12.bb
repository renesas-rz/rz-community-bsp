DESCRIPTION = "Linux kernel from the Renesas RZ BSP (rz-6.12-cip15 branch) \
based on linux-6.12.y-cip"

require linux.inc

KERNEL_URL = "git://github.com/renesas-rz/rz_linux-cip.git"
KBRANCH = "rz-6.12-cip15"

# The Renesas defconfig enables CONFIG_WERROR, so backport the upstream fix
# for the warning newer compilers emit rather than disabling it
SRC_URI += "file://0001-arm64-pgtable-Make-__pte_clear-an-inline-function.patch"

SRCREV = "617935be8ed35f2dbc326caee452090054a85959"

LINUX_VERSION = "6.12.63-cip15"
