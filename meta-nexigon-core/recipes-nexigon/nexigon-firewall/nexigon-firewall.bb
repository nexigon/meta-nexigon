SUMMARY = "Firewall of Nexigon Agent from early boot"
DESCRIPTION = "Applies the firewall that Nexigon Agent manages before the network \
is configured, or a firewall without rules if the agent fails to."
LICENSE = "Apache-2.0 & MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/Apache-2.0;md5=89aea4e17d99a7cacdbeed46a0096b10 \
                    file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = "file://nexigon-firewall.service \
           file://nexigon-firewall-restore \
           file://nexigon-firewall-fallback.nft"
S = "${UNPACKDIR}"

RDEPENDS:${PN} = "nexigon-agent nftables"

inherit systemd

SYSTEMD_SERVICE:${PN} = "nexigon-firewall.service"

do_install() {
    install -d ${D}${systemd_system_unitdir}
    install -m 0644 ${UNPACKDIR}/nexigon-firewall.service ${D}${systemd_system_unitdir}/nexigon-firewall.service
    sed -i "s|/usr/libexec|${libexecdir}|g" ${D}${systemd_system_unitdir}/nexigon-firewall.service
    install -d ${D}${libexecdir}/nexigon
    install -m 0755 ${UNPACKDIR}/nexigon-firewall-restore ${D}${libexecdir}/nexigon/nexigon-firewall-restore
    sed -i -e "s|/usr/bin/nexigon-agent|${bindir}/nexigon-agent|g" \
        -e "s|/usr/share/nexigon|${datadir}/nexigon|g" \
        ${D}${libexecdir}/nexigon/nexigon-firewall-restore
    install -d ${D}${datadir}/nexigon
    install -m 0644 ${UNPACKDIR}/nexigon-firewall-fallback.nft ${D}${datadir}/nexigon/nexigon-firewall-fallback.nft
}

FILES:${PN} += "${datadir}/nexigon"
