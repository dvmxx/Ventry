package com.ventry.Ventry.domain.hiking;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

// Aggregate root for complete hiking route with nodes and paths
@Data
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class HikingRoute {
    @EqualsAndHashCode.Include
    private HikingRouteId id;

    private final String name;
    private final String description;
    private final String region; //e.g. Dornbirn/Bregenzer Wald
    private final List<HikingNode> nodes;
    private final List<HikingPath> paths;
    private final Integer totalDistance; //total km
    private final Integer totalElevation;
    private final PathDifficulty overallDifficulty;

    public HikingRoute(HikingRouteId id, String name, String description, String region, List<HikingNode> nodes, List<HikingPath> paths, Integer totalDistance, Integer totalElevation) {
        if (id == null) {
            throw new IllegalArgumentException("HikingRouteId cannot be null");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Route name cannot be null or empty");
        }
        if (nodes == null || nodes.isEmpty()) {
            throw new IllegalArgumentException("Route must have at least one node");
        }

        this.id = id;
        this.name = name;
        this.description = description;
        this.region = region;
        this.nodes = new ArrayList<>(nodes);
        this.paths = paths != null ? new ArrayList<>(paths) : new ArrayList<>();
        this.totalDistance = totalDistance != null ? totalDistance : 0;
        this.totalElevation = totalElevation != null ? totalElevation : 0;
        this.overallDifficulty = calculateOverallDifficulty();
    }

    //calc overall diff based on hardest path
    private PathDifficulty calculateOverallDifficulty() {
        if (paths.isEmpty()) {
            return PathDifficulty.EASY;
        }

        return paths.stream()
                .map(HikingPath::getDifficulty)
                .max(Enum::compareTo)
                .orElse(PathDifficulty.EASY);
    }

    //get all paths of specific diff
    public List<HikingPath> getPathsbyDifficulty(PathDifficulty difficulty) {
        return paths.stream()
                .filter(path -> path.getDifficulty() == difficulty)
                .collect(Collectors.toList());
    }

    //find node by id
    public HikingNode getNodeById(String nodeId) {
        return nodes.stream()
                .filter(node -> node.getId().equals(nodeId))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Node not found: " + nodeId));
    }

    //get start node of route
    public HikingNode getStartNode() {
        return nodes.stream()
                .filter(HikingNode::isStart)
                .findFirst()
                .orElse(nodes.get(0)); //fallback to first
    }

    //get dest node of route
    public HikingNode getDestinationNode() {
        return nodes.stream()
                .filter(HikingNode::isDestination)
                .findFirst()
                .orElse(nodes.get(nodes.size() - 1)); //fallback to last
    }

    //get immutable copy of nodes
    public List<HikingNode> getNodes() {
        return Collections.unmodifiableList(nodes);
    }

    //get immutable copy of paths
    public List<HikingPath> getPaths() {
        return Collections.unmodifiableList(paths);
    }

    //check if route empty
    public boolean isEmpty() {
        return name == null || name.isEmpty();
    }
}
