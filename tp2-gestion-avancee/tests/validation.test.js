const test = require("node:test");
const assert = require("node:assert/strict");
const { validerNom } = require("../validation.js");

test("accepte un nom valide", () => {
    assert.equal(validerNom("Sara"), true);
});
test("refuse une chaine vide", () => {
    assert.equal(validerNom(""), false);
});
test("refuse un nom avec un seul caractere", () => {
    assert.equal(validerNom("A"), false);
});
test("refuse les espaces seuls", () => {
    assert.equal(validerNom("   "), false);
});
test("accepte un nom entoure d'espaces", () => {
    assert.equal(validerNom(" Sara "), true);
});
test("refuse une valeur qui n'est pas une chaine", () => {
    assert.equal(validerNom(null), false);
});
