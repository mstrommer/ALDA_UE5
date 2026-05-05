package at.ac.hcw;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;

public final class MakefileParser {
    private static final String DEFAULT_RESOURCE_PATH = "makefile";

    private MakefileParser() {
    }

    public static Graph parseDefaultMakefile() {
        InputStream inputStream = MakefileParser.class.getClassLoader().getResourceAsStream(DEFAULT_RESOURCE_PATH);
        if (inputStream == null) {
            throw new IllegalArgumentException("Resource not found: " + DEFAULT_RESOURCE_PATH);
        }

        return parse(inputStream);
    }

    public static Graph parse(InputStream inputStream) {
        Graph graph = new Graph();

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String trimmedLine = line.trim();
                if (trimmedLine.isEmpty() || trimmedLine.startsWith("#")) {
                    continue;
                }

                String[] parts = trimmedLine.split(":", 2);
                if (parts.length != 2) {
                    throw new IllegalArgumentException("Invalid makefile rule: " + line);
                }

                String target = parts[0].trim();
                if (target.isEmpty()) {
                    throw new IllegalArgumentException("Missing target in rule: " + line);
                }

                graph.addNode(target);

                String dependencyPart = parts[1].trim();
                if (dependencyPart.isEmpty()) {
                    continue;
                }

                List<String> dependencies = List.of(dependencyPart.split("\\s+"));
                for (String dependency : dependencies) {
                    if (!dependency.isBlank()) {
                        // dependency -> target ensures prerequisites appear before the target in topological order
                        graph.addEdge(dependency, target);
                    }
                }
            }
        } catch (IOException e) {
            throw new IllegalStateException("Could not read makefile.", e);
        }

        return graph;
    }
}
