import java.util.Random;
import java.util.Scanner;


/** Ce projet est un jeu simple du pierre-feuille-ciseau 
 * On jour à deux joueur entre l'ordinateur et l'utilisateur
 * le puit est interdit 
 */


/**
 * ╔══════════════════════════════════════╗
 *   PIERRE - FEUILLE - CISEAUX
 *   Joueur vs Ordinateur (IA aléatoire)
 * ╚══════════════════════════════════════╝
 */
public class PierreFeuilleCiseaux {

    // ─── Constantes des signes ───────────────────────────────────────────────
    static final int PIERRE   = 1;
    static final int FEUILLE  = 2;
    static final int CISEAUX  = 3;

    // ─── Utilitaires ────────────────────────────────────────────────────────

    /** Convertit un entier en nom de signe */
    static String nomSigne(int signe) {
        switch (signe) {
            case PIERRE:  return "🪨  Pierre";
            case FEUILLE: return "📄 Feuille";
            case CISEAUX: return "✂️  Ciseaux";
            default:      return "Inconnu";
        }
    }

    /** L'IA : génère un choix aléatoire entre 1 et 3 */
    static int choixOrdinateur(Random rand) {
        return rand.nextInt(3) + 1; // nextInt(3) → 0, 1 ou 2  →  +1 → 1, 2 ou 3
    }

    /**
     * Détermine le résultat du manche.
     * @return  1 = joueur gagne  |  0 = égalité  |  -1 = ordinateur gagne
     */
    static int determinerResultat(int joueur, int ordi) {
        if (joueur == ordi) {
            return 0; // Égalité
        }

        // Cas où le joueur gagne :
        //   Pierre  (1) bat Ciseaux (3)
        //   Feuille (2) bat Pierre  (1)
        //   Ciseaux (3) bat Feuille (2)
        if ((joueur == PIERRE  && ordi == CISEAUX) ||
            (joueur == FEUILLE && ordi == PIERRE)  ||
            (joueur == CISEAUX && ordi == FEUILLE)) {
            return 1;
        }

        return -1; // Sinon l'ordinateur gagne
    }

    /** Affiche une ligne de séparation */
    static void ligne() {
        System.out.println("──────────────────────────────────────");
    }

    // ─── Programme principal ─────────────────────────────────────────────────
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random  rand    = new Random();

        int scoreJoueur = 0;
        int scoreOrdi   = 0;
        int manches     = 0;
        boolean continuer = true;

        // ── Titre du jeu ──────────────────────────────────────────────────
        System.out.println();
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║   🎮  PIERRE - FEUILLE - CISEAUX     ║");
        System.out.println("║         Joueur  vs  Ordinateur       ║");
        System.out.println("╚══════════════════════════════════════╝");
        System.out.println();

        // ── Boucle principale ─────────────────────────────────────────────
        while (continuer) {
            ligne();
            System.out.printf("  Score → Vous : %d  |  Ordi : %d  |  Manches : %d%n",
                              scoreJoueur, scoreOrdi, manches);
            ligne();
            System.out.println("  Choisissez votre signe :");
            System.out.println("    1 → 🪨  Pierre");
            System.out.println("    2 → 📄 Feuille");
            System.out.println("    3 → ✂️  Ciseaux");
            System.out.println("    0 → 🚪 Quitter");
            System.out.print("  Votre choix : ");

            // ── Lecture et validation de la saisie ────────────────────────
            int choixJoueur = -1;
            if (scanner.hasNextInt()) {
                choixJoueur = scanner.nextInt();
            } else {
                scanner.next(); // Vider la saisie invalide
                System.out.println("  ⚠️  Entrée invalide. Tapez 1, 2, 3 ou 0.");
                continue;
            }

            if (choixJoueur == 0) {
                continuer = false;
                continue;
            }

            if (choixJoueur < 1 || choixJoueur > 3) {
                System.out.println("  ⚠️  Choix invalide. Tapez 1, 2, 3 ou 0.");
                continue;
            }

            // ── Tour de jeu ───────────────────────────────────────────────
            int choixOrdi = choixOrdinateur(rand);
            manches++;

            System.out.println();
            System.out.println("  Vous     : " + nomSigne(choixJoueur));
            System.out.println("  Ordi     : " + nomSigne(choixOrdi));
            System.out.println();

            // ── Déterminer et afficher le résultat ────────────────────────
            int resultat = determinerResultat(choixJoueur, choixOrdi);

            if (resultat == 1) {
                scoreJoueur++;
                System.out.println("  ✅  Vous gagnez cette manche !");
            } else if (resultat == -1) {
                scoreOrdi++;
                System.out.println("  ❌  L'ordinateur gagne cette manche !");
            } else {
                System.out.println("  🤝  Égalité !");
            }
        }

        // ── Bilan final ───────────────────────────────────────────────────
        System.out.println();
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║           🏆  RÉSULTAT FINAL         ║");
        System.out.println("╚══════════════════════════════════════╝");
        System.out.printf("  Manches jouées : %d%n", manches);
        System.out.printf("  Vos victoires  : %d%n", scoreJoueur);
        System.out.printf("  Victoires ordi : %d%n", scoreOrdi);
        System.out.printf("  Égalités        : %d%n", manches - scoreJoueur - scoreOrdi);
        System.out.println();

        if (scoreJoueur > scoreOrdi) {
            System.out.println("  🥇  Félicitations, vous avez GAGNÉ la partie !");
        } else if (scoreOrdi > scoreJoueur) {
            System.out.println("  🤖  L'ordinateur remporte la partie. Bonne chance la prochaine fois !");
        } else {
            System.out.println("  🤝  Partie nulle ! Vous êtes à égalité avec l'IA.");
        }

        System.out.println();
        System.out.println("  Merci d'avoir joué ! À bientôt 👋");
        System.out.println();

        scanner.close();
    }
}
