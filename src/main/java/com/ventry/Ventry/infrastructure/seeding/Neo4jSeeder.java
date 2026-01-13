package com.ventry.Ventry.infrastructure.seeding;

import com.ventry.Ventry.domain.hiking.*;
import com.ventry.Ventry.domain.repository.HikingRouteRepository;
import com.ventry.Ventry.infrastructure.neo4j.repository.Neo4jHikingRouteRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Order(5) // Run after other seeders
public class Neo4jSeeder implements CommandLineRunner {

    private static final Logger logger = LoggerFactory.getLogger(Neo4jSeeder.class);

    @Autowired
    private HikingRouteRepository hikingRouteRepository;

    @Autowired
    private Neo4jHikingRouteRepository neo4jRepository;

    @Override
    public void run(String... args) {
        logger.info("Starting Neo4j hiking routes seeding...");

        try {
            // Use basic query to check for existing routes
            long count = neo4jRepository.count();
            if (count > 0) {
                logger.info("Neo4j hiking routes already seeded ({} routes found). Skipping.", count);
                return;
            }
            logger.info("No existing routes found, proceeding with seeding...");
        } catch (Exception e) {
            logger.info("Database appears empty, proceeding with seeding...");
        }

        try {
            seedDornbirnForestTrail();
            seedBregenzerwaldSummitChallenge();
            logger.info("Neo4j hiking routes seeding completed successfully!");
        } catch (Exception e) {
            logger.error("Failed to seed hiking routes: {}", e.getMessage(), e);
        }
    }

    private void seedDornbirnForestTrail() {
        // Create nodes
        HikingNode node1 = new HikingNode(
                "dornbirn-node-1",
                "Forest Entrance",
                47.4124,
                9.7417,
                450,
                "Starting point at forest entrance with parking available",
                HikingNode.NodeType.START
        );

        HikingNode node2 = new HikingNode(
                "dornbirn-node-2",
                "Forest Viewpoint",
                47.4145,
                9.7438,
                520,
                "Scenic viewpoint overlooking the Rhine Valley",
                HikingNode.NodeType.WAYPOINT
        );

        HikingNode node3 = new HikingNode(
                "dornbirn-node-3",
                "Mountain Hut",
                47.4158,
                9.7455,
                570,
                "Traditional mountain hut serving refreshments (open weekends)",
                HikingNode.NodeType.DESTINATION
        );

        // Create paths
        HikingPath path1 = new HikingPath(
                "dornbirn-path-1",
                "dornbirn-node-1",
                "dornbirn-node-2",
                PathDifficulty.EASY,
                2.5,
                70,
                45,
                "TRAIL"
        );

        HikingPath path2 = new HikingPath(
                "dornbirn-path-2",
                "dornbirn-node-2",
                "dornbirn-node-3",
                PathDifficulty.EASY,
                2.5,
                50,
                40,
                "TRAIL"
        );

        // Create route
        HikingRoute route = new HikingRoute(
                HikingRouteId.generate(),
                "Dornbirn Forest Trail",
                "A gentle forest walk perfect for families and beginners. Enjoy peaceful woodland paths with occasional valley views.",
                "Dornbirn",
                List.of(node1, node2, node3),
                List.of(path1, path2),
                5,
                120
        );

        hikingRouteRepository.saveRoute(route);
        logger.info("Seeded route: Dornbirn Forest Trail");
    }

    private void
    seedBregenzerwaldSummitChallenge() {
        // Create nodes
        HikingNode node1 = new HikingNode(
                "bregenzerwald-node-1",
                "Base Camp",
                47.3567,
                9.8123,
                800,
                "Trailhead with information board and facilities",
                HikingNode.NodeType.START
        );

        HikingNode node2 = new HikingNode(
                "bregenzerwald-node-2",
                "Alpine Junction",
                47.3589,
                9.8145,
                1200,
                "Junction where multiple alpine trails converge. Emergency shelter available.",
                HikingNode.NodeType.JUNCTION
        );

        HikingNode node3 = new HikingNode(
                "bregenzerwald-node-3",
                "Summit Peak",
                47.3612,
                9.8167,
                1650,
                "Panoramic 360-degree views of the Bregenzerwald Alps. Summit cross and guestbook.",
                HikingNode.NodeType.DESTINATION
        );

        // Create paths
        HikingPath path1 = new HikingPath(
                "bregenzerwald-path-1",
                "bregenzerwald-node-1",
                "bregenzerwald-node-2",
                PathDifficulty.HARD,
                6.0,
                400,
                120,
                "ROCK"
        );

        HikingPath path2 = new HikingPath(
                "bregenzerwald-path-2",
                "bregenzerwald-node-2",
                "bregenzerwald-node-3",
                PathDifficulty.EXPERT,
                6.0,
                450,
                150,
                "ROCK"
        );

        // Create route
        HikingRoute route = new HikingRoute(
                HikingRouteId.generate(),
                "Bregenzerwald Summit Challenge",
                "Challenging alpine route for experienced hikers. Steep ascents, rocky terrain, and breathtaking summit views. Proper equipment required.",
                "Bregenzerwald",
                List.of(node1, node2, node3),
                List.of(path1, path2),
                12,
                850
        );

        hikingRouteRepository.saveRoute(route);
        logger.info("Seeded route: Bregenzerwald Summit Challenge");
    }
}