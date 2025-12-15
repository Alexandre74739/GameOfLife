import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class JeuDeLaVie extends JPanel {

    private final int LIGNES = 60;
    private final int COLONNES = 80;
    private final int TAILLE_CELLULE = 10;
    private final int DELAI_MS = 100;
    
    private boolean[][] grille; 

    public JeuDeLaVie() {
        setPreferredSize(new Dimension(COLONNES * TAILLE_CELLULE, LIGNES * TAILLE_CELLULE));
        setBackground(Color.BLACK);
        
        grille = new boolean[LIGNES][COLONNES];
        initialiserGrilleAleatoire();

        Timer timer = new Timer(DELAI_MS, e -> {
            prochaineGeneration();
            repaint();
        });
        timer.start();
    }
    
    private void initialiserGrilleAleatoire() {
        Random rand = new Random();
        for (int i = 0; i < LIGNES; i++) {
            for (int j = 0; j < COLONNES; j++) {
                grille[i][j] = rand.nextDouble() < 0.3; 
            }
        }
    }

    private int compterVoisins(int ligne, int col) {
        int voisinsVivants = 0;
        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                if (i == 0 && j == 0) continue; 
                
                int voisinLigne = ligne + i;
                int voisinCol = col + j;
                
                if (voisinLigne >= 0 && voisinLigne < LIGNES && 
                    voisinCol >= 0 && voisinCol < COLONNES) {
                    if (grille[voisinLigne][voisinCol]) {
                        voisinsVivants++;
                    }
                }
            }
        }
        return voisinsVivants;
    }

    private void prochaineGeneration() {
        boolean[][] nouvelleGrille = new boolean[LIGNES][COLONNES];

        for (int i = 0; i < LIGNES; i++) {
            for (int j = 0; j < COLONNES; j++) {
                int voisins = compterVoisins(i, j);
                boolean estVivante = grille[i][j];

                if (estVivante && (voisins == 2 || voisins == 3)) {
                    nouvelleGrille[i][j] = true;
                } 
                else if (!estVivante && voisins == 3) {
                    nouvelleGrille[i][j] = true;
                } 
                else {
                    nouvelleGrille[i][j] = false;
                }
            }
        }
        grille = nouvelleGrille; 
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.GREEN);
        
        for (int i = 0; i < LIGNES; i++) {
            for (int j = 0; j < COLONNES; j++) {
                if (grille[i][j]) {
                    g.fillRect(j * TAILLE_CELLULE, i * TAILLE_CELLULE, TAILLE_CELLULE, TAILLE_CELLULE);
                }
            }
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Jeu de la Vie Minimaliste");
        JeuDeLaVie jeu = new JeuDeLaVie();
        
        frame.add(jeu);
        frame.setResizable(false);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}