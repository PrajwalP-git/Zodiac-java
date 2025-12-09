package org.example;
import java.util.*;

public class Main {

    private static final Random RANDOM = new Random();

    // Base zodiac → main element
    private static final Map<String, String> ZODIAC_ELEMENT = Map.ofEntries(
            Map.entry("aries", "Fire"),
            Map.entry("leo", "Fire"),
            Map.entry("sagittarius", "Fire"),
            Map.entry("taurus", "Earth"),
            Map.entry("virgo", "Earth"),
            Map.entry("capricorn", "Earth"),
            Map.entry("gemini", "Air"),
            Map.entry("libra", "Air"),
            Map.entry("aquarius", "Air"),
            Map.entry("cancer", "Water"),
            Map.entry("scorpio", "Water"),
            Map.entry("pisces", "Water")
    );

    // Additional possible elements for fusion
    private static final List<String> EXTRA_ELEMENTS = Arrays.asList(
            "Fire", "Water", "Earth", "Air", "Lightning", "Shadow", "Light", "Cosmic"
    );

    private static final List<String> ENERGY_WORDS = Arrays.asList(
            "Quantum", "Arcane", "Celestial", "Shadow", "Plasma", "Solar", "Lunar",
            "Stellar", "Cosmic", "Temporal", "Mystic", "Electric", "Spectral"
    );

    private static final List<String> POWER_TYPES = Arrays.asList(
            "Blast", "Rift", "Shift", "Burst", "Shield", "Wave", "Strike",
            "Aura", "Shock", "Manipulation", "Pulse", "Beam"
    );

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your Zodiac sign:");
        String zodiac = scanner.nextLine().trim().toLowerCase();

        if (!ZODIAC_ELEMENT.containsKey(zodiac)) {
            System.out.println("Invalid zodiac sign.");
            return;
        }

        // Core element from zodiac
        String mainElement = ZODIAC_ELEMENT.get(zodiac);

        // Random extra element (not same as main)
        String extraElement;
        do {
            extraElement = EXTRA_ELEMENTS.get(RANDOM.nextInt(EXTRA_ELEMENTS.size()));
        } while (extraElement.equals(mainElement));

        // Fuse them
        String fusedElement = mainElement + "-" + extraElement;

        // Generate final superpower
        String power = generatePower(fusedElement);

        System.out.println("\n✨ ELEMENTAL FUSION SUPERPOWER ✨");
        System.out.println("Zodiac: " + capitalize(zodiac));
        System.out.println("Base Element: " + mainElement);
        System.out.println("Fused Element: " + fusedElement);
        System.out.println("Superpower: " + power);

        // Legendary 1-in-40
        if (RANDOM.nextInt(40) == 0) {
            System.out.println("\n🔥 LEGENDARY EVOLUTION: Omni-Celestial Ascension 🔥");
        }
    }

    private static String generatePower(String fusedElement) {
        String energy = ENERGY_WORDS.get(RANDOM.nextInt(ENERGY_WORDS.size()));
        String type   = POWER_TYPES.get(RANDOM.nextInt(POWER_TYPES.size()));
        return fusedElement + " " + energy + " " + type;
    }

    private static String capitalize(String s) {
        return s.substring(0, 1).toUpperCase() + s.substring(1);
    }
}
