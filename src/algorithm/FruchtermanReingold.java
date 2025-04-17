package algorithm;

import graph.Graph;
import graph.GraphLayout;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.Set;

public class FruchtermanReingold<K> implements GraphLayout<K> {
    public final double EPSILON = 0.1;

    private final double k;

    private int iterations;
    private double temperature;
    private final double cooling;
    private final int area;
    private final int width;
    private final int height;
    private int margin;
    private int randomSeed = -1;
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

        for (int i = 0; i < iterations; i++) {

            //Computing repulsive forces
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

            //Computing attractive fo rces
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
            //Cleaning displacements
            displacements.clear();
            temperature *= cooling;
        }

        return positions;
    }

    public void setMargin(int margin){
        this.margin = margin;
    }

    public void setIterations(int iterations){
        this.iterations = iterations;
    }

    public void setRandomSeed(int seed){
        randomSeed = seed;
    }

    /**
     * Attraction force
     */
    private double f_a(double x) {
        return (x * x) / k;
    }

    /**
     * Repulsion force
     */
    private double f_r(double x) {
        return (k * k) / x;
    }

    public int getArea() {
        return this.area;
    }
}
