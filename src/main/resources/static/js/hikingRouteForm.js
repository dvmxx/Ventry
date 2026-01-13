document.addEventListener("DOMContentLoaded", () => {
    const categorySelect = document.getElementById("categoryId");
    const hikingContainer = document.getElementById("hiking-route-container");
    const hikingSelect = document.getElementById("hiking-route-select");
    const routeViz = document.getElementById("route-visualization");
    const routeMap = document.getElementById("route-map");

    // verify elements exist
    if (!categorySelect || !hikingContainer || !hikingSelect || !routeViz || !routeMap) {
        console.error("Hiking route form elements not found");
        return;
    }

    const HIKING_CATEGORY_ID = "1";

    const icons = {
        START: "🚩",
        DESTINATION: "🏁",
        JUNCTION: "🔀",
        WAYPOINT: "📍"
    };

    const difficultyColors = {
        EASY: "text-green-600",
        MEDIUM: "text-yellow-600",
        HARD: "text-orange-600",
        EXPERT: "text-red-600"
    };

    // show/hide hiking route dropdown based on category
    const toggleHikingRoute = () => {
        const isHiking = categorySelect.value === HIKING_CATEGORY_ID;

        if (isHiking) {
            hikingContainer.classList.remove("hidden");
            hikingSelect.required = true;
        } else {
            hikingContainer.classList.add("hidden");
            hikingSelect.required = false;
            hikingSelect.value = "";
            routeViz.classList.add("hidden");
        }
    };

    // build route visualization HTML
    const buildRouteHTML = (route) => {
        let html = `
              <div class="mb-3 pb-3 border-b border-gray-200">
                  <strong class="text-base">${route.name}</strong>
                  <span class="text-purple-500"> · ${route.region}</span>
                  <br>
                  <span class="text-gray-600 text-xs">
                      ${route.totalDistance}km · ↗ ${route.totalElevation}m · ${route.overallDifficulty}
                  </span>
              </div>
              <div class="space-y-3">
          `;

        route.nodes.forEach(node => {
            const icon = icons[node.nodeType] || icons.WAYPOINT;

            html += `
                  <div class="flex items-start gap-2">
                      <span class="text-xl">${icon}</span>
                      <div class="flex-1">
                          <strong class="text-sm">${node.name}</strong>
                          <span class="text-xs text-gray-500">(${node.altitude}m)</span>
                          <br>
                          <small class="text-xs text-gray-600">${node.description}</small>
                      </div>
                  </div>
              `;

            const path = route.paths.find(p => p.startNodeId === node.id);
            if (path) {
                const color = difficultyColors[path.difficulty] || "text-gray-600";

                html += `
                      <div class="ml-8 pl-3 border-l-2 border-dashed border-gray-300 py-1">
                          <small class="text-xs ${color}">
                              ↓ ${path.distance}km · +${path.elevationGain}m · ${path.estimatedMinutes} min · ${path.difficulty}
                          </small>
                      </div>
                  `;
            }
        });

        html += "</div>";
        return html;
    };

    // display route visualization
    const showRouteViz = () => {
        const routeId = hikingSelect.value;

        // hide if no route selected
        if (!routeId || routeId === "") {
            routeViz.classList.add("hidden");
            return;
        }

        console.log("Fetching route:", routeId);

        fetch(`/api/hiking-route/${routeId}`)
            .then(response => {
                if (!response.ok) {
                    throw new Error(`HTTP ${response.status}: ${response.statusText}`);
                }
                return response.json();
            })
            .then(route => {
                console.log("Route loaded:", route);
                routeMap.innerHTML = buildRouteHTML(route);
                routeViz.classList.remove("hidden");
            })
            .catch(error => {
                console.error("Failed to load route:", error);
                routeMap.innerHTML = `<p class="text-red-500 text-sm">Failed to load route: ${error.message}</p>`;
                routeViz.classList.remove("hidden");
            });
    };

    categorySelect.addEventListener("change", toggleHikingRoute);
    hikingSelect.addEventListener("change", showRouteViz);

    // initialize on load
    console.log("Initializing hiking route form");
    toggleHikingRoute();
});