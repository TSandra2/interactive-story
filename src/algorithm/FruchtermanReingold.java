package algorithm;

import graph.Graph;
import graph.GraphLayout;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.Set;

/**
 * Cette classe implémente l'algorithme de Fruchterman-Reingold pour la disposition des graphes.
 * Il s'agit d'un algorithme de type force-directed (à forces répulsives et attractives) pour placer
 * les nœuds d'un graphe dans un espace à deux dimensions.
 *
 * L'algorithme vise à minimiser les croisements d'arêtes et à répartir les nœuds de manière
 * uniforme, tout en respectant les contraintes de la taille de l'espace de dessin.
 * 
 * @param <K> Le type des nœuds du graphe.
 */

public class FruchtermanReingold<K> implements GraphLayout<K> {
    /**
     * La tolérance minimale pour la distance.
     */
    public final double EPSILON = 0.1;

     /**
     * La constante k utilisée pour calculer les forces de répulsion et d'attraction.
     */
    private final double k;

    /**
     * Le nombre d'itérations de l'algorithme.
     */
    private int iterations;
    
     /**
     * La température initiale utilisée pour limiter les déplacements des nœuds.
     */
    private double temperature;
    
     /**
     * Le facteur de refroidissement qui diminue la température à chaque itération.
     */
    private final double cooling;
    
    /**
     * L'aire totale disponible pour la disposition (en nombre de pixels).
     */
    private final int area;
    
    /**
     * La largeur de l'espace de dessin.
     */
    private final int width;
    
     /**
     * La hauteur de l'espace de dessin.
     */
    private final int height;
    
     /**
     * La marge autour de l'espace de dessin.
     */
    private int margin;
    
    /**
     * La graine utilisée pour l'initialisation aléatoire.
     */
    private int randomSeed = -1;
    
    /**
     * Constructeur de la classe FruchtermanReingold.
     * 
     * @param graph Le graphe à disposer.
     * @param width La largeur de l'espace de dessin.
     * @param height La hauteur de l'espace de dessin.
     */
    public FruchtermanReingold(Graph<K> graph, int width, int height) {
        this.area = width * height;
        this.width = width;
        this.height = height;
        this.iterations = 200;
        this.k = Math.sqrt((double) area / graph.getGraphSize());
        this.cooling = 0.065;
        this.temperature = width / 10;
        this.margin = 0;
    }

    @Override
    public Map<K, Position> computeLayout(Graph<K> graph) {
        Map<K, Position> displacements = new HashMap<>();
        Map<K, Position> positions = new HashMap<>();

        Random rand = new Random();
        if(randomSeed != -1){
            rand = new Random(randomSeed);
        }
        for (K key : graph.getAllNodes()) {
            Position position = new Position(
                    rand.nextInt(width),
                    rand.nextInt(height)
            );
            positions.put(key, position);
        }

        // Boucle principale de l'algorithme
        for (int i = 0; i < iterations; i++) {

            // Calcul des forces de répulsion
            for (K v : graph.getAllNodes()) {
                for (K u : graph.getAllNodes()) {
                    if (v.equals(u)) continue;

                    Position vDisp = displacements.getOrDefault(v, new Position());
                    Position vPos = positions.get(v);

                    Position uPos = positions.get(u);
                    Position delta = vPos.subtract(uPos);
                    double magnitude = delta.magnitude();
                    double distance = Math.max(EPSILON, magnitude);
                    double repulsiveForce = f_r(distance);

                    vDisp = vDisp.add(
                            delta.divide(new Position(distance, distance))
                                    .multiply(new Position(repulsiveForce, repulsiveForce))
                    );
                    displacements.put(v, vDisp);
                }
            }

            // Calcul des forces d'attraction
            for (K v : graph.getAllNodes()) {
                Set<K> edges = graph.getChildren(v);
                for (K u : edges) {
                    if (u.equals(v)) continue;
                    Position vPos = positions.getOrDefault(v, new Position());
                    Position vDis = displacements.getOrDefault(v, new Position());

                    Position uPos = positions.getOrDefault(u, new Position());
                    Position delta = vPos.subtract(uPos);

                    double d = Math.max(EPSILON, delta.magnitude());
                    Position deltaUnit = delta.divide(new Position(d, d));

                    double f_a = f_a(d);

                    Position uDis = displacements.getOrDefault(u, new Position());

                    vDis = vDis.subtract(deltaUnit.multiply(new Position(f_a, f_a)));
                    uDis = uDis.add(deltaUnit.multiply(new Position(f_a, f_a)));

                    displacements.put(u, uDis);
                    displacements.put(v, vDis);

                }
            }



            //limit max displacement to temperature t and prevent from displacement
            //outside frame
            for (Map.Entry<K, Position> entry : displacements.entrySet()) {
                Position position = positions.get(entry.getKey());
                Position disp = entry.getValue();

                double limitedDistance = Math.min(disp.magnitude(), temperature);
                double distance = Math.max(disp.magnitude(), EPSILON);

                if (disp.magnitude() > EPSILON) {
                    Position dispNorm = disp.divide(new Position(distance, distance))
                            .multiply(new Position(limitedDistance, limitedDistance));
                    position = position.add(dispNorm);
                }

                position.setX(Math.max(margin, Math.min(width - margin, position.getX())));
                position.setY(Math.max(margin, Math.min(height - margin, position.getY())));


                positions.put(entry.getKey(), position);
            }
            
            // Nettoyage des déplacements
            displacements.clear();
            temperature *= cooling;
        }

        return positions;
    }

     /**
     * Définit la marge autour de l'espace de dessin.
     * 
     * @param margin La marge en pixels.
     */	
    public void setMargin(int margin){
        this.margin = margin;
    }

    /**
     * Définit le nombre d'itérations de l'algorithme.
     * 
     * @param iterations Le nombre d'itérations.
     */
    public void setIterations(int iterations){
        this.iterations = iterations;
    }

    /**
     * Définit la graine pour l'initialisation aléatoire des positions.
     * 
     * @param seed La graine.
     */
    public void setRandomSeed(int seed){
        randomSeed = seed;
    }

    /**
     * Force d'attraction entre deux nœuds.
     * 
     * @param x La distance entre les deux nœuds.
     * @return La force d'attraction.
     */
    private double f_a(double x) {
        return (x * x) / k;
    }

    /**
     * Force de répulsion entre deux nœuds.
     * 
     * @param x La distance entre les deux nœuds.
     * @return La force de répulsion.
     */
    private double f_r(double x) {
        return (k * k) / x;
    }

    /**
     * Obtient l'aire totale disponible pour la disposition.
     * 
     * @return L'aire totale.
     */
    public int getArea() {
        return this.area;
    }
}
