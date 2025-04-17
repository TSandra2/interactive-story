package app;

import algorithm.*;
import book.Paragraph;
import book.TextBook;
import graph.*;
import utils.FileResult;
import utils.FileUtils;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.util.Map;
import java.util.stream.Stream;

public class GraphViewer {

    public static final String BOOK_PATH = "./src/books/le_voleur_d_ames.txt";
    public static int width = 1700;
    public static int height = 1000;
    public static int nodeSize = 60;


    public static void main(String[] args) throws IOException {
        FileUtils.open(BOOK_PATH, new FileResult() {
            @Override
            public void onSuccess(Stream<String> stream) {
                TextBook book = new TextBook(stream);
                FruchtermanReingold<Paragraph> layout = new FruchtermanReingold<>(book.getGraph(), width, height);
                layout.setMargin(10);
                layout.setRandomSeed(43);
                layout.setIterations(200);
                GraphAppearance graphColors = new GraphAppearance();
                graphColors.setNodeColor(Color.decode("#3264a8"));
                graphColors.setFocusedNodeColor(Color.decode("#5484c7"));
                graphColors.setFocusedChildColor(Color.decode("#7598c9"));
                graphColors.setTextColor(Color.WHITE);
                graphColors.setNodeStrokeColor(Color.WHITE);

                Graph<Paragraph> graph = book.getGraph();

                Map<Paragraph, Position> temp = layout.computeLayout(graph);
                GraphPositions<Paragraph> positions = new GraphPositions<>();

                for(Map.Entry<Paragraph, Position> entry : temp.entrySet()){
                    positions.addPosition(entry.getKey(), entry.getValue());
                }

                GraphRenderer<Paragraph> renderer = new GraphRenderer<>(graph, positions);
                renderer.setNodeSize(nodeSize);

                GraphVisualiser<Paragraph> visualiser = new GraphVisualiser<>(graph, layout, renderer);
                visualiser.setAppearance(graphColors);
                visualiser.setPreferredSize(new Dimension(width + 100, height + 100));

                DraggableVisualiser<Paragraph> v3 = new DraggableVisualiser<>(visualiser);

                JFrame frame = new JFrame();
                JScrollPane pane = new JScrollPane(v3);
                frame.setBounds(200, 200, width, height);
                frame.setContentPane(pane);
                frame.setVisible(true);
            }
            @Override
            public void onFail(Exception error) {
                System.out.println("Le fichier n'a pas été trouvé :(");
            }
        });

    }
}