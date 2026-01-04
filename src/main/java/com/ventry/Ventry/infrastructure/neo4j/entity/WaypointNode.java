package com.ventry.Ventry.infrastructure.neo4j.entity;


import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Relationship;
import com.ventry.Ventry.domain.hiking.HikingNode;
import java.util.ArrayList;
import java.util.List;

@Node("Waypoint")
@Data
@NoArgsConstructor
public class WaypointNode {

    @Id
    private String id;

    private String name;
    private Double latitude;
    private Double longitude;
    private Integer altitude;
    private String description;
    private HikingNode.NodeType nodeType; //start, waypoint, junction, destination

    @Relationship(type = "CONNECTS_TO", direction = Relationship.Direction.OUTGOING)
    private List<PathRelationship> connections = new ArrayList<>();

    public WaypointNode(String id, String name, Double latitude, Double longitude, Integer altitude, String description, HikingNode.NodeType nodeType) {
        this.id = id;
        this.name = name;
        this.latitude = latitude;
        this.longitude = longitude;
        this.altitude = altitude;
        this.description = description;
        this.nodeType = nodeType;
    }
}
