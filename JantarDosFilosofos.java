import java.util.concurrent.Semaphore;

public class JantarDosFilosofos {

    public static void main(String[] args) {
        int numeroDeFilosofos = 5;
        
        Semaphore[] garfos = new Semaphore[numeroDeFilosofos];
        
        for (int i = 0; i < numeroDeFilosofos; i++) {
            garfos[i] = new Semaphore(1);
        }

        Filosofo[] filosofos = new Filosofo[numeroDeFilosofos];
        
        for (int i = 0; i < numeroDeFilosofos; i++) {
            Semaphore garfoEsquerda = garfos[i];
            Semaphore garfoDireita = garfos[(i + 1) % numeroDeFilosofos];

            filosofos[i] = new Filosofo(i, garfoEsquerda, garfoDireita);
            filosofos[i].start();
        }
    }
}

class Filosofo extends Thread {
    private int id;
    private Semaphore garfoEsquerda;
    private Semaphore garfoDireita;

    public Filosofo(int id, Semaphore garfoEsquerda, Semaphore garfoDireita) {
        this.id = id;
        this.garfoEsquerda = garfoEsquerda;
        this.garfoDireita = garfoDireita;
    }

    private void pensar() {
        try {
            System.out.println("Filósofo " + id + " está PENSANDO.");
            Thread.sleep((long) (Math.random() * 2000));
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    private void comer() {
        try {
            System.out.println("Filósofo " + id + " está COMENDO (Espaguete).");
            Thread.sleep((long) (Math.random() * 2000)); 
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void run() {
        try {
            while (true) {
                pensar();

                System.out.println("Filósofo " + id + " está com FOME.");

                if (id % 2 == 0) {
                    garfoEsquerda.acquire();
                    System.out.println("Filósofo " + id + " pegou o garfo da ESQUERDA.");
                    
                    garfoDireita.acquire(); 
                    System.out.println("Filósofo " + id + " pegou o garfo da DIREITA.");
                } else {
                    garfoDireita.acquire(); 
                    System.out.println("Filósofo " + id + " pegou o garfo da DIREITA.");
                    
                    garfoEsquerda.acquire();
                    System.out.println("Filósofo " + id + " pegou o garfo da ESQUERDA.");
                }

                comer();

                garfoDireita.release();
                System.out.println("Filósofo " + id + " largou o garfo da DIREITA.");
                
                garfoEsquerda.release();
                System.out.println("Filósofo " + id + " largou o garfo da ESQUERDA.");
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}