import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;

public class SimulatoreTester2 {
    public static void main(String[] args) {
        
        double[][] datasetX = {
            {0.1, 0.9, 0.8, 1.0, 0.0, 1.0}, {0.2, 0.8, 0.9, 1.0, 0.0, 0.8},
            {0.1, 0.7, 0.7, 1.0, 0.0, 0.5}, {0.2, 0.9, 0.5, 1.0, 0.0, 0.9},
            {0.15, 0.85, 0.8, 1.0, 0.0, 0.7}, {0.1, 1.0, 1.0, 1.0, 0.0, 1.0},
            {0.9, 0.2, 0.2, 1.0, 0.0, 1.0}, {1.0, 0.1, 0.3, 1.0, 0.0, 0.8},
            {0.8, 0.3, 0.2, 1.0, 0.0, 0.6}, {1.0, 0.2, 0.1, 1.0, 0.0, 0.9},
            {0.95, 0.15, 0.25, 1.0, 0.0, 0.7}, {0.85, 0.1, 0.1, 1.0, 0.0, 0.5},
            {0.5, 0.5, 0.5, 1.0, 0.0, 0.8}, {0.6, 0.4, 0.6, 1.0, 0.0, 0.7},
            {0.4, 0.6, 0.4, 1.0, 0.0, 0.9}, {0.5, 0.7, 0.5, 1.0, 0.0, 0.5},
            {0.7, 0.6, 0.8, 1.0, 0.0, 1.0}, {0.5, 0.3, 0.9, 1.0, 0.0, 0.8},
            {0.6, 0.8, 0.3, 1.0, 0.0, 0.6}, {0.4, 0.5, 0.7, 1.0, 0.0, 0.4},
            {0.1, 0.2, 0.2, 1.0, 0.0, 0.1}, {0.9, 0.9, 0.9, 1.0, 0.0, 0.1}, 
            {0.2, 0.5, 0.5, 1.0, 0.0, 0.15}, {0.8, 0.2, 0.2, 1.0, 0.0, 0.1}, 
            {0.1, 0.9, 0.9, 1.0, 0.0, 0.1}, 
            {1.0, 0.9, 0.9, 1.0, 0.0, 1.0}, {0.9, 0.8, 0.9, 1.0, 0.0, 0.8},
            {1.0, 1.0, 0.5, 1.0, 0.0, 0.9}, {0.8, 0.9, 0.7, 1.0, 0.0, 0.6},
            {0.9, 0.7, 0.8, 1.0, 0.0, 1.0}, {1.0, 0.85, 0.6, 1.0, 0.0, 0.5},
            {0.5, 0.9, 0.2, 1.0, 0.0, 0.8}, {0.5, 0.2, 0.9, 1.0, 0.0, 0.8},
            {0.4, 0.4, 0.4, 1.0, 0.0, 0.4}, {0.6, 0.6, 0.6, 1.0, 0.0, 0.6},
            {0.3, 0.7, 0.4, 1.0, 0.0, 0.7}, {0.5, 0.8, 0.8, 1.0, 0.0, 0.5},
            {1.0, 0.0, 0.0, 1.0, 0.0, 1.0}, {0.01, 0.0, 0.0, 1.0, 0.0, 1.0},
            {1.0, 1.0, 1.0, 1.0, 0.0, 0.1}, {0.01, 1.0, 1.0, 1.0, 0.0, 0.1},
            {0.5, 0.5, 0.5, 1.0, 0.0, 0.1}, {0.2, 0.2, 0.8, 1.0, 0.0, 0.9},
            {0.7, 0.4, 0.3, 1.0, 0.0, 0.6}, {0.3, 0.3, 0.3, 1.0, 0.0, 0.8},
            {0.8, 0.5, 0.5, 1.0, 0.0, 0.5}, {0.4, 0.8, 0.2, 1.0, 0.0, 0.9},
            {0.6, 0.2, 0.7, 1.0, 0.0, 0.4}, {0.2, 0.6, 0.6, 1.0, 0.0, 0.3},
            {0.9, 0.6, 0.4, 1.0, 0.0, 0.7}
        };

        double[] datasetY = {
            0.98, 0.95, 0.90, 0.92, 0.94, 0.99,
            0.10, 0.05, 0.15, 0.08, 0.12, 0.07,
            0.50, 0.55, 0.65, 0.60, 0.45, 0.58, 0.48, 0.52,
            0.99, 0.01, 0.85, 0.05, 0.95,
            0.85, 0.80, 0.82, 0.78, 0.75, 0.88,
            0.70, 0.60, 0.45, 0.55, 0.75, 0.80,
            0.01, 0.95, 0.10, 0.99, 0.60, 0.65,
            0.35, 0.75, 0.40, 0.85, 0.30, 0.82, 0.45
        };

        double[][] datasetCuraX = {
            {0.1, 0.9, 0.8, 1.0, 0.0, 0.8}, 
            {0.2, 0.8, 0.9, 1.0, 0.0, 0.6}, 
            {0.15, 0.5, 0.5, 1.0, 0.0, 0.9}, 
            {1.0, 0.9, 0.9, 1.0, 0.0, 0.8}, 
            {0.95, 0.5, 0.5, 1.0, 0.0, 0.5},
            {1.0, 0.1, 0.1, 1.0, 0.0, 1.0},
            {0.5, 0.8, 0.8, 1.0, 0.0, 0.8}, 
            {0.5, 0.3, 0.3, 1.0, 0.0, 0.8}, 
            {0.4, 0.6, 0.5, 1.0, 0.0, 0.6},
            {0.1, 0.5, 0.5, 1.0, 0.0, 0.1}, 
            {0.5, 0.9, 0.9, 1.0, 0.0, 0.1}  
        };

        double[] datasetCuraY = {
            0.99, 0.95, 0.85,  
            0.01, 0.05, 0.01,  
            0.70, 0.30, 0.55,  
            0.98, 0.10         
        };
        
        Scanner sc = new Scanner(System.in);
        ArrayList<Soldato> arena = new ArrayList<>();
        
        System.out.println("=== FASE 1: CREAZIONE E ADDESTRAMENTO INDIVIDUALE ===");
        System.out.print("Quanti soldati vuoi generare nell'arena? ");
        int nSoldati = sc.nextInt();
        
        for(int j=0; j<nSoldati; j++) {
            arena.add(new Soldato());
        }

        for (int i = 0; i < arena.size(); i++) {
            System.out.println("Addestramento Reti Neurali per " + arena.get(i).getNome() + " (" + (i+1) + "/" + nSoldati + ")...");
            arena.get(i).addestraCervelli(datasetX, datasetY, datasetCuraX, datasetCuraY);
        }

        System.out.println("\n=== FASE 2: SIMULAZIONI COMBATTIMENTO ===");
        System.out.print("Quante simulazioni di fila vuoi eseguire? ");
        int nSimulazioni = sc.nextInt();
        System.out.println("\nInizio simulazioni...");
        
        for(int j=0; j<nSimulazioni; j++) {       
            if (nSimulazioni == 1) {
                System.out.println("\n--- INIZIO PARTITA ---");
            }
            
            for (Soldato s : arena) {
                s.ripristinaStato();
            }

            while (contaSopravvissuti(arena) > 1) {
                for (Soldato s : arena) {
                    s.scalaImmunita();
                    if (s.isVivo()) {
                        s.tiraIniziativa();
                    }
                }

                Collections.sort(arena, (s1, s2) -> Integer.compare(s2.getIniziativa(), s1.getIniziativa()));

                for (Soldato s : arena) {
                    if (s.isVivo()) {
                        s.eseguiTurno(arena);
                    }
                }
            }

            for (Soldato s : arena) {
                if (s.isVivo()) {
                    s.haVinto();
                    break;
                }
            }
        }
        
        System.out.println("\n=== RISULTATI FINALI DOPO " + nSimulazioni + " SIMULAZIONI ===");
        Collections.sort(arena, (s1, s2) -> Integer.compare(s2.getVincite(), s1.getVincite()));
        
        for (int i = 0; i < arena.size(); i++) {
            System.out.println((i+1) + " posto: " + arena.get(i).toString());
        }
        
        System.out.println("\nIL CAMPIONE ASSOLUTO E': " + arena.get(0).getNome() + "!");
        System.out.println("Dettagli completi del vincitore: " + arena.get(0).toString());
        sc.close();
    }

    private static int contaSopravvissuti(ArrayList<Soldato> arena) {
        int vivi = 0;
        for (Soldato s : arena) {
            if (s.isVivo()) {
                vivi++;
            }
        }
        return vivi;
    }
}
