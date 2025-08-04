# Simulator Collector

Simulator Collector is a Spring Boot application designed to simulate the collection of resource and metric data. The project is structured for extensibility and ease of integration with other systems.

## Features
- Simulates the generation and collection of resources and metrics.
- Configurable number of resources and metrics per resource via application properties.
- Uses Spring Boot for rapid development and easy deployment.
- Modular service-based architecture.

## Project Structure
```
simulator-collector/
├── src/
│   ├── main/
│   │   ├── java/ai/curix/collector/
│   │   │   ├── SimulatorCollectorApplication.java
│   │   │   └── service/
│   │   │       └── SimulatorCollectorService.java
│   │   └── resources/
│   └── test/
├── pom.xml
├── mvnw, mvnw.cmd
└── README.md
```

## Getting Started

### Prerequisites
- Java 17 or higher
- Maven 3.6+

### Build and Run

To build the project:
```bash
./mvnw clean package
```

To run the application:
```bash
./mvnw spring-boot:run
```

## Configuration

Application properties can be set in `src/main/resources/application.properties`:
- `curix.collector.simulator.v1.nb_resource`: Number of resources to simulate.
- `curix.collector.simulator.v1.nb_metric_per_resource`: Number of metrics per resource.

## Main Classes
- **SimulatorCollectorApplication**: Main entry point for the Spring Boot application.
- **SimulatorCollectorService**: Core logic for simulating resource and metric collection.

## Author

👋 Chester Javier <br />
chesterjavier03@gmail.com <br />
[https://chesterjavier03.vercel.app/](https://chesterjavier03.vercel.app/)<br />

## License
This project is licensed under the MIT License.
