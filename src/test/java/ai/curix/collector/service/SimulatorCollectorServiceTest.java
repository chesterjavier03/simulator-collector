package ai.curix.collector.service;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.junit4.SpringRunner;

/**
 * @author chesterjavier
 */
@RunWith(SpringRunner.class)
@ActiveProfiles("test")
@SpringBootTest(
    properties = {"curix.collector.simulator.v1.nb_resource=2",
        "curix.collector.simulator.v1.nb_metric_per_resource=10",},
    classes = {SimulatorCollectorService.class})
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
class SimulatorCollectorServiceTest {

  @Autowired
  private SimulatorCollectorService simulatorCollector;

  @Test
  public void collect() {
    long toTs = System.currentTimeMillis() - 10000;
    long fromTs = toTs - (1000 * 120);

    List<CxCollectedIndicator> collection = simulatorCollector.collect(fromTs, toTs);

    Assert.assertEquals(20, collection.size());
  }

}
