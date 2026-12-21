function validerNom(nom) {
    return typeof nom === "string" && nom.trim().length >= 2;
}
if (typeof module !== "undefined" && module.exports) {
    module.exports = { validerNom };
}
