package ai.curix.collector.service;

import jakarta.annotation.PostConstruct;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

/**
 * @author chesterjavier
 */
@Service
@Slf4j
public class SimulatorCollectorService {

  @Value("${curix.collector.simulator.v1.nb_resource}")
  private int nbResource;

  @Value("${curix.collector.simulator.v1.nb_metric_per_resource}")
  private int nbMetricPerResource;

  private List<String> resourceList = new ArrayList<>();
  private List<String> metricIdList = new ArrayList<>();

  @PostConstruct
  public void init() {
    resourceList = generateResourceList();
    metricIdList = generateMetricIdList();
  }

  public List<CxCollectedIndicator> collect(long startTimestamp, long endTimestamp) {
    return generateCxResourcePath().stream()
        .map(dimension -> new CxCollectedIndicator(startTimestamp, generateRandonDoubleValue(),
            dimension, "SIMULATOR_COLLECTOR"))
        .toList();
  }

  private List<String> generateResourceList() {
    return IntStream.range(0, nbResource).mapToObj(i -> "resource_" + i).toList();
  }

  private List<String> generateMetricIdList() {
    return IntStream.range(0, nbMetricPerResource).mapToObj(i -> "metric_" + i).toList();
  }

  private List<CxResourcePath> generateCxResourcePath() {
    List<CxResourcePath> result = new ArrayList<>();
    resourceList.stream().forEach(resource -> metricIdList.stream()
        .map(metricId -> new CxResourcePath(resource, metricId)).forEach(result::add));
    return result;
  }

  private double generateRandonDoubleValue() {
    return new SecureRandom().nextDouble();
  }

}
