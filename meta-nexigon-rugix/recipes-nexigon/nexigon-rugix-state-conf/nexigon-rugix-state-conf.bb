SUMMARY = "Rugix state configuration for Nexigon persistent data"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

NEXIGON_NETWORK_ENABLED ??= "0"
NEXIGON_NETWORK_PERSIST ??= "${NEXIGON_NETWORK_ENABLED}"

SRC_URI = "file://nexigon.toml file://networkmanager.toml"
S = "${UNPACKDIR}"

do_install() {
    install -d ${D}${sysconfdir}/rugix/state
    install -m 0644 ${UNPACKDIR}/nexigon.toml ${D}${sysconfdir}/rugix/state/
    case "${NEXIGON_NETWORK_PERSIST}" in
        0) ;;
        1) install -m 0644 ${UNPACKDIR}/networkmanager.toml ${D}${sysconfdir}/rugix/state/ ;;
        *) bbfatal 'NEXIGON_NETWORK_PERSIST must be "0" or "1"' ;;
    esac
}
