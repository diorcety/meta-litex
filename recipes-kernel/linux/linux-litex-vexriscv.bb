require recipes-kernel/linux/linux-mainline-common.inc

LINUX_VERSION ?= "6.9+"
KERNEL_VERSION_SANITY_SKIP="1"
PV = "${LINUX_VERSION}+git${SRCPV}"

BRANCH = "linux-6.9.y"
SRCREV = "${AUTOREV}"
SRCPV = "${@bb.fetch2.get_srcrev(d)}"
SRC_URI = " \
    git://git.kernel.org/pub/scm/linux/kernel/git/stable/linux.git;branch=${BRANCH} \
    file://patch/0001-LiteX-LiteEth-add-polling-support.patch \
    file://patch/0002-LiteSDCard-re-introduce-gpio-based-card-detection.patch \
    file://patch/0003-LiteX-driver-for-LiteSPI.patch \
    file://patch/0004-LiteX-add-defconfig-files-for-linux-on-litex-rocket-.patch \
    file://patch/0005-litex.h-FIXME-restore-variable-length-accessors.patch \
    file://patch/0006-LiteX-driver-for-LiteGPIO-interface.patch \
    file://patch/0007-gpio-litex-Make-the-irqchip-immutable.patch \
    file://patch/0008-LiteX-driver-for-I2CMaster.patch \
    file://patch/0009-LiteX-driver-for-XADC-hwmon.patch \
    file://patch/0010-LiteX-driver-for-PWM.patch \
    file://patch/0011-pwm-litex-Don-t-check-the-return-code-of-pwmchip_rem.patch \
    file://patch/0012-pwm-litex-Migrate-to-pwm_ops.apply.patch \
    file://patch/0013-LiteX-driver-for-SPI-Flash-mtd-device.patch \
    file://patch/0014-LiteX-driver-for-ICAPBitstream-fpga-manager.patch \
    file://patch/0015-fpga-litex-Update-for-Use-standard-dev_release-for-c.patch \
    file://patch/0016-LiteX-support-for-VexRiscV-interrupt-controller.patch \
    file://patch/0017-LiteX-driver-for-LiteVideo.patch \
    file://patch/0018-LiteX-driver-for-MMCM.patch \
    file://patch/0019-LiteX-LiteSATA-block-driver.patch \
    file://patch/0020-pwm-litex-fix_pwm_ops_and_base.patch \
    file://patch/0021-license-fixes.patch \
    file://defconfig \
"

SRC_URI:append:vexriscv-fpu = " file://cfg/fpu.cfg"
SRC_URI:append:vexriscv-rvc = " file://cfg/rvc.cfg"

COMPATIBLE_MACHINE = "(litex-vexriscv)"
