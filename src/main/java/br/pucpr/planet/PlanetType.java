package br.pucpr.planet;

public enum PlanetType {
  ROCK("Rochoso"),
  GAS("Gasoso"),
  ICE("Gelado"),
  DWARF("Anão");

  private final String typeChar;

  PlanetType(String typeChar) {
    this.typeChar = typeChar;
  }

  public String getTypeChar() {
    return typeChar;
  }
}
