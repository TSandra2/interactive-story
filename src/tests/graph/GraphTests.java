package tests.graph;
import java.util.Set;

import graph.Graph;

public class GraphTests{

    public static void main(String[] args) {

        Graph<String> g = new Graph<>();

        // Test 1: Ajout d’un nœud
        g.addNode("A");
        assert g.containsNode("A") : "Le nœud 'A' devrait exister";
        assert g.getGraphSize() == 1 : "La taille devrait être 1";
        System.out.println("Test 1 : Ajout d'un nœud! - OK ");


        // Test 2: Ajout de doublons
        g.addNode("A");
        assert g.getGraphSize() == 1 : "Un doublon ne doit pas être compté";
        System.out.println("Test 2 : Ajout de doublons! - OK");


        // Test 3: Nœud null
        g.addNode(null);  // ne doit rien faire
        assert g.getGraphSize() == 1 : "Null ne doit pas être ajouté comme noeud";
        System.out.println("Test 3 : Nœud null! - OK");


        // Test 4: Ajout d’une arête
        g.addEdge("A", "B");
        assert g.containsNode("B") : "Le nœud 'B' doit être ajouté avec addEdge";
        assert g.getChildren("A").contains("B") : "'A' doit avoir une arête vers 'B'";
        assert g.getParents("B").contains("A") : "'B' doit avoir 'A' comme parent";
        System.out.println("Test 4 : Ajout d’une arête! - OK");


        // Test 5: Arête avec null
        g.addEdge(null, "C"); // rien ne doit se passer
        g.addEdge("C", null); // idem
        assert !g.containsNode("C") : "Null dans les arêtes ne doit pas ajouter le nœud";
        System.out.println("Test 5 : Arête avec null! - OK");


        // Test 6: Racine
        assert g.getRootNode().equals("A") : "La racine doit être 'A'";
        System.out.println("Test 6 : Racine! - OK");


        // Test 7: getChildren et getParents vides
        assert g.getChildren("Z").isEmpty() : "getChildren sur nœud inexistant doit retourner vide";
        assert g.getParents("Z").isEmpty() : "getParents sur nœud inexistant doit retourner vide";
        System.out.println("Test 7 : getChildren et getParents vides! - OK");

        // Test 8: getNodes
        Set<String> nodes = g.getAllNodes();
        assert nodes.size() == 2 : "Il doit y avoir 2 nœuds ('A' et 'B')";
        assert nodes.contains("A") && nodes.contains("B") : "Les nœuds 'A' et 'B' doivent être présents";
        System.out.println("Test 8 : getNodes! - OK");

        // Test 9: removeNode
        g.removeNode("B");
        assert !g.containsNode("B") : "'B' doit être supprimé du graph";
        assert !g.getParents("B").contains("A") : "Les parents de 'B' doivent être vidés";
        assert !g.getChildren("A").contains("B") : "Les enfants de 'A' ne doivent plus contenir 'B'";
        System.out.println("Test 9 : removeNode! - OK");

       // Test 10: toString simple - teste pas vraiment nessecaire mais dans notre contexte si
        String repr = g.toString();
        assert repr.contains("A") : "La représentation doit contenir 'A'";
        assert !repr.contains("B") : "La représentation ne doit plus contenir 'B'";
        System.out.println("Test 10 : toString simple! - OK");

        g.addEdge("P", "Q");
        g.addEdge("R", "Q");
        g.removeNode("Q");
        assert !g.containsNode("Q") : "Q doit être supprimé";
        assert !g.getChildren("P").contains("Q") : "Q ne doit plus être un enfant de P";
        assert !g.getChildren("R").contains("Q") : "Q ne doit plus être un enfant de R";
        System.out.println("Test 11 : Suppression avec connexions multiples! - OK");


        // Tous les tests OK
        System.out.println("\nTous les tests sont passés avec succès !");
    }
}
