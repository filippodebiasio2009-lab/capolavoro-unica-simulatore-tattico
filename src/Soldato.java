import java.util.ArrayList;
import java.util.Random;

public class Soldato {
    private Random random = new Random();
    private String nome;
    private double hpMax;
    private double hpAttuali;
    private int dannoBase;
    private int velocita;
    private int turniImmunita;
    private boolean isVivo;
    private int vittorie; 
    private int iniziativaAttuale; 
    
    private ReteNeurale cervelloPredatore; 
    private ReteNeurale cervelloMedico;    
    private int potereCura;           
    private int kitMedici; 

    public Soldato(String nome, double hpMax, int dannoBase, int velocita) {
        this.nome = nome;
        this.hpMax = hpMax;
        this.hpAttuali = hpMax;
        this.dannoBase = dannoBase;
        this.velocita = velocita;
        this.turniImmunita = 0;
        this.isVivo = true;
        this.vittorie = 0;
        this.cervelloPredatore = new ReteNeurale(6, 32);
        this.cervelloMedico = new ReteNeurale(6, 32);
        this.potereCura = 25;
        this.kitMedici = 3;
    }

    public Soldato() {
        String[] nomi = {"Federica Pellegrini", "Tim Berners-Lee", "Giovanni", "Luca", "Matteo", "Simone", "Dante", "Marconi"};
        this.nome = nomi[random.nextInt(nomi.length)] + "-" + random.nextInt(100); 
        this.hpMax = 100 + random.nextInt(101); 
        this.hpAttuali = hpMax;
        this.dannoBase = 10 + random.nextInt(11); 
        this.velocita = 1 + random.nextInt(5); 
        this.turniImmunita = 0;
        this.isVivo = true;
        this.vittorie = 0;
        this.cervelloPredatore = new ReteNeurale(6, 32);
        this.cervelloMedico = new ReteNeurale(6, 32);
        this.potereCura = 25;
        this.kitMedici = 3;
    }

    public void addestraCervelli(double[][] pX, double[] pY, double[][] mX, double[] mY) {
        cervelloPredatore.addestra(pX, pY, 50000, 0.01);
        cervelloMedico.addestra(mX, mY, 40000, 0.01);
    }

    public String getNome() {return nome;}
    public double getHpMax() {return hpMax;}
    public double getHpAttuali() {return hpAttuali;}
    public int getDannoBase() {return dannoBase;}
    public int getVelocita() {return velocita;}
    public int getTurniImmunita() {return turniImmunita;}
    public int getVincite() {return vittorie;}
    public boolean isVivo() {return isVivo;}
    public boolean isAttacabile() {return turniImmunita == 0;}

    public void tiraIniziativa() {
        this.iniziativaAttuale = this.velocita + random.nextInt(10) + 1;
    }
    
    public int getIniziativa() { 
        return this.iniziativaAttuale; 
    }

    public void subisciDanno(int quantita) {
        hpAttuali -= quantita;
        if(hpAttuali <= 0) {
            hpAttuali = 0;
            isVivo = false;
        } else {
            diventaImmune();
        }
    }
    
    public int calcolaDannoRNG() {
        int chanceDadi = random.nextInt(100); 
        if (chanceDadi < 15) { 
            return 0; 
        } else if (chanceDadi > 85) { 
            return this.dannoBase * 2;
        }
        int variazione = (int) (this.dannoBase * 0.20); 
        return (this.dannoBase - variazione) + random.nextInt((variazione * 2) + 1);
    }

    public void riceviCura(int quantita) {
        hpAttuali = (hpAttuali + quantita <= hpMax) ? hpAttuali + quantita : hpMax;
    }
    
    public void diventaImmune() { turniImmunita = 1; }
    public void scalaImmunita() { turniImmunita = 0; }
    public void haVinto() { this.vittorie++; }

    public void ripristinaStato() {
        this.hpAttuali = this.hpMax;
        this.isVivo = true;
        this.turniImmunita = 0;
        this.kitMedici = 3;
    }

    private double[] generaInputRete(Soldato bersaglio) {
        double[] x = new double[6];
        x[0] = bersaglio.getHpAttuali() / bersaglio.getHpMax(); 
        x[1] = bersaglio.getDannoBase() / 100.0;             
        x[2] = bersaglio.getVelocita() / 10.0;               
        x[3] = 1.0;                                       
        x[4] = 0.0;                                       
        x[5] = this.hpAttuali / this.hpMax;               
        return x;
    }

   public void eseguiTurno(ArrayList<Soldato> arena) {
        Soldato migliorNemico = null;
        double maxScoreAttacco = -1.0; 

        for (Soldato tizio : arena) {
            if (tizio != this && tizio.isVivo() && tizio.isAttacabile()) {
                double[] inputNemico = generaInputRete(tizio);
                double score = cervelloPredatore.forward(inputNemico);
                if (score > maxScoreAttacco) {
                    maxScoreAttacco = score;
                    migliorNemico = tizio;
                }
            }
        }

        Soldato migliorAlleato = null;
        double maxScoreCura = -1.0;

        if (this.kitMedici > 0) {
            for (Soldato tizio : arena) {
                if (tizio == this && tizio.isVivo()) { 
                    double[] inputAlleato = generaInputRete(tizio);
                    double score = cervelloMedico.forward(inputAlleato);
                    if (tizio.getHpAttuali() >= tizio.getHpMax() * 0.95) score = -1.0;

                    if (score > maxScoreCura) {
                        maxScoreCura = score;
                        migliorAlleato = tizio;
                    }
                }
            }
        }

        if (maxScoreCura > maxScoreAttacco && migliorAlleato != null && maxScoreCura > 0) {
            migliorAlleato.riceviCura(this.potereCura);
            this.kitMedici--;
            System.out.printf("  [RETE MEDICA] %s cura %s! (Score Cura: %.2f batte Score Attacco: %.2f) - Kit rimasti: %d\n", this.getNome(), migliorAlleato.getNome(), maxScoreCura, maxScoreAttacco, this.kitMedici);
        } 
        else if (migliorNemico != null) {
            int dannoInflitto = this.calcolaDannoRNG();
            if (dannoInflitto == 0) {
                System.out.printf("  [RETE PREDATORE] %s tenta di attaccare %s ma MANCA il bersaglio! (Score Attacco: %.2f)\n", this.getNome(), migliorNemico.getNome(), maxScoreAttacco);
            } else if (dannoInflitto == this.dannoBase * 2) {
                System.out.printf("  [RETE PREDATORE] %s mette a segno un COLPO CRITICO su %s per %d danni! (Score Attacco: %.2f)\n", this.getNome(), migliorNemico.getNome(), dannoInflitto, maxScoreAttacco);
            } else {
                System.out.printf("  [RETE PREDATORE] %s spara a %s per %d danni (Score Attacco: %.2f)\n", this.getNome(), migliorNemico.getNome(), dannoInflitto, maxScoreAttacco);
            }
            migliorNemico.subisciDanno(dannoInflitto);            
        } 
    }

    @Override
    public String toString() {
        return String.format("[%s] -> Vittorie: %d (Statistiche: %d HP Max, %d Danno, %d Vel)", nome, vittorie, (int)hpMax, dannoBase, velocita);
    }
}
