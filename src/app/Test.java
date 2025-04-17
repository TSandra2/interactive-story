package app;

import algorithm.FruchtermanReingold;
import algorithm.Position;
import book.Paragraph;
import graph.*;

import javax.swing.*;
import java.awt.*;
import java.util.*;

public class Test {
    public static void main(String[] args) {

        Graph<Number> graph = new Graph<>();
        graph.addNode(new Number(1));
        graph.addNode(new Number(2));
        graph.addNode(new Number(3));
        graph.addNode(new Number(4));
        graph.addNode(new Number(5));
        graph.addNode(new Number(6));
        graph.addNode(new Number(7));
        graph.addNode(new Number(8));
        graph.addNode(new Number(9));
        graph.addNode(new Number(10));
        graph.addNode(new Number(11));
        graph.addNode(new Number(12));

        graph.addEdge(new Number(1), new Number(2));
        graph.addEdge(new Number(1), new Number(3));
        graph.addEdge(new Number(1), new Number(4));
        graph.addEdge(new Number(4), new Number(5));
        graph.addEdge(new Number(5), new Number(6));
        graph.addEdge(new Number(6), new Number(7));
        graph.addEdge(new Number(2), new Number(8));
        graph.addEdge(new Number(3), new Number(9));
        graph.addEdge(new Number(3), new Number(10));
        graph.addEdge(new Number(10), new Number(11));
        graph.addEdge(new Number(11), new Number(12));
        graph.addEdge(new Number(7), new Number(12));
        graph.addEdge(new Number(8), new Number(9));


        int width = 1400;
        int height = 900;

        FruchtermanReingold<Number> layout = new FruchtermanReingold<>(graph, width, height);
        layout.setIterations(100);



        Map<Number, Position> temp = layout.computeLayout(graph);
        GraphPositions<Number> positions = new GraphPositions<>();

        positions.renderLayout(graph, layout);

        GraphRenderer<Number> renderer = new GraphRenderer<>(graph, positions);


        GraphVisualiser<Number> v = new GraphVisualiser<>(graph, layout, renderer);
        new DraggableVisualiser<Number>(v);

        v.setPreferredSize(new Dimension(width, height));

        JFrame frame = new JFrame("Horizontal Graph Visualization");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(v);
        frame.pack();
        frame.setVisible(true);
    }

    public static class Number implements GraphNode {

        int number;

        public Number(int n){
            this.number = n;
        }

        public void setNumber(int number) {
            this.number = number;
        }

        public int getNumber(){
            return this.number;
        }

        @Override
        public String toNodeString() {
            return this.number + "";
        }

        @Override
        public boolean equals(Object obj) {
            if(obj == null || !(obj instanceof Number)){
                return false;
            }

            Number other = (Number) obj;
            return this.number == other.getNumber();
        }

        @Override
        public int hashCode() {
            return Objects.hash(number);
        }

        @Override
        public Color getColor() {
            return Color.WHITE;
        }
    }
}
