package systems.helius.reflet.reflection;

import org.openjdk.jmh.annotations.*;
import org.openjdk.jmh.infra.Blackhole;
import systems.helius.reflet.CachingClassInspector;
import systems.helius.reflet.ClassInspector;
import systems.helius.reflet.fixtures.ComplexChild;

import java.util.concurrent.TimeUnit;

@BenchmarkMode(Mode.All)
@OutputTimeUnit(TimeUnit.MILLISECONDS)
@Fork(0)
@Warmup(time = 2, iterations = 3)
@Measurement(time = 2, iterations = 3)
public class ClassInspectorBenchmark {

    @Benchmark
    public void getAllFieldsHierarchical_noCache(Basic inspector, Blackhole bh) {
        bh.consume(inspector.inspector.getAllFieldsHierarchical(ComplexChild.class));
    }

    @Benchmark
    public void getAllFieldsHierarchical_cached(Caching inspector, Blackhole bh) {
        bh.consume(inspector.inspector.getAllFieldsHierarchical(ComplexChild.class));
    }

    @State(Scope.Benchmark)
    public static class Caching {
        CachingClassInspector inspector;

        @Setup(Level.Iteration)
        public void initialize() {
            inspector = new CachingClassInspector();
        }
    }

    @State(Scope.Benchmark)
    public static class Basic {
        ClassInspector inspector;

        @Setup(Level.Trial)
        public void initializeNotCaching() {
            inspector = new ClassInspector();
        }
    }
}
