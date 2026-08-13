package br.pucpr.planet;

import static br.pucpr.planet.PlanetType.*;

import br.pucpr.user.Theme;
import java.util.ArrayList;
import java.util.Locale;

public class PlanetasPrinter {
  public void print(ArrayList<Planet> planets, boolean alignRight, Theme theme) {
    // Verifica se a lista de planetas é nula ou vazia
    if (planets == null || planets.isEmpty()) {
      System.out.println("ERRO: Lista de planetas vazia ou nula.");
      return;
    }

    final var borderChar = theme.getBorderChar();
    // Espaçamento

    StringBuilder sb = ListPlanetsFormatted(planets, borderChar);

    for (var line : sb.toString().split("\n")) {
      if (alignRight) {
        System.out.println("                    " + line);
      } else {
        System.out.println(line);
      }
    }
  }

  public StringBuilder ListPlanetsFormatted(ArrayList<Planet> planets, String theme) {

    // IMPRIME as bordas e cabeçalho
    final var BORDER_WIDTH = 103;
    var sb = new StringBuilder();
    sb.repeat(theme, BORDER_WIDTH).append("\n");
    sb.append(String.format("| %-20s | %-15s | %-22s | %-15s | %-15s |%n", "Nome", "Diâmetro", "Dist. sol (km)", "Dist. sol (ua)", "Tipo"));
    sb.repeat(theme, BORDER_WIDTH).append("\n");

    for (var planet : planets) {
      if (planet == null) {
        continue;
      }
      sb.append(
          String.format(
              "| %-20s | %-15s | %-22s | %-15s | %-15s |%n",
              planet.name(),
              formatDiameter(planet.diameterKm()),
              formatDistanceFromSunInKm(planet.sunDistanceKm()),
              formatDistanceFromSunInUa(planet.sunDistanceKm()),
              planet.type().getTypeChar()));

      // Borda inferior
      sb.repeat(theme, BORDER_WIDTH).append("\n");
    }

    return sb;
  }

  public String formatDiameter(double diameterKm) {
    return String.format(Locale.of("pt", "BR"), "%,.1f", diameterKm);
  }

  public String formatDistanceFromSunInKm(double sunDistanceKm) {
    return String.format(Locale.of("pt", "BR"), "%,.1f", sunDistanceKm);
  }

  public String formatDistanceFromSunInUa(double sunDistanceKm) {
    return String.format(Locale.of("pt", "BR"), "%,.1f", (sunDistanceKm / 149597870.7));
  }

  public static void main(String[] args) {
    var planetas = new ArrayList<Planet>();
    planetas.add(new Planet("Mercúrio", 4879, 57_910_000L, ROCK));
    planetas.add(new Planet("Vênus", 12104, 108_200_000L, ROCK));
    planetas.add(new Planet("Terra", 12756, 149_600_000L, ROCK));
    planetas.add(new Planet("Marte", 6792, 227_940_000L, ROCK));
    planetas.add(new Planet("Júpiter", 142984, 778_330_000L, GAS));
    planetas.add(new Planet("Saturno", 120536, 1_429_400_000L, GAS));
    planetas.add(new Planet("Urano", 51118, 2_870_990_000L, ICE));
    planetas.add(new Planet("Netuno", 49528, 4_504_300_000L, ICE));
    planetas.add(new Planet("Plutão", 2376, 5_906_380_000L, DWARF));
    new PlanetasPrinter().print(planetas, true,  Theme.NORMAL);
  }
}
