FILESEXTRAPATHS:prepend := "${THISDIR}/${PN}:"

SRC_URI += "\
    file://0001-add-initial-litex-vexriscv-platform.patch \
    file://0002-litex-vexriscv-increate-HART_COUNT-to-8-minor-cleanu.patch \
    file://0003-platform-litex-vexriscv-adapt-platform-definition-to.patch \
    file://0004-Integrate-patches-from-https-github.com-litex-hub-li.patch \
"
