DESCRIPTION = "Contrauine image"
LICENSE = "MIT"

inherit core-image
inherit sdcard_image-rpi

IMAGE_BASENAME = "core-image-contrauine"

IMAGE_INSTALL += " \
    linux-raspberrypi \
    raspberrypi-firmware \
    packagegroup-core-boot \
    packagegroup-core-full-cmdline \
    packagegroup-core-buildessential \
    wpa-supplicant \
    dhcpcd \
    inetutils \
    net-tools \
    coreutils \
    util-linux \
    bash \
    screen \
    tmux \
    xterm \
    nano \
    vim \
    git \
    python3 \
    python3-pip \
    curl \
    openssh \
    which \
    man-db \
    inetutils-ping \
    sysfsutils \
    kmod \
    procps \
    linux-firmware \
    ntp \
    gcc \
    autoconf \
    strace \
"

python do_display_banner() {
    bb.plain("***********************************************");
    bb.plain("*                                             *");
    bb.plain("*  Contrauine Image                           *");
    bb.plain("*                                             *");
    bb.plain("***********************************************");
}

addtask display_banner before do_build

IMAGE_FSTYPES += "wic.bz2"

WKS_FILE = "sdimage-raspberrypi.wks"