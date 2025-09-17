FILESEXTRAPATHS:prepend := "${THISDIR}/${PN}:"

SRC_URI += "\
    file://0000-vexriscv-aes.patch \
"

CFLAGS:append:vexriscv-aes = " -DVEXRISCV_AES"
