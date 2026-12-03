package class02_jvm_architecture_and_exceptions.s12_garbage_collection;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/**
 * GarbageCollectionDemo — reachability, weak references, and a leak via a static cache.
 *
 * Run with GC logging to watch the collector:
 *   java -Xlog:gc -Xmx64m class02_jvm_architecture_and_exceptions.s12_garbage_collection.GarbageCollectionDemo
 *
 * Expected output (shape; byte counts vary):
 *   1. strong ref alive : true   weak ref alive: true
 *   2. after gc, strong : true   (still reachable from 'learner')
 *   3. after gc, weak   : null   (object cleared once only weakly reachable)   <- usually, gc() is a hint
 *   4. cache holds 10 MB after 10 sessions ... (never shrinks: reachable from a static field)
 *   5. after gc, still holding 10 MB -> reachable-but-unneeded = leak
 *   6. cleared cache, gc -> memory is reclaimable again
 */
public class GarbageCollectionDemo {

    static class Learner {
        final String name;
        Learner(String name) { this.name = name; }
    }

    static class Session {
        final byte[] buffer = new byte[1024 * 1024];   // 1 MB of per-user state
    }

    // The classic leak: a static collection with no eviction. Static fields are GC roots.
    static final List<Session> SESSION_CACHE = new ArrayList<>();

    static long usedMb() {
        Runtime rt = Runtime.getRuntime();
        return (rt.totalMemory() - rt.freeMemory()) / (1024 * 1024);
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("Max heap: " + Runtime.getRuntime().maxMemory() / (1024 * 1024) + " MB (-Xmx)");

        // ---- Reachability and weak references -----------------------------------------
        Learner learner = new Learner("Asha");
        WeakReference<Learner> weak = new WeakReference<>(learner);
        System.out.println("1. strong ref alive : " + (learner != null) + "   weak ref alive: " + (weak.get() != null));

        System.gc();
        Thread.sleep(100);
        System.out.println("2. after gc, strong : " + (weak.get() != null) + "   (still reachable from 'learner')");

        learner = null;                       // drop the only strong reference
        System.gc();                          // a HINT; HotSpot normally honours it
        Thread.sleep(100);
        System.out.println("3. after gc, weak   : " + weak.get() + "   (cleared once only weakly reachable)");

        // ---- A leak: reachable but never needed again ---------------------------------
        long before = usedMb();
        for (int i = 0; i < 10; i++) {
            SESSION_CACHE.add(new Session());          // never removed
        }
        System.out.println("4. cache holds ~" + (usedMb() - before) + " MB after 10 sessions");

        System.gc();
        Thread.sleep(100);
        System.out.println("5. after gc, still ~" + (usedMb() - before)
                + " MB -> reachable via static field = leak, GC cannot help");

        SESSION_CACHE.clear();                         // fix: evict (bounded cache / expiry / weak refs)
        System.gc();
        Thread.sleep(100);
        System.out.println("6. cleared cache, gc -> used ~" + (usedMb() - before) + " MB over baseline");
    }
}
